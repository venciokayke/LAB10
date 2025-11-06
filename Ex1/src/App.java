public class App {
    public static void main(String[] args){
        LojaVirtual loja = new LojaVirtual();

        CartaoCredito cartao = new CartaoCredito(1000);
        Boleto boleto = new Boleto();
        Paypal paypal = new Paypal("jose");

        loja.processarCompra(1500, cartao);
        loja.processarCompra(1500, paypal);
        loja.processarCompra(1500, boleto);

    }
}
