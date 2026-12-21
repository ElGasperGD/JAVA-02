package gasp.aplicacion;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import gasp.dominio.Configuracion;
import java.nio.file.Files;
import java.nio.file.Path;

public class ConfiguracionFactory {

    private static final String ARCHIVO_CONFIG = "config.json";

    public static Configuracion get() {
        return get(ARCHIVO_CONFIG);
    }

    public static Configuracion get(String rutaArchivo) {
        try {
            String contenido = Files.readString(Path.of(rutaArchivo));
            JsonElement elemento = JsonParser.parseString(contenido);

            JsonObject fila;
            if (elemento.isJsonArray()) {
                JsonArray arreglo = elemento.getAsJsonArray();
                if (arreglo.isEmpty()) {
                    throw new RuntimeException("El archivo de configuración está vacío: " + rutaArchivo);
                }
                fila = arreglo.get(0).getAsJsonObject();
            } else if (elemento.isJsonObject()) {
                fila = elemento.getAsJsonObject();
            } else {
                throw new RuntimeException("Formato JSON no válido en: " + rutaArchivo);
            }

            String tipoEntrada = leerTexto(fila, "TipoEntrada", "tipoEntrada", "tipoArchivo");
            String nombreArchivo = leerTexto(fila, "nombreArchivo", "NombreArchivo");
            String tipoSalida = leerTexto(fila, "tipoSalida", "TipoSalida");
            String nombreArchivoHTML = leerTexto(fila, "nombreArchivoHTML", "resultados/lista.html");
            String plantillaHTML = leerTexto(fila, "nombrePlantillaHTML", "nombrePantillaHTML", "plantillaHTML");
            String dbDatabase = leerTexto(fila, "DB_Database", "dbDatabase");
            String dbUser = leerTexto(fila, "DB_User", "dbUser");
            String dbPassword = leerTexto(fila, "DB_Password", "dbPassword");

            return new Configuracion(
                    tipoEntrada,
                    nombreArchivo,
                    tipoSalida,
                    nombreArchivoHTML,
                    plantillaHTML,
                    dbDatabase,
                    dbUser,
                    dbPassword
            );
        } catch (Exception e) {
            throw new RuntimeException("Error al crear Configuracion desde " + rutaArchivo, e);
        }
    }

    private static String leerTexto(JsonObject obj, String... claves) {
        if (obj == null) {
            return "";
        }
        for (String clave : claves) {
            if (obj.has(clave) && !obj.get(clave).isJsonNull()) {
                String valor = obj.get(clave).getAsString();
                if (valor != null && !valor.isBlank()) {
                    return valor;
                }
            }
        }
        return "";
    }
}