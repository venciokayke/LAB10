public class CartaoCredito implements MetodoPagamento {
    private double limite;

    public CartaoCredito(double limite) {
        this.limite = limite;
    }

    public double getLimite() {
        return limite;
    }

    public void setLimite(double limite) {
        this.limite = limite;
    }

    @Override
    public boolean pagar(double valor) {
        if (valor <= limite) {
            limite -= valor;
            System.out.println("Pagamento com cartão de crédito aprovado. Valor debitado: " + valor);
            return true;
        } else {
            System.out.println("Pagamento com cartão de crédito rejeitado. Limite insuficiente.");
            return false;
        }
    }

    @Override
    public String getNome() {
        return "Cartao de Credito";
    }

}
