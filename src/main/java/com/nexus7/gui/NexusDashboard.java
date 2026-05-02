package com.nexus7.gui;

import com.formdev.flatlaf.FlatDarkLaf;
import com.nexus7.db.DatabaseManager;
import com.nexus7.model.AstroComponent;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * [AI GENERATED]
 * Repositorio: Nexus-7 Galactic Arsenal
 * Propósito: Interfaz gráfica principal (Dashboard) para la gestión del inventario.
 */
public class NexusDashboard extends JFrame {
    private final DatabaseManager dbManager;
    private JTable table;
    private DefaultTableModel tableModel;

    // Form fields
    private JTextField txtId, txtName, txtManufacturer, txtPower, txtSearch;
    private JComboBox<String> cbCategory, cbStatus;
    private JTextArea txtDescription;

    public NexusDashboard() {
        this.dbManager = new DatabaseManager();
        initUI();
        refreshTable();
    }

    private void initUI() {
        setTitle("CYBER-TECH | TIENDA DE PERIFÉRICOS");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);

        // Main Layout
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // --- TOP PANEL: Search & Title ---
        JPanel topPanel = new JPanel(new BorderLayout());
        JLabel lblTitle = new JLabel("SISTEMA DE INVENTARIO CYBER-TECH");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitle.setForeground(new Color(0, 255, 150));
        
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        txtSearch = new JTextField(20);
        JButton btnSearch = new JButton("Buscar");
        btnSearch.addActionListener(e -> performSearch());
        searchPanel.add(new JLabel("Filtrar:"));
        searchPanel.add(txtSearch);
        searchPanel.add(btnSearch);

        topPanel.add(lblTitle, BorderLayout.WEST);
        topPanel.add(searchPanel, BorderLayout.EAST);
        mainPanel.add(topPanel, BorderLayout.NORTH);

        // --- CENTER: Table ---
        String[] columns = {"ID", "Producto", "Categoría", "Marca", "Stock", "Estado"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getSelectionModel().addListSelectionListener(e -> fillFormFromSelectedRow());
        
        JScrollPane scrollPane = new JScrollPane(table);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // --- RIGHT: CRUD Panel ---
        JPanel crudPanel = new JPanel(new GridBagLayout());
        crudPanel.setPreferredSize(new Dimension(350, 0));
        crudPanel.setBorder(BorderFactory.createTitledBorder("Gestión de Producto"));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new java.awt.Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        // ID
        gbc.gridx = 0; gbc.gridy = 0; crudPanel.add(new JLabel("ID:"), gbc);
        txtId = new JTextField();
        gbc.gridx = 1; crudPanel.add(txtId, gbc);

        // Name
        gbc.gridx = 0; gbc.gridy = 1; crudPanel.add(new JLabel("Nombre:"), gbc);
        txtName = new JTextField();
        gbc.gridx = 1; crudPanel.add(txtName, gbc);

        // Category
        gbc.gridx = 0; gbc.gridy = 2; crudPanel.add(new JLabel("Categoría:"), gbc);
        cbCategory = new JComboBox<>(new String[]{"Ratones", "Teclados", "Auriculares", "Monitores", "Alfombrillas", "Otros"});
        gbc.gridx = 1; crudPanel.add(cbCategory, gbc);

        // Manufacturer
        gbc.gridx = 0; gbc.gridy = 3; crudPanel.add(new JLabel("Marca:"), gbc);
        txtManufacturer = new JTextField();
        gbc.gridx = 1; crudPanel.add(txtManufacturer, gbc);

        // Power Level (Stock)
        gbc.gridx = 0; gbc.gridy = 4; crudPanel.add(new JLabel("Stock:"), gbc);
        txtPower = new JTextField();
        gbc.gridx = 1; crudPanel.add(txtPower, gbc);

        // Status
        gbc.gridx = 0; gbc.gridy = 5; crudPanel.add(new JLabel("Estado:"), gbc);
        cbStatus = new JComboBox<>(new String[]{"Activo", "Mantenimiento", "Fuera de Servicio", "Experimental"});
        gbc.gridx = 1; crudPanel.add(cbStatus, gbc);

        // Description
        gbc.gridx = 0; gbc.gridy = 6; crudPanel.add(new JLabel("Descripción:"), gbc);
        txtDescription = new JTextArea(4, 20);
        txtDescription.setLineWrap(true);
        gbc.gridx = 0; gbc.gridy = 7; gbc.gridwidth = 2;
        crudPanel.add(new JScrollPane(txtDescription), gbc);

        // Buttons
        JPanel btnPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        gbc.gridy = 8; gbc.gridwidth = 2; gbc.insets = new java.awt.Insets(15, 5, 5, 5);
        
        JButton btnAdd = new JButton("Añadir");
        JButton btnModify = new JButton("Modificar");
        JButton btnDelete = new JButton("Eliminar");
        JButton btnClear = new JButton("Limpiar");
        JButton btnReload = new JButton("Recargar");
        JButton btnImport = new JButton("Importar JSON");

        btnAdd.addActionListener(e -> addComponent());
        btnModify.addActionListener(e -> modifyComponent());
        btnDelete.addActionListener(e -> deleteComponent());
        btnClear.addActionListener(e -> clearFields());
        btnReload.addActionListener(e -> refreshTable());
        btnImport.addActionListener(e -> importJson());

        btnPanel.add(btnAdd);
        btnPanel.add(btnModify);
        btnPanel.add(btnDelete);
        btnPanel.add(btnClear);
        btnPanel.add(btnReload);
        btnPanel.add(btnImport);

        crudPanel.add(btnPanel, gbc);
        mainPanel.add(crudPanel, BorderLayout.EAST);

        add(mainPanel);
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        List<AstroComponent> list = dbManager.getAll();
        for (AstroComponent c : list) {
            tableModel.addRow(new Object[]{c.getId(), c.getName(), c.getCategory(), c.getManufacturer(), c.getPowerLevel(), c.getStatus()});
        }
    }

    private void performSearch() {
        String query = txtSearch.getText();
        tableModel.setRowCount(0);
        List<AstroComponent> list = dbManager.search(query);
        for (AstroComponent c : list) {
            tableModel.addRow(new Object[]{c.getId(), c.getName(), c.getCategory(), c.getManufacturer(), c.getPowerLevel(), c.getStatus()});
        }
    }

    private void fillFormFromSelectedRow() {
        int row = table.getSelectedRow();
        if (row != -1) {
            String id = (String) table.getValueAt(row, 0);
            AstroComponent c = dbManager.getAll().stream().filter(comp -> comp.getId().equals(id)).findFirst().orElse(null);
            if (c != null) {
                txtId.setText(c.getId());
                txtId.setEditable(false); // ID should not be changed when modifying
                txtName.setText(c.getName());
                cbCategory.setSelectedItem(c.getCategory());
                txtManufacturer.setText(c.getManufacturer());
                txtPower.setText(String.valueOf(c.getPowerLevel()));
                cbStatus.setSelectedItem(c.getStatus());
                txtDescription.setText(c.getDescription());
            }
        }
    }

    private void clearFields() {
        txtId.setText("");
        txtId.setEditable(true);
        txtName.setText("");
        cbCategory.setSelectedIndex(0);
        txtManufacturer.setText("");
        txtPower.setText("");
        cbStatus.setSelectedIndex(0);
        txtDescription.setText("");
        table.clearSelection();
    }

    private boolean validateInputs() {
        if (txtId.getText().isBlank() || txtName.getText().isBlank()) {
            showError("ID y Nombre son obligatorios.");
            return false;
        }
        try {
            Integer.parseInt(txtPower.getText());
        } catch (NumberFormatException e) {
            showError("El nivel de potencia debe ser un número entero.");
            return false;
        }
        return true;
    }

    private void addComponent() {
        if (!validateInputs()) return;
        
        // Check if ID already exists
        if (dbManager.getAll().stream().anyMatch(c -> c.getId().equals(txtId.getText()))) {
            showError("El ID ya existe en la base de datos.");
            return;
        }

        AstroComponent c = new AstroComponent(
                txtId.getText(),
                txtName.getText(),
                cbCategory.getSelectedItem().toString(),
                txtManufacturer.getText(),
                Integer.parseInt(txtPower.getText()),
                cbStatus.getSelectedItem().toString(),
                txtDescription.getText()
        );
        dbManager.add(c);
        refreshTable();
        clearFields();
        showInfo("Producto añadido con éxito.");
    }

    private void modifyComponent() {
        if (!validateInputs()) return;
        
        AstroComponent c = new AstroComponent(
                txtId.getText(),
                txtName.getText(),
                cbCategory.getSelectedItem().toString(),
                txtManufacturer.getText(),
                Integer.parseInt(txtPower.getText()),
                cbStatus.getSelectedItem().toString(),
                txtDescription.getText()
        );
        
        if (dbManager.update(c)) {
            refreshTable();
            showInfo("Producto actualizado.");
        } else {
            showError("No se pudo encontrar el producto para actualizar.");
        }
    }

    private void deleteComponent() {
        String id = txtId.getText();
        if (id.isBlank()) {
            showError("Seleccione un producto para eliminar.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "¿Seguro que desea eliminar el producto " + id + "?", "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (dbManager.delete(id)) {
                refreshTable();
                clearFields();
                showInfo("Producto eliminado.");
            } else {
                showError("No se pudo eliminar el producto.");
            }
        }
    }

    private void importJson() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Seleccionar Base de Datos JSON");
        int userSelection = fileChooser.showOpenDialog(this);
        
        if (userSelection == JFileChooser.APPROVE_OPTION) {
            java.io.File fileToImport = fileChooser.getSelectedFile();
            if (dbManager.importFromFile(fileToImport)) {
                refreshTable();
                showInfo("Datos importados y guardados en la base de datos principal.");
            } else {
                showError("No se pudo importar el archivo. Verifique el formato JSON.");
            }
        }
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error de Sistema", JOptionPane.ERROR_MESSAGE);
    }

    private void showInfo(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Notificación Nexus", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        FlatDarkLaf.setup();
        SwingUtilities.invokeLater(() -> new NexusDashboard().setVisible(true));
    }
}
