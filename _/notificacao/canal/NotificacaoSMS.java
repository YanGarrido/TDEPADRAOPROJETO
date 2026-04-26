package notificacao.canal;

public class NotificacaoSMS implements CanalNotificacao{
    @Override
    public void enviar(String mensagem){
       System.out.println("Enviando SMS: " + mensagem);
            // Lógica complexa de conexão com operadora
    }
}