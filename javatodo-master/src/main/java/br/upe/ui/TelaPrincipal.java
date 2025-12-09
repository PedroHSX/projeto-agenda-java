package br.upe.ui;

import br.upe.controller.TarefaControlador;
import br.upe.model.Tarefa;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class TelaPrincipal {
    private JPanel pnlMain;
    private JTextField txtDescricaoTarefa;
    private JButton btnAdicionarTarefa;
    private JPanel pnlAdicionar;

    // O Java vai procurar esse componente no .form
    private JTable tblTarefas;

    private JCheckBox chkExibirFinalizadas;
    private JComboBox<String> cmbPrioridade;

    private List<Tarefa> tarefas;
    private TarefaControlador controlador;

    public TelaPrincipal() {
        super();
        tarefas = new ArrayList<>();

        // Inicializa Controlador
        controlador = new TarefaControlador();

        // Configura a Tabela com segurança
        if (tblTarefas != null) {
            tblTarefas.setModel(controlador.getTarefaTableModel());
            tblTarefas.getColumnModel().getColumn(0).setMaxWidth(30);
            tblTarefas.getColumnModel().getColumn(0).setMinWidth(30);
            // Tenta forçar a altura da linha para ficar mais visível
            tblTarefas.setRowHeight(25);
        }

        // Configura o ComboBox de Prioridade
        if (cmbPrioridade != null) {
            cmbPrioridade.addItem("Alta");
            cmbPrioridade.addItem("Média");
            cmbPrioridade.addItem("Baixa");
            cmbPrioridade.setSelectedIndex(1);
        }

        // Ações
        btnAdicionarTarefa.addActionListener(e -> {
            if (!txtDescricaoTarefa.getText().isEmpty()) {
                adicionarTarefa(txtDescricaoTarefa.getText());
                txtDescricaoTarefa.setText("");
            }
        });

        chkExibirFinalizadas.addActionListener(e -> {
            boolean selecionado = ((JCheckBox) e.getSource()).isSelected();
            controlador.exibirFinalizadas(selecionado);
        });
    }

    private void adicionarTarefa(String texto) {
        String prioridadeSelecionada = "Média";
        if (cmbPrioridade != null && cmbPrioridade.getSelectedItem() != null) {
            prioridadeSelecionada = (String) cmbPrioridade.getSelectedItem();
        }

        Tarefa tarefa = new Tarefa(texto, tarefas.size(), prioridadeSelecionada);
        controlador.adicionarTarefaAtiva(tarefa);

        if(tblTarefas != null) {
            tblTarefas.revalidate();
            tblTarefas.repaint();
        }
    }

    public JPanel getPnlMain() {
        return this.pnlMain;
    }
}