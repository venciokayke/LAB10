public class SMSNotificacao implements Notificavel{

    private String numeroUser;

    public SMSNotificacao(String numeroUser) {
        this.numeroUser = numeroUser;
    }

    public String getNumeroUser() {
        return numeroUser;
    }

    public void setNumeroUser(String numeroUser) {
        this.numeroUser = numeroUser;
    }

    @Override
    public void enviarNotificacao(String mensagem) {
        System.out.println("SMS enviado ao número " + numeroUser);
    }


}
