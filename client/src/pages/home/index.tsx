import { useEffect, useRef, useState } from "react";
import { Card } from "primereact/card";
import { Chart } from "primereact/chart";
import { Toast } from "primereact/toast";
import { useNavigate } from "react-router-dom";
import type { IDashboard, OrderStatus } from "@/commons/types";
import DashboardService from "@/services/dashboard-service";
import { STATUS_LABELS, formatCurrency } from "@/commons/order-utils";

const MONTHS = ["jan", "fev", "mar", "abr", "mai", "jun", "jul", "ago", "set", "out", "nov", "dez"];

export const HomePage = () => {
  const [dashboard, setDashboard] = useState<IDashboard>();
  const toast = useRef<Toast>(null);
  const navigate = useNavigate();

  useEffect(() => {
    loadData();
  }, []);

  const loadData = async () => {
    const response = await DashboardService.getDashboard();
    if (response.status === 200) {
      setDashboard(response.data as IDashboard);
    } else {
      toast.current?.show({
        severity: "error",
        summary: "Erro",
        detail: response.message,
        life: 3000,
      });
    }
  };

  const chartData = {
    labels: dashboard?.monthlySales.map((sale) => {
      const [year, month] = sale.month.split("-");
      return `${MONTHS[Number(month) - 1]}/${year.substring(2)}`;
    }),
    datasets: [
      {
        label: "Valor vendido (R$)",
        data: dashboard?.monthlySales.map((sale) => sale.total),
        backgroundColor: "#3B82F6",
      },
    ],
  };

  const chartOptions = {
    maintainAspectRatio: false,
    plugins: { legend: { display: false } },
  };

  return (
    <div className="p-4">
      <Toast ref={toast} />
      <h2 className="text-xl mb-3">Painel administrativo</h2>

      <div className="grid">
        <div className="col-12 md:col-6">
          <Card>
            <div className="text-500 mb-2">Total de pedidos</div>
            <div className="text-3xl font-bold">{dashboard?.totalOrders ?? "-"}</div>
          </Card>
        </div>
        <div className="col-12 md:col-6">
          <Card>
            <div className="text-500 mb-2">Vendido nos últimos 12 meses</div>
            <div className="text-3xl font-bold">
              {dashboard ? formatCurrency(dashboard.totalSales) : "-"}
            </div>
          </Card>
        </div>

        {dashboard &&
          (Object.keys(STATUS_LABELS) as OrderStatus[]).map((status) => (
            <div key={status} className="col-12 sm:col-6 lg:col-2">
              <Card
                className="cursor-pointer"
                onClick={() => navigate(`/orders?status=${status}`)}
              >
                <div className="text-500 mb-2">{STATUS_LABELS[status]}</div>
                <div className="text-2xl font-bold">
                  {dashboard.ordersByStatus[status] ?? 0}
                </div>
              </Card>
            </div>
          ))}

        <div className="col-12">
          <Card title="Valor vendido por mês">
            <div style={{ height: "320px" }}>
              <Chart type="bar" data={chartData} options={chartOptions} style={{ height: "100%" }} />
            </div>
          </Card>
        </div>
      </div>
    </div>
  );
};
