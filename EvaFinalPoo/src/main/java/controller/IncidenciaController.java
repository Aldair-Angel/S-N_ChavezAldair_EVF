package controller;

import model.Incidencia;
import service.IncidenciaService;
import view.FrmIncidencia;
import utils.ReportUtils;

import javax.swing.*;
import java.io.File;
import java.io.PrintWriter;
import java.util.List;

public class IncidenciaController {

    private final FrmIncidencia vista;
    private final IncidenciaService service;

    public IncidenciaController(FrmIncidencia vista) {
        this.vista = vista;
        this.service = new IncidenciaService();

        // Cargar lista inicial
        cargarIncidencias();

        // Registrar eventos
        this.vista.btnAgregar.addActionListener(e -> agregarIncidencia());
        this.vista.btnActualizar.addActionListener(e -> actualizarIncidencia());
        this.vista.btnEliminar.addActionListener(e -> eliminarIncidencia());
        this.vista.btnLimpiar.addActionListener(e -> limpiarFormulario());
        this.vista.btnReportePendientes.addActionListener(e -> exportarPendientesTXT());
        this.vista.btnReporteAula.addActionListener(e -> filtrarPorAula());


        // Cuando seleccionan fila, llenar el formulario
        this.vista.tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int fila = vista.tabla.getSelectedRow();
                if (fila != -1) {
                    vista.txtId.setText(String.valueOf(vista.tabla.getValueAt(fila, 0)));
                    vista.txtTipo.setText(String.valueOf(vista.tabla.getValueAt(fila, 1)));
                    vista.txtAula.setText(String.valueOf(vista.tabla.getValueAt(fila, 2)));
                    vista.txtFecha.setText(String.valueOf(vista.tabla.getValueAt(fila, 3)));
                    vista.txtEstado.setText(String.valueOf(vista.tabla.getValueAt(fila, 4)));
                    vista.txtDescripcion.setText(String.valueOf(vista.tabla.getValueAt(fila, 5)));
                }
            }
        });
    }

    // === Cargar todas las incidencias ===
    private void cargarIncidencias() {
        List<Incidencia> lista = service.listar();
        vista.mostrarIncidencias(lista);
    }

    // === Agregar una incidencia ===
    private void agregarIncidencia() {
        try {
            String tipo = vista.txtTipo.getText().trim();
            String aula = vista.txtAula.getText().trim();
            String fecha = vista.txtFecha.getText().trim(); // "yyyy-MM-dd"
            String estado = vista.txtEstado.getText().trim();
            String descripcion = vista.txtDescripcion.getText().trim();

            if (tipo.isEmpty() || aula.isEmpty() || fecha.isEmpty() || estado.isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Complete todos los campos obligatorios.");
                return;
            }

            Incidencia nueva = new Incidencia(0, tipo, aula, fecha, estado, descripcion);

            if (service.agregar(nueva)) {
                JOptionPane.showMessageDialog(vista, "Incidencia agregada exitosamente.");
                limpiarFormulario();
                cargarIncidencias();
            } else {
                JOptionPane.showMessageDialog(vista, "Error al agregar incidencia.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Error: " + e.getMessage());
        }
    }

    // === Actualizar incidencia seleccionada ===
    private void actualizarIncidencia() {
        int fila = vista.tabla.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(vista, "Seleccione una incidencia de la tabla.");
            return;
        }

        try {
            int id = Integer.parseInt(vista.txtId.getText());
            String tipo = vista.txtTipo.getText().trim();
            String aula = vista.txtAula.getText().trim();
            String fecha = vista.txtFecha.getText().trim();
            String estado = vista.txtEstado.getText().trim();
            String descripcion = vista.txtDescripcion.getText().trim();

            Incidencia mod = new Incidencia(id, tipo, aula, fecha, estado, descripcion);

            if (service.actualizar(mod)) {
                JOptionPane.showMessageDialog(vista, "Incidencia actualizada correctamente.");
                limpiarFormulario();
                cargarIncidencias();
            } else {
                JOptionPane.showMessageDialog(vista, "Error al actualizar incidencia.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Error: " + e.getMessage());
        }
    }

    // === Eliminar incidencia ===
    private void eliminarIncidencia() {
        int fila = vista.tabla.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(vista, "Seleccione una incidencia para eliminar.");
            return;
        }

        int id = (int) vista.tabla.getValueAt(fila, 0);

        int confirm = JOptionPane.showConfirmDialog(vista, "¿Desea eliminar esta incidencia?",
                "Confirmación", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            if (service.eliminar(id)) {
                JOptionPane.showMessageDialog(vista, "Incidencia eliminada exitosamente.");
                limpiarFormulario();
                cargarIncidencias();
            } else {
                JOptionPane.showMessageDialog(vista, "Error al eliminar incidencia.");
            }
        }
    }

    private void filtrarPendientes() {
        List<Incidencia> lista = service.listarPendientes();
        vista.mostrarIncidencias(lista);
    }

    private void filtrarPorAula() {
        String aula = JOptionPane.showInputDialog(vista, "Ingrese el aula:");
        if (aula == null || aula.trim().isEmpty()) return;

        List<Incidencia> lista = service.listarPorAula(aula.trim());
        vista.mostrarIncidencias(lista);
    }

    // === Exportar reporte de incidencias pendientes a TXT ===
    private void exportarPendientesTXT() {
        try {
            List<Incidencia> lista = service.listarPendientes();

            File carpeta = ReportUtils.getCarpetaReportes();
            File archivo = new File(carpeta, "incidencias_pendientes.txt");

            try (PrintWriter pw = new PrintWriter(archivo)) {
                pw.println("REPORTE DE INCIDENCIAS PENDIENTES");
                pw.println("==================================");
                pw.println();

                for (Incidencia i : lista) {
                    pw.println("ID: " + i.getId());
                    pw.println("Tipo: " + i.getTipo());
                    pw.println("Aula: " + i.getAula());
                    pw.println("Fecha: " + i.getFecha());
                    pw.println("Estado: " + i.getEstado());
                    pw.println("Descripción: " + i.getDescripcion());
                    pw.println("--------------------------------------------");
                }
            }

            JOptionPane.showMessageDialog(vista,
                    "Reporte generado en:\n" + archivo.getAbsolutePath());

        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista,
                    "Error al generar reporte: " + e.getMessage());
        }
    }


    // === Limpiar campos ===
    private void limpiarFormulario() {
        vista.txtId.setText("");
        vista.txtTipo.setText("");
        vista.txtAula.setText("");
        vista.txtFecha.setText("");
        vista.txtEstado.setText("");
        vista.txtDescripcion.setText("");
        vista.tabla.clearSelection();
    }
}
