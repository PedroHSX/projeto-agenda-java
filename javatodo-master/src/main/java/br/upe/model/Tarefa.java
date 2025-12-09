package br.upe.model;

import java.time.LocalDate;

public class Tarefa {
    private String descricao;
    private LocalDate dataCriacao;
    private LocalDate dataFinalizacao;
    private LocalDate dataVencimento;
    private Boolean finalizada;
    private int ordem;
    private String prioridade;

    public Tarefa(String texto, int ordem, String prioridade) {
        this.dataCriacao = LocalDate.now();
        this.descricao = texto;
        this.ordem = ordem;
        this.prioridade = prioridade;
        this.finalizada = false;
    }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public Boolean isFinalizada() { return finalizada; }
    public void setFinalizada(Boolean finalizada) { this.finalizada = finalizada; }

    public String getPrioridade() { return prioridade; }
    public void setPrioridade(String prioridade) { this.prioridade = prioridade; }

    // Outros getters e setters não usados na tabela podem ficar omitidos ou mantidos
    public int getOrdem() { return ordem; }
}