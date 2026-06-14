package model;


public class Tecnico {
    private String id;
    private String nome;
    private String especialidade;
    private boolean disponivel;

    public Tecnico(String id, String nome, String especialidade, boolean disponivel) {
        this.id = id;
        this.nome = nome;
        this.especialidade = especialidade;
        this.disponivel = disponivel;
    }
    public String getId() { return id; }
    public String getNome() { return nome; }
    public String getEspecialidade() { return especialidade; }
    public boolean isDisponivel() { return disponivel; }
}