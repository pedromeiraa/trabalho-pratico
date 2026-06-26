import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class CentralAtendimentoTest {

    private List<Tecnico> listaTecnicos;
    private Evento eventoUrgente;
    private Evento eventoHardware;

    @BeforeEach
    void setUp() {
        listaTecnicos = new ArrayList<>();
        
        Tecnico t1 = new Tecnico("1", "Pedro", "Hardware", true);
        Tecnico t2 = new Tecnico("2", "Igor", "Redes", false); 
        Tecnico t3 = new Tecnico("3", "Lucas", "Hardware", true);
        
        listaTecnicos.add(t1);
        listaTecnicos.add(t2);
        listaTecnicos.add(t3);

        eventoUrgente = new Evento("101", "Invasao", "Disparo de Alarme WT7", "ALTA");
        eventoHardware = new Evento("102", "Manutencao", "Falha de Hardware Comunique 80", "MEDIA");}

    @Test
    void deveSelecionarTecnicoDisponivelNaAlocacaoUrgente() {
        AlocacaoStrategy strategyUrgente = new AlocacaoUrgente();
        Tecnico selecionado = strategyUrgente.selecionarTecnico(listaTecnicos);

        assertNotNull(selecionado, "Deveria encontrar um técnico para o caso urgente.");
        assertTrue(selecionado.isDisponivel(), "O técnico alocado precisa estar disponível.");
    }

    @Test
    void deveSelecionarEspecialistaNaAlocacaoHardware() {
        AlocacaoStrategy strategyHardware = new AlocacaoHardware();
        Tecnico selecionado = strategyHardware.selecionarTecnico(listaTecnicos);

        assertNotNull(selecionado, "Deveria encontrar um técnico especialista.");
        assertEquals("Hardware", selecionado.getEspecialidade(), "O técnico precisa ser especialista em Hardware.");
        assertTrue(selecionado.isDisponivel(), "O especialista escolhido precisa estar disponível.");
    }

    @Test
    void deveCriarOrdemServicoComSucessoNoServico() {
        CentralAtendimentoService service = new CentralAtendimentoService();
        OrdemServico os = service.processarEvento(eventoUrgente, listaTecnicos);

        assertNotNull(os, "A Ordem de Serviço não deveria ser nula.");
        assertEquals(eventoUrgente, os.getEvento(), "A OS deve conter o evento processado.");
        assertNotNull(os.getTecnicoAlocado(), "A OS deve possuir um técnico alocado.");
        assertTrue(os.getTecnicoAlocado().isDisponivel(), "O técnico alocado na OS deve estar disponível.");
    }}