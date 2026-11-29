import type {
  DocumentType,
  IOrderFilter,
  IResponse,
  IStatusChange,
} from "@/commons/types";
import { api } from "@/lib/axios";

const orderURL = "/orders";

const getErrorMessage = (err: any, defaultMessage: string) =>
  err.response?.data?.message || defaultMessage;

const findAll = async (filter: IOrderFilter): Promise<IResponse> => {
  let response = {} as IResponse;
  try {
    const data = await api.get(orderURL, { params: filter });
    response = {
      status: 200,
      success: true,
      message: "Lista de pedidos carregada com sucesso!",
      data: data.data,
    };
  } catch (err: any) {
    response = {
      status: err.response?.status,
      success: false,
      message: getErrorMessage(err, "Falha ao carregar a lista de pedidos"),
      data: err.response?.data,
    };
  }
  return response;
};

const findById = async (id: number): Promise<IResponse> => {
  let response = {} as IResponse;
  try {
    const data = await api.get(`${orderURL}/${id}`);
    response = {
      status: 200,
      success: true,
      message: "Pedido carregado com sucesso!",
      data: data.data,
    };
  } catch (err: any) {
    response = {
      status: err.response?.status,
      success: false,
      message: getErrorMessage(err, "Falha ao carregar o pedido"),
      data: err.response?.data,
    };
  }
  return response;
};

const changeStatus = async (
  id: number,
  statusChange: IStatusChange
): Promise<IResponse> => {
  let response = {} as IResponse;
  try {
    const data = await api.put(`${orderURL}/${id}/status`, statusChange);
    response = {
      status: 200,
      success: true,
      message: "Situação do pedido alterada com sucesso!",
      data: data.data,
    };
  } catch (err: any) {
    response = {
      status: err.response?.status,
      success: false,
      message: getErrorMessage(err, "Falha ao alterar a situação do pedido"),
      data: err.response?.data,
    };
  }
  return response;
};

const uploadDocument = async (
  id: number,
  file: File,
  type: DocumentType
): Promise<IResponse> => {
  let response = {} as IResponse;
  try {
    const formData = new FormData();
    formData.append("file", file);
    formData.append("type", type);
    const data = await api.post(`${orderURL}/${id}/documents`, formData);
    response = {
      status: 201,
      success: true,
      message: "Documento anexado com sucesso!",
      data: data.data,
    };
  } catch (err: any) {
    response = {
      status: err.response?.status,
      success: false,
      message: getErrorMessage(err, "Falha ao anexar o documento"),
      data: err.response?.data,
    };
  }
  return response;
};

const downloadDocument = async (documentId: number): Promise<Blob | null> => {
  try {
    const data = await api.get(`${orderURL}/documents/${documentId}`, {
      responseType: "blob",
    });
    return data.data;
  } catch {
    return null;
  }
};

const OrderService = {
  findAll,
  findById,
  changeStatus,
  uploadDocument,
  downloadDocument,
};

export default OrderService;
