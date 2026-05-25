public class Pedido {

    private final double valorProdutos;
    private final boolean clienteVip;
    private final String cupom;

    public Pedido(double valorProdutos, boolean clienteVip) {
        this(valorProdutos, clienteVip, null);
    }

    public Pedido(double valorProdutos, boolean clienteVip, String cupom) {
        this.valorProdutos = valorProdutos;
        this.clienteVip = clienteVip;
        this.cupom = cupom;
    }

    public double getValorProdutos() {
        return valorProdutos;
    }

    public boolean isClienteVip() {
        return clienteVip;
    }

    public String getCupom() {
        return cupom;
    }

    public boolean possuiCupomPromo10() {
        return "PROMO10".equals(cupom);
    }
}
