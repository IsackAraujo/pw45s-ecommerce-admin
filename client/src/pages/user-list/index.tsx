import { useEffect, useRef, useState } from "react";
import { DataTable } from "primereact/datatable";
import type { DataTablePageEvent } from "primereact/datatable";
import { Column } from "primereact/column";
import { Button } from "primereact/button";
import { Dropdown } from "primereact/dropdown";
import { InputSwitch } from "primereact/inputswitch";
import { Tag } from "primereact/tag";
import { Toast } from "primereact/toast";
import type { IPage, IUserAdmin } from "@/commons/types";
import UserAdminService from "@/services/user-admin-service";

const PERFIL_OPTIONS = [
  { label: "Administrador", value: "ADMIN" },
  { label: "Operador", value: "OPERADOR" },
  { label: "Visualizador", value: "VISUALIZADOR" },
];

export const UserListPage = () => {
  const [data, setData] = useState<IUserAdmin[]>([]);
  const [totalRecords, setTotalRecords] = useState(0);
  const [first, setFirst] = useState(0);
  const [rows, setRows] = useState(10);
  const [loading, setLoading] = useState(false);
  const toast = useRef<Toast>(null);

  useEffect(() => {
    loadData();
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [first, rows]);

  const loadData = async () => {
    setLoading(true);
    const response = await UserAdminService.findAll(first / rows, rows);
    if (response.status === 200) {
      const page = response.data as IPage<IUserAdmin>;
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

  const changeRow = (id: number, changes: Partial<IUserAdmin>) => {
    setData((prev) => prev.map((user) => (user.id === id ? { ...user, ...changes } : user)));
  };

  const handleSave = async (user: IUserAdmin) => {
    const response = await UserAdminService.update(user.id, {
      ativo: user.ativo,
      perfil: user.perfil,
    });
    toast.current?.show({
      severity: response.success ? "success" : "error",
      summary: response.success ? "Sucesso" : "Erro",
      detail: response.message,
      life: 3000,
    });
    loadData();
  };

  const onPage = (event: DataTablePageEvent) => {
    setFirst(event.first);
    setRows(event.rows);
  };

  return (
    <div className="card p-4">
      <Toast ref={toast} />
      <h2 className="text-xl mb-3">Usuários</h2>
      <DataTable
        value={data}
        lazy
        paginator
        first={first}
        rows={rows}
        totalRecords={totalRecords}
        onPage={onPage}
        loading={loading}
        stripedRows
        emptyMessage="Nenhum usuário encontrado."
      >
        <Column field="id" header="ID" style={{ width: "8%" }} />
        <Column field="displayName" header="Nome" />
        <Column field="username" header="Usuário" />
        <Column field="email" header="E-mail" />
        <Column
          header="Situação"
          body={(user: IUserAdmin) => (
            <Tag value={user.ativo ? "Ativo" : "Inativo"} severity={user.ativo ? "success" : "warning"} />
          )}
        />
        <Column
          header="Perfil"
          body={(user: IUserAdmin) => (
            <Dropdown
              value={user.perfil}
              options={PERFIL_OPTIONS}
              onChange={(e) => changeRow(user.id, { perfil: e.value })}
              placeholder="Sem perfil"
            />
          )}
        />
        <Column
          header="Ativo"
          body={(user: IUserAdmin) => (
            <InputSwitch
              checked={user.ativo}
              onChange={(e) => changeRow(user.id, { ativo: e.value ?? false })}
            />
          )}
        />
        <Column
          header="Ações"
          body={(user: IUserAdmin) => (
            <Button icon="pi pi-save" className="p-button-sm" onClick={() => handleSave(user)} tooltip="Salvar" />
          )}
        />
      </DataTable>
    </div>
  );
};
