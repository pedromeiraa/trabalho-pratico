package model;


public class OrdemServico {
    private String id;
    private Evento evento;
    private Tecnico tecnicoAlocado;
    private String status;

    public OrdemServico(String id, Evento evento, Tecnico tecnicoAlocado) {
        this.id = id;
        this.evento = evento;
        this.tecnicoAlocado = tecnicoAlocado;
        this.status = "ABERTA";
    }
    public String getId() { return id; }
    public Evento getEvento() { return evento; }
    public Tecnico getTecnicoAlocado() { return tecnicoAlocado; }
    public String getStatus() { return status; }
}