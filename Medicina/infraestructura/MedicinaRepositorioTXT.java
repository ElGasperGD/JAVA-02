package infraestructura;

import dominio.Medicina;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class MedicinaRepositorioTXT {
    // ATRIBUTOS
    private String nombreArchivo;

    // CONSTRUCTOR
    public MedicinaRepositorioTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // METODOS
    public List<Medicina> getAll() {
        try {
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            List<Medicina> lista = new ArrayList<>();

            for (String fila : datos) {
	System.out.println("fila " + fila);
                String[] campo = fila.split(";");
                String codigo = campo[0];
                String nombre = campo[1];
                String cantidad = campo[2];
                String precio = campo[3];
                String laboratorio = campo[4];

                Medicina medicina = new Medicina(codigo, nombre, cantidad, precio, laboratorio);
                lista.add(medicina);
            }

            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error lectura archivo TXT: ", e);
        }
    }
}