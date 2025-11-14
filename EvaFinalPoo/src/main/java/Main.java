import controller.IncidenciaController;
import view.FrmIncidencia;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // UI en EDT
        SwingUtilities.invokeLater(() -> {
            FrmIncidencia frm = new FrmIncidencia();
            new IncidenciaController(frm);
            frm.setVisible(true);
        });
    }
}
