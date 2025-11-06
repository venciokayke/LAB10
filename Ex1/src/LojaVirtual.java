public class LojaVirtual {
    public void processarCompra(double valor, MetodoPagamento metodo) {
        System.out.println("Processando pagamento via: " + metodo.getNome());
        if (metodo.pagar(valor)) {
            System.out.println("Compra processada com sucesso.");
        } else {
            System.out.println("Erro no pagamento.");
        }
        System.out.println("--------------------------------------");
    }
}
