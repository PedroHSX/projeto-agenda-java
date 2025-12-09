package br.upe.controller;

import br.upe.model.Tarefa;
import br.upe.model.TarefaTableModel;

public class TarefaControlador {
    private TarefaTableModel tarefaTableModel;

    public TarefaControlador() {
        tarefaTableModel = new TarefaTableModel();
    }

    public void adicionarTarefaAtiva(Tarefa tarefa) {
        this.tarefaTableModel.getTarefasAtivas().add(tarefa);
    }

    public void exibirFinalizadas(boolean exibir) {
        tarefaTableModel.setExibirFinalizadas(exibir);
    }

    public TarefaTableModel getTarefaTableModel() {
        return tarefaTableModel;
    }
}