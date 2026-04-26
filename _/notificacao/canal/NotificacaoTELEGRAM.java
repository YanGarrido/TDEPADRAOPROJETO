package notificacao.canal;

public class NotificacaoTELEGRAM implements CanalNotificacao{
    @Override
    public void enviar(String mensagem){
       System.out.println("Enviando TELEGRAM: " + mensagem);
            // Lógica complexa de conexão com operadora
    }
}