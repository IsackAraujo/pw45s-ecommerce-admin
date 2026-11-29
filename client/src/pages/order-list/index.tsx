import { useEffect, useRef, useState } from "react";
import { DataTable } from "primereact/datatable";
import type { DataTablePageEvent, DataTableSortEvent } from "primereact/datatable";
import { Column } from "primereact/column";
import { Button } from "primereact/button";
import { Dropdown } from "primereact/dropdown";
import { InputText } from "primereact/inputtext";
import { Calendar } from "primereact/calendar";
import { Tag } from "primereact/tag";
import { Toast } from "primereact/toast";
import { useNavigate, useSearchParams } from "react-router-dom";
import type { IOrderList, IPage, OrderStatus } from "@/commons/types";
import OrderService from "@/services/order-service";
import {
  STATUS_LABELS,
  STATUS_OPTIONS,
  STATUS_SEVERITY,
  formatCurrency,
  formatDate,
  toIsoDate,
} from "@/commons/order-utils";

export const OrderListPage = () => {
  const [searchParams] = useSearchParams();
  const [data, setData] = useState<IOrderList[]>([]);
  const [totalRecords, setTotalRecords] = useState(0);
  const [loading, setLoading] = useState(false);
  const [first, setFirst] = useState(0);
  const [rows, setRows] = useState(10);
  const [sortField, setSortField] = useState("orderDate");
  const [sortOrder, setSortOrder] = useState<1 | -1>(-1);
  const [status, setStatus] = useState<OrderStatus | undefined>(
    (searchParams.get("status") as OrderStatus) || undefined
  );
  const [customer, setCustomer] = useState("");
  const [start, setStart] = useState<Date | null>(null);
  const [end, setEnd] = useState<Date | null>(null);
  const navigate = useNavigate();
  const toast = useRef<Toast>(null);

  useEffect(() => {
    loadData();
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [first, rows, sortField, sortOrder]);

  const loadData = async () => {
    setLoading(true);
    const response = await OrderService.findAll({
      status,
      customer: customer || undefined,
      start: start ? toIsoDate(start) : undefined,
      end: end ? toIsoDate(end) : undefined,
      page: first / rows,
      size: rows,
      sort: `${sortField},${sortOrder === 1 ? "asc" : "desc"}`,
    });
    if (response.status === 200) {
      const page = response.data as IPage<IOrderList>;
      setData(page.content);
      setTotalRecords(page.page.totalElements);
    } else {
      toast.current?.show({
        severity: "error",
        summary: "Erro",
        detail: response.message,
        life: 3000,
      });
    }
    setLoading(false);
  };

  const handleFilter = () => {
    if (first === 0) {
      loadData();
    } else {
      setFirst(0);
    }
  };

  const handleClear = () => {
    setStatus(undefined);
    setCustomer("");
    setStart(null);
    setEnd(null);
  };

  const onPage = (event: DataTablePageEvent) => {
    setFirst(event.first);
    setRows(event.rows);
  };

  const onSort = (event: DataTableSortEvent) => {
    setSortField(event.sortField);
    setSortOrder(event.sortOrder === 1 ? 1 : -1);
  };

  const statusTemplate = (rowData: IOrderList) => (
    <Tag value={STATUS_LABELS[rowData.status]} severity={STATUS_SEVERITY[rowData.status]} />
  );

  const actionTemplate = (rowData: IOrderList) => (
    <Button
      icon="pi pi-eye"
      className="p-button-sm p-button-text"
      onClick={() => navigate(`/orders/${rowData.id}`)}
      tooltip="Detalhes"
    />
  );

  return (
    <div className="card p-4">
      <Toast ref={toast} />
      <h2 className="text-xl mb-3">Pedidos</h2>

      <div className="flex flex-wrap gap-2 mb-3 align-items-end">
        <Dropdown
          value={status}
          options={STATUS_OPTIONS}
          onChange={(e) => setStatus(e.value)}
          placeholder="Situação"
          showClear
          className="w-full md:w-14rem"
        />
        <InputText
          value={customer}
          onChange={(e) => setCustomer(e.target.value)}
          placeholder="Cliente"
          className="w-full md:w-14rem"
        />
        <Calendar
          value={start}
          onChange={(e) => setStart(e.value ?? null)}
          placeholder="Data inicial"
          dateFormat="dd/mm/yy"
          showIcon
        />
        <Calendar
          value={end}
          onChange={(e) => setEnd(e.value ?? null)}
          placeholder="Data final"
          dateFormat="dd/mm/yy"
          showIcon
        />
        <Button label="Filtrar" icon="pi pi-search" onClick={handleFilter} />
        <Button label="Limpar" icon="pi pi-times" className="p-button-outlined" onClick={handleClear} />
      </div>

      <DataTable
        value={data}
        lazy
        paginator
        first={first}
        rows={rows}
        totalRecords={totalRecords}
        rowsPerPageOptions={[5, 10, 20, 50]}
        onPage={onPage}
        sortField={sortField}
        sortOrder={sortOrder}
        onSort={onSort}
        loading={loading}
        stripedRows
        emptyMessage="Nenhum pedido encontrado."
      >
        <Column field="id" header="Nº" sortable style={{ width: "8%" }} />
        <Column
          field="orderDate"
          header="Data"
          sortable
          body={(rowData: IOrderList) => formatDate(rowData.orderDate)}
        />
        <Column field="customerName" sortField="customer.name" header="Cliente" sortable />
        <Column field="status" header="Situação" sortable body={statusTemplate} />
        <Column
          field="total"
          header="Total"
          sortable
          body={(rowData: IOrderList) => formatCurrency(rowData.total)}
        />
        <Column body={actionTemplate} header="Ações" style={{ width: "8%" }} />
      </DataTable>
    </div>
  );
};
