package model;

public class Evento {
    private String id;
    private String tipo;
    private String descricao;
    private String criticidade;

    public Evento(String id, String tipo, String descricao, String criticidade) {
        this.id = id;
        this.tipo = tipo;
        this.descricao = descricao;
        this.criticidade = criticidade;
    }
    public String getId() { return id; }
    public String getTipo() { return tipo; }
    public String getDescricao() { return descricao; }
    public String getCriticidade() { return criticidade; }
}