export interface IUserRegister {
  displayName: string;
  username: string;
  email: string;
  password: string;
}

export interface IResponse {
  status?: number;
  success?: boolean;
  message?: string;
  data?: object
}

export interface IUserLogin {
  username: string;
  password: string;
}

export interface Authorities {
  authority: string;
}

export interface AuthenticatedUser {
  displayName: string;
  username: string;
  authorities: Authorities[];
}

export interface AuthenticationResponse {
  token: string;
  user: AuthenticatedUser;
}

export interface ICategory {
  id?: number;
  name: string;
}

export interface IProduct {
  id?: number;
  name: string;
  description: string;
  price: number;
  category: ICategory;
  imageName?: string;
  contentType?: string;
  imageFileName?: string;
  imageFile?: string;
}
export type OrderStatus =
  | "AGUARDANDO_PAGAMENTO"
  | "PAGO"
  | "EM_SEPARACAO"
  | "EM_TRANSPORTE"
  | "ENTREGUE"
  | "CANCELADO";

export type DocumentType = "NOTA_FISCAL" | "COMPROVANTE_PAGAMENTO" | "OUTRO";

export interface IPage<T> {
  content: T[];
  page: {
    size: number;
    number: number;
    totalElements: number;
    totalPages: number;
  };
}

export interface IUserAdmin {
  id: number;
  username: string;
  displayName: string;
  email?: string;
  ativo: boolean;
  perfil?: string;
}

export interface IUserAdminUpdate {
  ativo: boolean;
  perfil?: string;
}

export interface IOrderList {
  id: number;
  orderDate: string;
  status: OrderStatus;
  total: number;
  customerName: string;
  trackingCode?: string;
}

export interface ICustomer {
  id: number;
  name: string;
  email: string;
}

export interface IOrderItem {
  id: number;
  productName: string;
  quantity: number;
  unitPrice: number;
  subtotal: number;
}

export interface IDocument {
  id: number;
  type: DocumentType;
  originalName: string;
  contentType: string;
  uploadDate: string;
  userName?: string;
}

export interface IStatusHistory {
  id: number;
  previousStatus?: OrderStatus;
  newStatus: OrderStatus;
  note?: string;
  changedAt: string;
  userName?: string;
}

export interface IOrderDetail {
  id: number;
  orderDate: string;
  status: OrderStatus;
  total: number;
  trackingCode?: string;
  customer: ICustomer;
  items: IOrderItem[];
  documents: IDocument[];
  history: IStatusHistory[];
  nextStatuses: OrderStatus[];
}

export interface IStatusChange {
  status: OrderStatus;
  note?: string;
  trackingCode?: string;
}

export interface IOrderFilter {
  status?: OrderStatus;
  customer?: string;
  start?: string;
  end?: string;
  page: number;
  size: number;
  sort?: string;
}

export interface IMonthlySales {
  month: string;
  total: number;
}

export interface IDashboard {
  totalOrders: number;
  ordersByStatus: Record<string, number>;
  monthlySales: IMonthlySales[];
  totalSales: number;
}
