public class Paypal implements MetodoPagamento{
    
    private String usuario;

    public Paypal(String usuario) {
        this.usuario = usuario;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    @Override
    public boolean pagar(double valor) {
        if(usuario.matches("^[a-zA-Z]+$")){
            System.out.println("Pagamento processado");
            return true;
        }
        System.out.println("Usuario invalido, deve conter apenas letras.");
        return false;
    }

    @Override
    public String getNome() {
        return "Paypal";
    }
}
