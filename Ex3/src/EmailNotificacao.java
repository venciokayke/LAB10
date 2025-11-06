public class EmailNotificacao implements Notificavel {
    private String emailUser;

    public EmailNotificacao(String emailUser) {
        this.emailUser = emailUser;
    }

    public String getEmailUser() {
        return emailUser;
    }

    public void setEmailUser(String emailUser) {
        this.emailUser = emailUser;
    }

    @Override
    public void enviarNotificacao(String mensagem) {
        System.out.println("Mensagem enviada ao email " + emailUser);
    }

}
