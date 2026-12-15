package infraestructura;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
// Si Medicina está en otro paquete, agrégale su import, ej.:
import dominio.Medicina;

public class MedicinaRepositorioTXT implements MedicinaRepositorio {
    private String nombreArchivo;

    public MedicinaRepositorioTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<Medicina> getAll() {
        try {
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            List<Medicina> lista = new ArrayList<>();

            for (String fila : datos) {
                if (fila.isBlank()) {
                    continue;
                }
                System.out.println("fila " + fila);
                String[] campo = fila.split(";");
                String codigo = campo[0].trim();
                String nombre = campo[1].trim();
                String cantidad = campo[2].trim();
                String precio = campo[3].trim();
                String laboratorio = campo[4].trim();

                Medicina medicina = new Medicina(codigo, nombre, cantidad, precio, laboratorio);
                lista.add(medicina);
            }

            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error lectura archivo TXT: " + nombreArchivo, e);
        }
    }
}