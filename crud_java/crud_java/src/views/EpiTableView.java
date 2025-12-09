package views;

import models.Epi;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.List;

public class EpiTableView extends JFrame {
    private JTable table;
    private DefaultTableModel tableModel;
    
    public EpiTableView() {
        super("Gerenciamento de EPIs");
        initializeComponents();
    }

    private void initializeComponents() {
        String[] columnNames = {"ID", "Nome EPI", "CA", "Validade", "Quantidade"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
            
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 0 || columnIndex == 2 || columnIndex == 4) {
                    return Integer.class;
                }
                return String.class;
            }
        };
        
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getTableHeader().setReorderingAllowed(false);
        
        // Ajustar largura das colunas
        table.getColumnModel().getColumn(0).setPreferredWidth(50);  // ID
        table.getColumnModel().getColumn(1).setPreferredWidth(200); // Nome EPI
        table.getColumnModel().getColumn(2).setPreferredWidth(80);  // CA
        table.getColumnModel().getColumn(3).setPreferredWidth(100); // Validade
        table.getColumnModel().getColumn(4).setPreferredWidth(80);  // Quantidade
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        this.setLayout(new BorderLayout());
        this.add(scrollPane, BorderLayout.CENTER);
        
        // Painel de status
        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel totalLabel = new JLabel("Total de EPIs: 0");
        statusPanel.add(totalLabel);
        this.add(statusPanel, BorderLayout.SOUTH);
        
        this.setSize(700, 450);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
    }

    public void atualizarTabela(List<Epi> epis) {
        tableModel.setRowCount(0);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        
        for (Epi epi : epis) {
            String validadeStr = "";
            if (epi.getValidade_epi() != null) {
                validadeStr = sdf.format(epi.getValidade_epi());
            }
            
            Object[] row = {
                epi.getId_epi(),
                epi.getNm_epi(),
                epi.getCa(),
                validadeStr,
                epi.getQuantidade()
            };
            tableModel.addRow(row);
        }
        
        atualizarStatusBar(epis.size());
    }
    
    private void atualizarStatusBar(int total) {
        Container contentPane = this.getContentPane();
        Component[] components = contentPane.getComponents();
        
        for (Component comp : components) {
            if (comp instanceof JPanel) {
                JPanel panel = (JPanel) comp;
                for (Component subComp : panel.getComponents()) {
                    if (subComp instanceof JLabel) {
                        JLabel label = (JLabel) subComp;
                        if (label.getText().startsWith("Total")) {
                            label.setText("Total de EPIs: " + total);
                            return;
                        }
                    }
                }
            }
        }
    }

    public int getSelectedEpiId() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow != -1) {
            Object value = tableModel.getValueAt(selectedRow, 0);
            if (value instanceof Integer) {
                return (Integer) value;
            } else if (value instanceof String) {
                try {
                    return Integer.parseInt((String) value);
                } catch (NumberFormatException e) {
                    return -1;
                }
            }
        }
        return -1;
    }
}