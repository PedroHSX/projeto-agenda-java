package br.upe.model;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

public class TarefaTableModel extends AbstractTableModel {
    private List<Tarefa> tarefasFinalizadas;
    private List<Tarefa> tarefasAtivas;
    private boolean exibirFinalizadas;

    public TarefaTableModel() {
        tarefasAtivas = new ArrayList<>();
        tarefasFinalizadas = new ArrayList<>();
    }

    @Override
    public int getRowCount() {
        return tarefasAtivas.size();
    }

    @Override
    public int getColumnCount() {
        return 3; // Checkbox, Tarefas, Prioridades
    }

    @Override
    public String getColumnName(int column) {
        // --- AQUI ESTÃO OS NOMES QUE VOCÊ PEDIU ---
        switch (column) {
            case 0: return "";             // Coluna do Checkbox (sem texto fica mais limpo)
            case 1: return "Tarefas";      // Nome alterado
            case 2: return "Prioridades";  // Nome alterado
            default: return "";
        }
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Tarefa tarefa = tarefasAtivas.get(rowIndex);
        switch (columnIndex) {
            case 0 : return tarefa.isFinalizada();
            case 1 : return tarefa.getDescricao();
            case 2 : return tarefa.getPrioridade();
        }
        return null;
    }

    @Override
    public Class<?> getColumnClass(int c) {
        switch (c) {
            case 0 : return Boolean.class;
            case 1 : return String.class;
            case 2 : return String.class;
        }
        return Object.class;
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return columnIndex == 0;
    }

    @Override
    public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
        if (columnIndex == 0) {
            Tarefa tarefa = tarefasAtivas.get(rowIndex);
            tarefa.setFinalizada((Boolean) aValue);

            if (this.exibirFinalizadas) {
                if ((Boolean) aValue) {
                    tarefasFinalizadas.add(tarefa);
                } else {
                    tarefasFinalizadas.remove(tarefa);
                }
            } else {
                if ((Boolean) aValue) {
                    tarefasAtivas.remove(tarefa);
                    tarefasFinalizadas.add(tarefa);
                }
            }
            this.fireTableDataChanged();
        }
    }

    public void setExibirFinalizadas(boolean selecionado) {
        this.exibirFinalizadas = selecionado;
        if (this.exibirFinalizadas) {
            this.tarefasAtivas.addAll(this.tarefasFinalizadas);
        } else {
            this.tarefasAtivas.removeAll(this.tarefasFinalizadas);
        }
        this.fireTableDataChanged();
    }

    public List<Tarefa> getTarefasAtivas() {
        return tarefasAtivas;
    }
}