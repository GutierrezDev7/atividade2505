

## Testes que garantem a **nova funcionalidade**

| Teste | O que valida |
|-------|----------------|
| `deveAplicarDescontoPromo10EmPedidoComum` | 10% no valor dos produtos + frete |
| `deveAplicarPromo10EVipEmPedidoVip` | Cupom e VIP no mesmo pedido |
| `deveCobrarFreteQuandoPromo10AproximarValorDaFaixaDeFrete` | Cupom reduz valor e passa a cobrar frete |
| `deveManterFreteGratisQuandoPromo10DeixarValorIgualA150` | Limite exato de frete grátis com cupom |
| `naoDeveAplicarDescontoPromo10ComCupomDiferente` | Só `PROMO10` ativa o desconto |

## Testes de **regressão** (regras antigas)

| Teste | O que valida |
|-------|----------------|
| `deveCobrarFreteQuandoPedidoForMenorQue150` | Frete em pedido comum |
| `deveDarFreteGratisQuandoPedidoForIgualA150` | Frete grátis no limite |
| `deveAplicarDescontoParaClienteVip` | Desconto VIP sem cupom |
| `deveManterFreteGratisParaVipComPedidoAcimaDe150` | VIP não quebra frete grátis |
| `deveCobrarFreteParaVipQuandoValorComDescontoFicarAbaixoDe150` | VIP com frete quando total &lt; 150 |

## Importância dos testes de regressão

Ao incluir o cupom, é fácil alterar por engano a ordem dos descontos ou o momento em que o frete é calculado.
Os testes de regressão executam os cenários que **já funcionavam** (frete, VIP, limites) e falham se alguma regra antiga for quebrada. 
Assim, a nova feature e o comportamento estável do sistema são verificados automaticamente a cada `mvn test`.


