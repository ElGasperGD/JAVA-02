package infraestructura;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
// Si Medicina está en otro paquete, agrégale su import, ej.:
import dominio.Medicina;

public class MedicinaRepositorioJSON implements MedicinaRepositorio {
    private String nombreArchivo;

    public MedicinaRepositorioJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<Medicina> getAll() {
        try {
            String contenido = Files.readString(Path.of(nombreArchivo));
            JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();
            List<Medicina> lista = new ArrayList<>();

            for (JsonElement fila : datos) {
                JsonObject campos = fila.getAsJsonObject();
                String codigo = campos.get("codigo").getAsString();
                String nombre = campos.get("nombre").getAsString();
                String cantidad = campos.get("cantidad").getAsString();
                String precio = campos.get("precio").getAsString();
                String laboratorio = campos.get("laboratorio").getAsString();

                Medicina medicina = new Medicina(codigo, nombre, cantidad, precio, laboratorio);
                lista.add(medicina);
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error lectura archivo JSON: " + nombreArchivo, e);
        }
    }
}