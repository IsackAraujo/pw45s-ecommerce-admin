import type { DocumentType, OrderStatus } from "@/commons/types";

export const STATUS_LABELS: Record<OrderStatus, string> = {
  AGUARDANDO_PAGAMENTO: "Aguardando pagamento",
  PAGO: "Pago",
  EM_SEPARACAO: "Em separação",
  EM_TRANSPORTE: "Em transporte",
  ENTREGUE: "Entregue",
  CANCELADO: "Cancelado",
};

export const STATUS_SEVERITY: Record<
  OrderStatus,
  "success" | "info" | "warning" | "danger" | "secondary" | "contrast"
> = {
  AGUARDANDO_PAGAMENTO: "warning",
  PAGO: "info",
  EM_SEPARACAO: "secondary",
  EM_TRANSPORTE: "contrast",
  ENTREGUE: "success",
  CANCELADO: "danger",
};

export const DOCUMENT_LABELS: Record<DocumentType, string> = {
  NOTA_FISCAL: "Nota fiscal",
  COMPROVANTE_PAGAMENTO: "Comprovante de pagamento",
  OUTRO: "Outro",
};

export const STATUS_OPTIONS = (Object.keys(STATUS_LABELS) as OrderStatus[]).map(
  (status) => ({ label: STATUS_LABELS[status], value: status })
);

export const DOCUMENT_OPTIONS = (Object.keys(DOCUMENT_LABELS) as DocumentType[]).map(
  (type) => ({ label: DOCUMENT_LABELS[type], value: type })
);

export const formatCurrency = (value: number) =>
  value.toLocaleString("pt-BR", { style: "currency", currency: "BRL" });

export const formatDate = (value: string) =>
  new Date(value).toLocaleString("pt-BR", {
    dateStyle: "short",
    timeStyle: "short",
  });

export const toIsoDate = (date: Date) => {
  const month = String(date.getMonth() + 1).padStart(2, "0");
  const day = String(date.getDate()).padStart(2, "0");
  return `${date.getFullYear()}-${month}-${day}`;
};
