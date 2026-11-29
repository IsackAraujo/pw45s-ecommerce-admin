import type { IResponse, IUserAdminUpdate } from "@/commons/types";
import { api } from "@/lib/axios";

const userAdminURL = "/admin/users";

const findAll = async (page: number, size: number): Promise<IResponse> => {
  let response = {} as IResponse;
  try {
    const data = await api.get(userAdminURL, { params: { page, size, sort: "id" } });
    response = {
      status: 200,
      success: true,
      message: "Lista de usuários carregada com sucesso!",
      data: data.data,
    };
  } catch (err: any) {
    response = {
      status: err.response?.status,
      success: false,
      message: err.response?.data?.message || "Falha ao carregar a lista de usuários",
      data: err.response?.data,
    };
  }
  return response;
};

const update = async (id: number, user: IUserAdminUpdate): Promise<IResponse> => {
  let response = {} as IResponse;
  try {
    const data = await api.put(`${userAdminURL}/${id}`, user);
    response = {
      status: 200,
      success: true,
      message: "Usuário atualizado com sucesso!",
      data: data.data,
    };
  } catch (err: any) {
    response = {
      status: err.response?.status,
      success: false,
      message: err.response?.data?.message || "Falha ao atualizar o usuário",
      data: err.response?.data,
    };
  }
  return response;
};

const UserAdminService = {
  findAll,
  update,
};

export default UserAdminService;
