public class App {
    public static void main(String[] args){
        GerenciadorNotificacoes notificacoes = new GerenciadorNotificacoes();
        
        EmailNotificacao email = new EmailNotificacao("kayko@yahoo.com");
        SMSNotificacao sms = new SMSNotificacao("62981568852");
        PushNotificacao push = new PushNotificacao("15231658");

        notificacoes.enviar(email, "Hello World! 1");
        notificacoes.enviar(sms, "Hello World! 2");
        notificacoes.enviar(push, "Hello World! 2");
    }
}
