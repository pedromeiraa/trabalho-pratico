package service;

import model.Evento;
import model.OrdemServico;
import model.Tecnico;
import strategy.AlocacaoStrategy;
import strategy.AlocacaoUrgente;
import strategy.AlocacaoHardware;

import java.util.List;

public class CentralAtendimentoService {

    public OrdemServico processarEvento(Evento evento, List<Tecnico> tecnicos) {
        AlocacaoStrategy strategy;

        if (evento.getCriticidade().equals("ALTA")) {
            strategy = new AlocacaoUrgente();
        } else {
            strategy = new AlocacaoHardware();
        }

        Tecnico tecnicoAlocado = strategy.selecionarTecnico(tecnicos);

        if (tecnicoAlocado == null) {
            System.out.println("ALERTA: Nenhum técnico disponível para o evento " + evento.getId());
        }

        String osId = "OS-" + evento.getId();
        return new OrdemServico(osId, evento, tecnicoAlocado);
    }
}