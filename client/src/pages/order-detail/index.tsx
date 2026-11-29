import { useEffect, useRef, useState } from "react";
import { useNavigate, useParams } from "react-router-dom";
import { Card } from "primereact/card";
import { DataTable } from "primereact/datatable";
import { Column } from "primereact/column";
import { Button } from "primereact/button";
import { Dropdown } from "primereact/dropdown";
import { InputText } from "primereact/inputtext";
import { InputTextarea } from "primereact/inputtextarea";
import { Tag } from "primereact/tag";
import { Toast } from "primereact/toast";
import type {
  DocumentType,
  IDocument,
  IOrderDetail,
  IOrderItem,
  IStatusHistory,
  OrderStatus,
} from "@/commons/types";
import OrderService from "@/services/order-service";
import { useAuth } from "@/context/hooks/use-auth";
import {
  DOCUMENT_LABELS,
  DOCUMENT_OPTIONS,
  STATUS_LABELS,
  STATUS_SEVERITY,
  formatCurrency,
  formatDate,
} from "@/commons/order-utils";

export const OrderDetailPage = () => {
  const { id } = useParams();
  const navigate = useNavigate();
  const toast = useRef<Toast>(null);
  const fileInput = useRef<HTMLInputElement>(null);
  const { hasPermission } = useAuth();
  const canEdit = hasPermission("ROLE_ADMIN") || hasPermission("ROLE_OPERADOR");

  const [order, setOrder] = useState<IOrderDetail>();
  const [newStatus, setNewStatus] = useState<OrderStatus>();
  const [note, setNote] = useState("");
  const [trackingCode, setTrackingCode] = useState("");
  const [savingStatus, setSavingStatus] = useState(false);
  const [documentType, setDocumentType] = useState<DocumentType>("NOTA_FISCAL");
  const [file, setFile] = useState<File | null>(null);
  const [uploading, setUploading] = useState(false);

  useEffect(() => {
    loadData();
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [id]);

  const showMessage = (success: boolean, message?: string) => {
    toast.current?.show({
      severity: success ? "success" : "error",
      summary: success ? "Sucesso" : "Erro",
      detail: message,
      life: 4000,
    });
  };

  const loadData = async () => {
    const response = await OrderService.findById(Number(id));
    if (response.status === 200) {
      setOrder(response.data as IOrderDetail);
    } else {
      showMessage(false, response.message);
    }
  };

  const handleChangeStatus = async () => {
    if (!order || !newStatus) {
      return;
    }
    setSavingStatus(true);
    const response = await OrderService.changeStatus(order.id, {
      status: newStatus,
      note: note || undefined,
      trackingCode: trackingCode || undefined,
    });
    showMessage(response.success === true, response.message);
    if (response.success) {
      setOrder(response.data as IOrderDetail);
      setNewStatus(undefined);
      setNote("");
      setTrackingCode("");
    }
    setSavingStatus(false);
  };

  const handleUpload = async () => {
    if (!order || !file) {
      showMessage(false, "Selecione um arquivo.");
      return;
    }
    setUploading(true);
    const response = await OrderService.uploadDocument(order.id, file, documentType);
    showMessage(response.success === true, response.message);
    if (response.success) {
      setFile(null);
      if (fileInput.current) {
        fileInput.current.value = "";
      }
      loadData();
    }
    setUploading(false);
  };

  const handleOpenDocument = async (document: IDocument) => {
    const blob = await OrderService.downloadDocument(document.id);
    if (blob) {
      window.open(URL.createObjectURL(blob), "_blank");
    } else {
      showMessage(false, "Não foi possível abrir o documento.");
    }
  };

  const handleDownloadDocument = async (document: IDocument) => {
    const blob = await OrderService.downloadDocument(document.id);
    if (blob) {
      const link = window.document.createElement("a");
      link.href = URL.createObjectURL(blob);
      link.download = document.originalName;
      link.click();
      URL.revokeObjectURL(link.href);
    } else {
      showMessage(false, "Não foi possível baixar o documento.");
    }
  };

  if (!order) {
    return (
      <div className="p-4">
        <Toast ref={toast} />
        Carregando...
      </div>
    );
  }

  const statusOptions = order.nextStatuses.map((status) => ({
    label: STATUS_LABELS[status],
    value: status,
  }));

  return (
    <div className="p-4 flex flex-column gap-3">
      <Toast ref={toast} />

      <div className="flex align-items-center gap-3">
        <Button icon="pi pi-arrow-left" className="p-button-text" onClick={() => navigate("/orders")} />
        <h2 className="text-xl m-0">Pedido #{order.id}</h2>
        <Tag value={STATUS_LABELS[order.status]} severity={STATUS_SEVERITY[order.status]} />
      </div>

      <Card>
        <div className="grid">
          <div className="col-12 md:col-3">
            <div className="text-500">Data</div>
            <div className="font-semibold">{formatDate(order.orderDate)}</div>
          </div>
          <div className="col-12 md:col-3">
            <div className="text-500">Cliente</div>
            <div className="font-semibold">{order.customer.name}</div>
            <small>{order.customer.email}</small>
          </div>
          <div className="col-12 md:col-3">
            <div className="text-500">Total</div>
            <div className="font-semibold">{formatCurrency(order.total)}</div>
          </div>
          <div className="col-12 md:col-3">
            <div className="text-500">Código de rastreio</div>
            <div className="font-semibold">{order.trackingCode || "-"}</div>
          </div>
        </div>
      </Card>

      <Card title="Itens">
        <DataTable value={order.items} stripedRows>
          <Column field="productName" header="Produto" />
          <Column field="quantity" header="Quantidade" />
          <Column
            header="Valor unitário"
            body={(item: IOrderItem) => formatCurrency(item.unitPrice)}
          />
          <Column header="Subtotal" body={(item: IOrderItem) => formatCurrency(item.subtotal)} />
        </DataTable>
      </Card>

      {canEdit && (
        <Card title="Alterar situação">
          {statusOptions.length === 0 ? (
            <p className="m-0">Este pedido está finalizado e não pode mais ser alterado.</p>
          ) : (
            <div className="flex flex-column gap-3">
              <Dropdown
                value={newStatus}
                options={statusOptions}
                onChange={(e) => setNewStatus(e.value)}
                placeholder="Nova situação"
                className="w-full md:w-20rem"
              />
              {newStatus === "EM_TRANSPORTE" && (
                <InputText
                  value={trackingCode}
                  onChange={(e) => setTrackingCode(e.target.value)}
                  placeholder="Código de rastreio"
                  className="w-full md:w-20rem"
                />
              )}
              <InputTextarea
                value={note}
                onChange={(e) => setNote(e.target.value)}
                placeholder="Observação interna (opcional)"
                rows={2}
                maxLength={500}
              />
              <div>
                <Button
                  label="Salvar situação"
                  icon="pi pi-check"
                  onClick={handleChangeStatus}
                  loading={savingStatus}
                  disabled={!newStatus || savingStatus}
                />
              </div>
            </div>
          )}
        </Card>
      )}

      <Card title="Documentos">
        {canEdit && (
          <div className="flex flex-wrap gap-2 align-items-center mb-3">
            <Dropdown
              value={documentType}
              options={DOCUMENT_OPTIONS}
              onChange={(e) => setDocumentType(e.value)}
              className="w-full md:w-16rem"
            />
            <input
              ref={fileInput}
              type="file"
              accept=".pdf,.png,.jpg,.jpeg"
              onChange={(e) => setFile(e.target.files?.[0] ?? null)}
            />
            <Button
              label="Anexar"
              icon="pi pi-upload"
              onClick={handleUpload}
              loading={uploading}
              disabled={!file || uploading}
            />
          </div>
        )}
        <DataTable value={order.documents} stripedRows emptyMessage="Nenhum documento anexado.">
          <Column header="Tipo" body={(doc: IDocument) => DOCUMENT_LABELS[doc.type]} />
          <Column field="originalName" header="Arquivo" />
          <Column header="Enviado em" body={(doc: IDocument) => formatDate(doc.uploadDate)} />
          <Column field="userName" header="Enviado por" />
          <Column
            header="Ações"
            body={(doc: IDocument) => (
              <div className="flex gap-2">
                <Button
                  icon="pi pi-external-link"
                  className="p-button-sm p-button-text"
                  onClick={() => handleOpenDocument(doc)}
                  tooltip="Visualizar"
                />
                <Button
                  icon="pi pi-download"
                  className="p-button-sm p-button-text"
                  onClick={() => handleDownloadDocument(doc)}
                  tooltip="Baixar"
                />
              </div>
            )}
          />
        </DataTable>
      </Card>

      <Card title="Histórico">
        <DataTable value={order.history} stripedRows emptyMessage="Nenhuma alteração registrada.">
          <Column header="Data" body={(h: IStatusHistory) => formatDate(h.changedAt)} />
          <Column
            header="De"
            body={(h: IStatusHistory) => (h.previousStatus ? STATUS_LABELS[h.previousStatus] : "-")}
          />
          <Column header="Para" body={(h: IStatusHistory) => STATUS_LABELS[h.newStatus]} />
          <Column header="Alterado por" body={(h: IStatusHistory) => h.userName || "Sistema"} />
          <Column field="note" header="Observação" />
        </DataTable>
      </Card>
    </div>
  );
};
