class Carrinho {
    private PagamentoStrategy estrategia;

    public void setEstrategia(PagamentoStrategy estrategia) {
        this.estrategia = estrategia;
    }

    public void finalizarCompra(double valor) {
        if (estrategia == null) {
            System.out.println("Nenhuma forma de pagamento definida.");
            return;
        }
        estrategia.pagar(valor);
    }
}