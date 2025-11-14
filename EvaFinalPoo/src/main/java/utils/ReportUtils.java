package utils;

import java.io.File;

public class ReportUtils {

    // Retorna la ruta /reportes y la crea si no existe
    public static File getCarpetaReportes() {
        File carpeta = new File("reportes"); // misma raíz del proyecto

        if (!carpeta.exists()) {
            carpeta.mkdir();
            System.out.println("Carpeta creada: " + carpeta.getAbsolutePath());
        }

        return carpeta;
    }
}
