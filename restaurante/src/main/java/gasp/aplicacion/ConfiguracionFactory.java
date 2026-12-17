package gasp.aplicacion;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import gasp.dominio.Configuracion;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ConfiguracionFactory {

    public static Configuracion get() throws IOException {
        String contenido = Files.readString(Path.of("config.json"));
        JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();

        for (JsonElement elemento : datos) {
            if (!elemento.isJsonObject()) {
                continue;
            }
            JsonObject campos = elemento.getAsJsonObject();

            String tipoArchivo = campos.has("tipoArchivo")
                    ? obtenerTexto(campos, "tipoArchivo")
                    : obtenerTexto(campos, "TipoArhivo");

            String nombrePlantilla = campos.has("nombrePlantillaHTML")
                    ? obtenerTexto(campos, "nombrePlantillaHTML")
                    : obtenerTexto(campos, "nombrePantillaHTML");

            return new Configuracion(
                    tipoArchivo,
                    obtenerTexto(campos, "nombreArchivo"),
                    obtenerTexto(campos, "tipoSalida"),
                    obtenerTexto(campos, "nombreArchivoHTML"),
                    nombrePlantilla
            );
        }

        throw new RuntimeException("No se encontró configuración en config.json");
    }

    private static String obtenerTexto(JsonObject obj, String clave) {
        if (obj != null && obj.has(clave) && !obj.get(clave).isJsonNull()) {
            return obj.get(clave).getAsString();
        }
        return "";
    }
}