package strategy;

import model.Tecnico;
import java.util.List;

public interface AlocacaoStrategy {
    Tecnico selecionarTecnico(List<Tecnico> tecnicos);
}