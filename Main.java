public class Main {
    public static void main(String[] args) {
        Carrinho carrinho = new Carrinho();

        carrinho.setEstrategia(new PagamentoPix());
        carrinho.finalizarCompra(150.0);

        carrinho.setEstrategia(new PagamentoCartao());
        carrinho.finalizarCompra(200.0);

        carrinho.setEstrategia(new PagamentoBoleto());
        carrinho.finalizarCompra(300.0);
    }
}