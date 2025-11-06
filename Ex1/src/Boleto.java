import java.util.Random;

public class Boleto implements MetodoPagamento {
    private String codigoBarras;

    public String getcodigoBarras() {
        return codigoBarras;
    }

    public void setcodigoBarras(String codigoBarras) {
        this.codigoBarras = codigoBarras;
    }

    public static String gerarCodigoAleatorio(int quantidadeDigitos) {
        Random random = new Random();
        StringBuilder codigo = new StringBuilder();

        for (int i = 0; i < quantidadeDigitos; i++) {
            codigo.append(random.nextInt(10));
        }

        return codigo.toString();
    }

    @Override
    public boolean pagar(double valor) {
        System.out.println("Codigo de barras: " + gerarCodigoAleatorio(8));
        System.out.println("Pagamento pendente. Deverá ser efetuado em 2 dias úteis.");
        return true;
    }

    @Override
    public String getNome() {
        return "Boleto";
    }

}
