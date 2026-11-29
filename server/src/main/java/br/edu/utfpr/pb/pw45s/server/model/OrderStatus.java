package br.edu.utfpr.pb.pw45s.server.model;

public enum OrderStatus {
    AGUARDANDO_PAGAMENTO("Aguardando pagamento"),
    PAGO("Pago"),
    EM_SEPARACAO("Em separação"),
    EM_TRANSPORTE("Em transporte"),
    ENTREGUE("Entregue"),
    CANCELADO("Cancelado");

    private final String description;

    OrderStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public boolean canChangeTo(OrderStatus next) {
        return switch (this) {
            case AGUARDANDO_PAGAMENTO -> next == PAGO || next == CANCELADO;
            case PAGO -> next == EM_SEPARACAO || next == CANCELADO;
            case EM_SEPARACAO -> next == EM_TRANSPORTE;
            case EM_TRANSPORTE -> next == ENTREGUE;
            case ENTREGUE, CANCELADO -> false;
        };
    }
}
