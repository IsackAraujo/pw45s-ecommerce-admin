import type { IResponse } from "@/commons/types";
import { api } from "@/lib/axios";

const getDashboard = async (): Promise<IResponse> => {
  let response = {} as IResponse;
  try {
    const data = await api.get("/dashboard");
    response = {
      status: 200,
      success: true,
      message: "Dashboard carregado com sucesso!",
      data: data.data,
    };
  } catch (err: any) {
    response = {
      status: err.response?.status,
      success: false,
      message: "Falha ao carregar o dashboard",
      data: err.response?.data,
    };
  }
  return response;
};

const DashboardService = {
  getDashboard,
};

export default DashboardService;
