package strategy;

import model.Tecnico;
import java.util.List;

public class AlocacaoHardware implements AlocacaoStrategy {

    @Override
    public Tecnico selecionarTecnico(List<Tecnico> tecnicos) {
        for (Tecnico tecnico : tecnicos) {
            if (tecnico.isDisponivel() && tecnico.getEspecialidade().equals("INFRAESTRUTURA")) {
                return tecnico;
            }
        }
        return null;
    }
}