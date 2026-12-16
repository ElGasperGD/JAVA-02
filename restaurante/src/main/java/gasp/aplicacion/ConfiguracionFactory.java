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
            JsonObject campos = elemento.getAsJsonObject();
            String tipoArchivo = campos.has("tipoArchivo")
                    ? campos.get("tipoArchivo").getAsString()
                    : campos.get("TipoArhivo").getAsString();
            String nombrePlantilla = campos.has("nombrePlantillaHTML")
                    ? campos.get("nombrePlantillaHTML").getAsString()
                    : campos.get("nombrePantillaHTML").getAsString();

            return new Configuracion(
                    tipoArchivo,
                    campos.get("nombreArchivo").getAsString(),
                    campos.get("tipoSalida").getAsString(),
                    campos.get("nombreArchivoHTML").getAsString(),
                    nombrePlantilla
            );
        }

        throw new RuntimeException("No se encontró configuración en config.json");
    }
}