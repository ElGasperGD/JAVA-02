import java.util.ArrayList;
import java.util.List;

import dominio.Medicina;
import infraestructura.MedicinaRepositorio;
import infraestructura.MedicinaRepositorioJSON;
import infraestructura.MedicinaRepositorioTXT;
import presentacion.MedicinaConsola;
import presentacion.MedicinaHTML;

public class Main {
    public static void main(String[] args) {
        String nombreArchivo = (args.length >= 1) ? args[0] : "datos.json";
        String tipoArchivo = (args.length >= 2) ? args[1] : "JSON";

        MedicinaRepositorio repo;
        if (tipoArchivo.equalsIgnoreCase("TXT")) {
            repo = new MedicinaRepositorioTXT(nombreArchivo);
        } else if (tipoArchivo.equalsIgnoreCase("JSON")) {
            repo = new MedicinaRepositorioJSON(nombreArchivo);
        } else {
            System.out.println("Tipo de archivo no soportado: " + tipoArchivo);
            return;
        }

        List<Medicina> lista = repo.getAll();
        if (lista == null) {
            lista = new ArrayList<>();
        }

        MedicinaConsola consola = new MedicinaConsola();
        consola.show(lista);

        MedicinaHTML html = new MedicinaHTML();
        html.show(lista);
    }
}