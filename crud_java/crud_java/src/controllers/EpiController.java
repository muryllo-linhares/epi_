package controllers;

import models.Epi;
import repository.EpiRepository;
import views.EpiForm;
import views.EpiTableView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class EpiController {
    private EpiRepository repository;
    private EpiTableView tableView;
    
    public EpiController() {
        repository = new EpiRepository();
        tableView = new EpiTableView();
        inicializar();
    }

    private void inicializar() {
        atualizarTabela();

        JToolBar toolBar = new JToolBar();
        JButton adicionarButton = new JButton("Adicionar");
        JButton editarButton = new JButton("Editar");
        JButton deletarButton = new JButton("Deletar");
        toolBar.add(adicionarButton);
        toolBar.add(editarButton);
        toolBar.add(deletarButton);

        tableView.add(toolBar, java.awt.BorderLayout.NORTH);

        // Ações dos botões
        adicionarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                adicionarEpi();
            }
        });

        editarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editarEpi();
            }
        });

        deletarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deletarEpi();
            }
        });

        tableView.setVisible(true);
    }

    private void atualizarTabela() {
        List<Epi> epis = repository.obterTodosEpis();
        tableView.atualizarTabela(epis);
    }

    private void adicionarEpi() {
        EpiForm form = new EpiForm(tableView, "Adicionar EPI");
        form.setVisible(true);
        Epi novoEpi = form.getEpi();
        if (novoEpi != null) {
            repository.adicionarEpi(novoEpi);
            atualizarTabela();
        }
    }

    private void editarEpi() {
        int selectedId = tableView.getSelectedEpiId();
        if (selectedId != -1) {
            Epi epi = repository.obterEpiPorId(selectedId);
            if (epi != null) {
                EpiForm form = new EpiForm(tableView, "Editar EPI", epi);
                form.setVisible(true);
                Epi epiAtualizado = form.getEpi();
                if (epiAtualizado != null) {
                    epiAtualizado.setId_epi(selectedId);
                    repository.atualizarEpi(epiAtualizado);
                    atualizarTabela();
                }
            } else {
                JOptionPane.showMessageDialog(tableView, 
                    "EPI não encontrado.", 
                    "Erro", 
                    JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(tableView, 
                "Selecione um EPI para editar.",
                "Aviso", 
                JOptionPane.WARNING_MESSAGE);
        }
    }

    private void deletarEpi() {
        int selectedId = tableView.getSelectedEpiId();
        if (selectedId != -1) {
            int confirm = JOptionPane.showConfirmDialog(
                tableView,
                "Tem certeza que deseja deletar este EPI?",
                "Confirmar Deleção",
                JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                repository.deletarEpi(selectedId);
                atualizarTabela();
            }
        } else {
            JOptionPane.showMessageDialog(
                tableView,
                "Selecione um EPI para deletar.",
                "Aviso",
                JOptionPane.WARNING_MESSAGE);
        }
    }

    public void iniciar() {
        // Método mantido para compatibilidade
        System.out.println("Controlador de EPI iniciado.");
    }
}