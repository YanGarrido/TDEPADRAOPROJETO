package notificacao.service;

import notificacao.canal.CanalNotificacao;
import java.util.ArrayList;
import java.util.List;

public class ServicoNotificacao {

    private final List<CanalNotificacao> canais = new ArrayList<>();

    public void adicionarCanal(CanalNotificacao canal) {
        canais.add(canal);
    }

    public void enviarMensagem(String mensagem) {
        if (mensagem == null || mensagem.isBlank()) {
            System.out.println("Não se pode enviar mensagem vazia.");
            return;
        }

        for (CanalNotificacao canal : canais) {
            canal.enviar(mensagem);
        }
    }
}