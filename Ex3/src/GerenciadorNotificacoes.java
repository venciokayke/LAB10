public class GerenciadorNotificacoes {
    public void enviar(Notificavel canal, String mensagem){
        System.out.println("Mensagem: " + mensagem);
        canal.enviarNotificacao(mensagem);

    }
}
