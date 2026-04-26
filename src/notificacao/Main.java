package notificacao;

import notificacao.canal.NotificacaoEMAIL;
import notificacao.canal.NotificacaoSMS;
import notificacao.canal.NotificacaoTELEGRAM;
import notificacao.service.ServicoNotificacao;

public class Main {
    public static void main(String[] args){
        ServicoNotificacao servicoNotificacao = new ServicoNotificacao();

        servicoNotificacao.adicionarCanal(new NotificacaoEMAIL());
        servicoNotificacao.adicionarCanal(new NotificacaoSMS());
        servicoNotificacao.adicionarCanal(new NotificacaoTELEGRAM());

        servicoNotificacao.enviarMensagem("mensagem bem legal");
        System.out.println("---");
        servicoNotificacao.enviarMensagem(" ");
    }
}