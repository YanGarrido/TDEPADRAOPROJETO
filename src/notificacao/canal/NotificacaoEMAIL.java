package notificacao.canal;

public class NotificacaoEMAIL implements CanalNotificacao{
    @Override
    public void enviar(String mensagem){
        System.out.println("Enviando E-mail: " + mensagem);
            // Lógica complexa de conexão SMTP
    }
}