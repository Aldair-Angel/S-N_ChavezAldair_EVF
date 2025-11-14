package view;

import model.Incidencia;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class FrmIncidencia extends JFrame {

    public JTextField txtId;
    public JTextField txtTipo;
    public JTextField txtAula;
    public JTextField txtFecha; // formato yyyy-MM-dd
    public JTextField txtEstado;
    public JTextArea txtDescripcion;

    public JButton btnReportePendientes;
    public JButton btnReporteAula;
    public JButton btnAgregar;
    public JButton btnActualizar;
    public JButton btnEliminar;
    public JButton btnLimpiar;

    public JTable tabla;
    private DefaultTableModel tableModel;

    public FrmIncidencia() {
        setTitle("Gestión de Incidencias");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);

        JPanel content = new JPanel(new BorderLayout(10,10));
        content.setBorder(new EmptyBorder(10,10,10,10));
        setContentPane(content);

        // Panel formulario
        JPanel form = new JPanel();
        form.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6,6,6,6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int row = 0;

        // ID (oculto/solo lectura)
        gbc.gridx = 0; gbc.gridy = row;
        form.add(new JLabel("ID:"), gbc);
        txtId = new JTextField();
        txtId.setEditable(false);
        gbc.gridx = 1; gbc.gridy = row++; gbc.gridwidth = 2;
        form.add(txtId, gbc);
        gbc.gridwidth = 1;

        // Tipo
        gbc.gridx = 0; gbc.gridy = row;
        form.add(new JLabel("Tipo*:"), gbc);
        txtTipo = new JTextField();
        gbc.gridx = 1; gbc.gridy = row++; gbc.gridwidth = 2;
        form.add(txtTipo, gbc);
        gbc.gridwidth = 1;

        // Aula
        gbc.gridx = 0; gbc.gridy = row;
        form.add(new JLabel("Aula*:"), gbc);
        txtAula = new JTextField();
        gbc.gridx = 1; gbc.gridy = row++; gbc.gridwidth = 2;
        form.add(txtAula, gbc);
        gbc.gridwidth = 1;

        // Fecha
        gbc.gridx = 0; gbc.gridy = row;
        form.add(new JLabel("Fecha (yyyy-MM-dd)*:"), gbc);
        txtFecha = new JTextField();
        gbc.gridx = 1; gbc.gridy = row++; gbc.gridwidth = 2;
        form.add(txtFecha, gbc);
        gbc.gridwidth = 1;

        // Estado
        gbc.gridx = 0; gbc.gridy = row;
        form.add(new JLabel("Estado*:"), gbc);
        txtEstado = new JTextField();
        gbc.gridx = 1; gbc.gridy = row++; gbc.gridwidth = 2;
        form.add(txtEstado, gbc);
        gbc.gridwidth = 1;

        // Descripción
        gbc.gridx = 0; gbc.gridy = row;
        form.add(new JLabel("Descripción:"), gbc);
        txtDescripcion = new JTextArea(4, 20);
        JScrollPane scrollDesc = new JScrollPane(txtDescripcion);
        gbc.gridx = 1; gbc.gridy = row++; gbc.gridwidth = 2;
        form.add(scrollDesc, gbc);
        gbc.gridwidth = 1;

        // Botones
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        btnAgregar = new JButton("Agregar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar");
        btnReportePendientes = new JButton("Incidencias Pendientes");
        btnReporteAula = new JButton("Incidencias por Aula");

        botones.add(btnReportePendientes);
        botones.add(btnReporteAula);
        botones.add(btnAgregar);
        botones.add(btnActualizar);
        botones.add(btnEliminar);
        botones.add(btnLimpiar);

        gbc.gridx = 0; gbc.gridy = row++; gbc.gridwidth = 3;
        form.add(botones, gbc);
        gbc.gridwidth = 1;

        content.add(form, BorderLayout.WEST);

        // Tabla
        String[] cols = {"ID", "Tipo", "Aula", "Fecha", "Estado", "Descripción"};
        tableModel = new DefaultTableModel(cols, 0) {
            // tipos para cada columna; esto ayuda al casting al obtener valores
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 0) return Integer.class;
                return String.class;
            }
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
        };
        tabla = new JTable(tableModel);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scroll = new JScrollPane(tabla);
        content.add(scroll, BorderLayout.CENTER);
    }

    // Método que el controller invoca para mostrar la lista
    public void mostrarIncidencias(List<Incidencia> lista) {
        // limpiar tabla
        tableModel.setRowCount(0);
        if (lista == null) return;
        for (Incidencia i : lista) {
            Object[] row = new Object[]{
                    i.getId(),
                    i.getTipo(),
                    i.getAula(),
                    i.getFecha(),
                    i.getEstado(),
                    i.getDescripcion()
            };
            tableModel.addRow(row);
        }
    }
}
