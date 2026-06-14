import model.Evento;
import model.OrdemServico;
import model.Tecnico;
import service.CentralAtendimentoService;

import java.util.ArrayList;
import java.util.List;

public class MainTeste {
    public static void main(String[] args) {
        System.out.println("=== INICIANDO TESTES DO SISTEMA DE SEGURANÇA ===");

        List<Tecnico> listaTecnicos = new ArrayList<>();
        listaTecnicos.add(new Tecnico("1", "João Instalador", "INFRAESTRUTURA", true));
        listaTecnicos.add(new Tecnico("2", "Igor Ronda", "PRONTA_RESPOSTA", true));

        CentralAtendimentoService servico = new CentralAtendimentoService();
        System.out.println("\n[Teste 1] Processando evento de Invasão (Criticidade ALTA)...");
        Evento eventoInvasao = new Evento("EV-001", "DISPARO_ALARME", "Sensor de presença violado", "ALTA");

        OrdemServico osUrgente = servico.processarEvento(eventoInvasao, listaTecnicos);
        if (osUrgente.getTecnicoAlocado() != null && osUrgente.getTecnicoAlocado().getNome().equals("Igor Ronda")) {
            System.out.println("SUCESSO: O sistema alocou corretamente o ronda Igor para a emergência!");
        } else {
            System.out.println("FALHA: O técnico incorreto foi alocado para a emergência.");
        }

        System.out.println("\n[Teste 2] Processando queda de conexão de hardware (Criticidade BAIXA)...");
        Evento eventoHardware = new Evento("EV-002", "QUEDA_CONEXAO", "Videoporteiro Allo WT7 offline", "BAIXA");

        OrdemServico osHardware = servico.processarEvento(eventoHardware, listaTecnicos);

        if (osHardware.getTecnicoAlocado() != null && osHardware.getTecnicoAlocado().getNome().equals("João Instalador")) {
            System.out.println("SUCESSO: O sistema alocou corretamente o técnico João para a manutenção de infraestrutura!");
        } else {
            System.out.println("FALHA: O técnico incorreto foi alocado para o hardware.");
        }

        System.out.println("\n=== FIM DOS TESTES ===");
    }
}