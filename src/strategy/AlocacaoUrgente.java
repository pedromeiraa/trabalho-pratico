package strategy;

import model.Tecnico;
import java.util.List;

public class AlocacaoUrgente implements AlocacaoStrategy {

    @Override
    public Tecnico selecionarTecnico(List<Tecnico> tecnicos) {
        for (Tecnico tecnico : tecnicos) {
            if (tecnico.isDisponivel() && tecnico.getEspecialidade().equals("PRONTA_RESPOSTA")) {
                return tecnico;
            }
        }
        return null;
    }
}