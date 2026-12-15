package Med;

import Med.dominio.Medicina;
import Med.infraestructura.MedicinaRepositorioJSON;
import Med.infraestructura.MedicinaRepositorioTXT;
import Med.presentacion.MedicinaConsola;
import Med.presentacion.MedicinaHTML;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Error: Se requiere el nombre del archivo y su tipo (JSON o TXT)");
            return;
        }

        String nombreArchivo = args[0];
        String tipoArchivo = args[1];
        List<Medicina> lista = new ArrayList<>();

        // Caso 1: Archivo TXT
        if (tipoArchivo.equalsIgnoreCase("TXT")) {
            MedicinaRepositorioTXT repo = new MedicinaRepositorioTXT(nombreArchivo);
            lista = repo.getAll();
        } else if (tipoArchivo.equalsIgnoreCase("JSON")) {
            // Caso 2: Archivo JSON
            MedicinaRepositorioJSON repo = new MedicinaRepositorioJSON(nombreArchivo);
            lista = repo.getAll();
        } else {
            System.out.println("Tipo de archivo no soportado: " + tipoArchivo);
            return;
        }
	MedicinaConsola consola = new MedicinaConsola();
	consola.show(lista);
	MedicinaHTML paginaHtml = new MedicinaHTML();
        paginaHtml.generar(lista, "..\\Med\\medicinas.html");
       }
}
