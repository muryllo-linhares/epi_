package views;

import models.Epi;

import javax.swing.*;
import javax.swing.text.MaskFormatter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class EpiForm extends JDialog {
    private JTextField nmEpiField;
    private JTextField caField;
    private JTextField validadeEpiField;
    private JTextField quantidadeField;
    private JButton salvarButton;
    private JButton cancelarButton;

    private Epi epi;
    private boolean isEditMode;

    public EpiForm(Frame parent, String title) {
        super(parent, title, true);
        this.isEditMode = false;
        this.epi = null;
        initializeComponents();
    }

    public EpiForm(Frame parent, String title, Epi epi) {
        super(parent, title, true);
        this.epi = epi;
        this.isEditMode = true;
        initializeComponents();
        preencherCampos();
    }

    private void initializeComponents() {
        nmEpiField = new JTextField(20);
        caField = new JTextField(10);
        quantidadeField = new JTextField(5);
        
        // Configurar máscara para data (dd/MM/yyyy)
        try {
            MaskFormatter dateMask = new MaskFormatter("##/##/####");
            dateMask.setPlaceholderCharacter('_');
            validadeEpiField = new JFormattedTextField(dateMask);
            validadeEpiField.setColumns(10);
        } catch (ParseException e) {
            validadeEpiField = new JTextField(10);
        }
        
        salvarButton = new JButton("Salvar");
        cancelarButton = new JButton("Cancelar");

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.add(new JLabel("Nome do EPI:*"));
        panel.add(nmEpiField);
        panel.add(new JLabel("CA (número):*"));
        panel.add(caField);
        panel.add(new JLabel("Validade (dd/MM/aaaa):*"));
        panel.add(validadeEpiField);
        panel.add(new JLabel("Quantidade:*"));
        panel.add(quantidadeField);
        panel.add(salvarButton);
        panel.add(cancelarButton);

        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        salvarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (validarCampos()) {
                    if (isEditMode) {
                        atualizarEpi();
                    } else {
                        adicionarEpi();
                    }
                    dispose();
                }
            }
        });

        cancelarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        this.add(panel);
        this.pack();
        this.setLocationRelativeTo(getParent());
    }

    private void preencherCampos() {
        if (epi != null) {
            nmEpiField.setText(epi.getNm_epi());
            caField.setText(String.valueOf(epi.getCa()));
            quantidadeField.setText(String.valueOf(epi.getQuantidade()));
            
            if (epi.getValidade_epi() != null) {
                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                validadeEpiField.setText(sdf.format(epi.getValidade_epi()));
            }
        }
    }

    private boolean validarCampos() {
        // Validar nome
        if (nmEpiField.getText().trim().isEmpty()) {
            mostrarErro("Nome do EPI é obrigatório", nmEpiField);
            return false;
        }

        // Validar CA (número)
        String caStr = caField.getText().trim();
        if (caStr.isEmpty()) {
            mostrarErro("CA é obrigatório", caField);
            return false;
        }
        
        try {
            Integer.parseInt(caStr);
        } catch (NumberFormatException e) {
            mostrarErro("CA deve ser um número inteiro", caField);
            return false;
        }

        // Validar quantidade
        String quantidadeStr = quantidadeField.getText().trim();
        if (quantidadeStr.isEmpty()) {
            mostrarErro("Quantidade é obrigatória", quantidadeField);
            return false;
        }
        
        try {
            int qtd = Integer.parseInt(quantidadeStr);
            if (qtd < 0) {
                mostrarErro("Quantidade não pode ser negativa", quantidadeField);
                return false;
            }
        } catch (NumberFormatException e) {
            mostrarErro("Quantidade deve ser um número inteiro", quantidadeField);
            return false;
        }

        // Validar data
        String dataStr = validadeEpiField.getText().trim();
        if (dataStr.isEmpty() || dataStr.contains("_")) {
            mostrarErro("Data de validade é obrigatória", validadeEpiField);
            return false;
        }
        
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            sdf.setLenient(false);
            Date data = sdf.parse(dataStr);
            
            // Verificar se a data não é no passado
            Date hoje = new Date();
            if (data.before(hoje)) {
                int resposta = JOptionPane.showConfirmDialog(this,
                    "A validade informada já passou. Deseja continuar?",
                    "Validade Expirada",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);
                
                if (resposta != JOptionPane.YES_OPTION) {
                    validadeEpiField.requestFocus();
                    return false;
                }
            }
        } catch (ParseException e) {
            mostrarErro("Data inválida. Use o formato dd/MM/aaaa", validadeEpiField);
            return false;
        }

        return true;
    }

    private void mostrarErro(String mensagem, JComponent campo) {
        JOptionPane.showMessageDialog(this,
            mensagem,
            "Erro de Validação",
            JOptionPane.ERROR_MESSAGE);
        campo.requestFocus();
    }

    private void adicionarEpi() {
        epi = criarEpiFromFields();
    }

    private void atualizarEpi() {
        if (epi != null) {
            Epi epiAtualizado = criarEpiFromFields();
            epiAtualizado.setId_epi(epi.getId_epi());
            epi = epiAtualizado;
        }
    }

    private Epi criarEpiFromFields() {
        String nmEpi = nmEpiField.getText().trim();
        int ca = Integer.parseInt(caField.getText().trim());
        int quantidade = Integer.parseInt(quantidadeField.getText().trim());
        Date validadeEpi = null;
        
        String dataStr = validadeEpiField.getText().trim();
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            validadeEpi = sdf.parse(dataStr);
        } catch (ParseException e) {
            validadeEpi = new Date();
        }

        return new Epi(nmEpi, ca, validadeEpi, quantidade);
    }

    public Epi getEpi() {
        return epi;
    }
}