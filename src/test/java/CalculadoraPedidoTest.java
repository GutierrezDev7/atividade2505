import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculadoraPedidoTest {

    // --- Testes de regressão (regras antigas, sem cupom) ---

    @Test
    void deveCobrarFreteQuandoPedidoForMenorQue150() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        Pedido pedido = new Pedido(100.00, false);

        double total = calculadora.calcularTotal(pedido);

        assertEquals(120.00, total, 0.01);
    }

    @Test
    void deveDarFreteGratisQuandoPedidoForIgualA150() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        Pedido pedido = new Pedido(150.00, false);

        double total = calculadora.calcularTotal(pedido);

        assertEquals(150.00, total, 0.01);
    }

    @Test
    void deveAplicarDescontoParaClienteVip() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        Pedido pedido = new Pedido(200.00, true);

        double total = calculadora.calcularTotal(pedido);

        assertEquals(190.00, total, 0.01);
    }

    @Test
    void deveManterFreteGratisParaVipComPedidoAcimaDe150() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        Pedido pedido = new Pedido(160.00, true);

        double total = calculadora.calcularTotal(pedido);

        assertEquals(152.00, total, 0.01);
    }

    @Test
    void deveCobrarFreteParaVipQuandoValorComDescontoFicarAbaixoDe150() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        Pedido pedido = new Pedido(100.00, true);

        double total = calculadora.calcularTotal(pedido);

        assertEquals(115.00, total, 0.01);
    }

    // --- Testes da nova funcionalidade (cupom PROMO10) ---

    @Test
    void deveAplicarDescontoPromo10EmPedidoComum() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        Pedido pedido = new Pedido(100.00, false, "PROMO10");

        double total = calculadora.calcularTotal(pedido);

        assertEquals(110.00, total, 0.01);
    }

    @Test
    void deveAplicarPromo10EVipEmPedidoVip() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        Pedido pedido = new Pedido(200.00, true, "PROMO10");

        double total = calculadora.calcularTotal(pedido);

        assertEquals(171.00, total, 0.01);
    }

    @Test
    void deveCobrarFreteQuandoPromo10AproximarValorDaFaixaDeFrete() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        Pedido pedido = new Pedido(160.00, false, "PROMO10");

        double total = calculadora.calcularTotal(pedido);

        assertEquals(164.00, total, 0.01);
    }

    @Test
    void deveManterFreteGratisQuandoPromo10DeixarValorIgualA150() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        Pedido pedido = new Pedido(166.67, false, "PROMO10");

        double total = calculadora.calcularTotal(pedido);

        assertEquals(150.00, total, 0.01);
    }

    @Test
    void naoDeveAplicarDescontoPromo10ComCupomDiferente() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        Pedido pedido = new Pedido(100.00, false, "OUTRO");

        double total = calculadora.calcularTotal(pedido);

        assertEquals(120.00, total, 0.01);
    }
} // atividade feita :)//