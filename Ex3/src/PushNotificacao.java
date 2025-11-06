public class PushNotificacao implements Notificavel{

    private String dispositivo;

    public PushNotificacao(String dispositivo) {
        this.dispositivo = dispositivo;
    }

    public String getDispositivo() {
        return dispositivo;
    }

    public void setDispositivo(String dispositivo) {
        this.dispositivo = dispositivo;
    }

    @Override
    public void enviarNotificacao(String mensagem) {
        System.out.println("Push enviado ao dispositivo " + dispositivo);
    }

}
