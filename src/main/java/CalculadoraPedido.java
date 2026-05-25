public class CalculadoraPedido {

    private static final double LIMITE_FRETE_GRATIS = 150.00;
    private static final double VALOR_FRETE = 20.00;
    private static final double DESCONTO_VIP = 0.05;
    private static final double DESCONTO_PROMO10 = 0.10;

    public double calcularTotal(Pedido pedido) {
        double total = pedido.getValorProdutos();

        if (pedido.possuiCupomPromo10()) {
            total = total * (1 - DESCONTO_PROMO10);
        }

        if (pedido.isClienteVip()) {
            total = total * (1 - DESCONTO_VIP);
        }

        if (total < LIMITE_FRETE_GRATIS) {
            total = total + VALOR_FRETE;
        }

        return total;
    }
}
