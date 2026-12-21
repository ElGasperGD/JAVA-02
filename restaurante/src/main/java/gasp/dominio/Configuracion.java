package gasp.dominio;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.nio.file.Path;

public class Configuracion {
    private static final String ARCHIVOCONFIG = "config.json";

    private final String tipoArchivo;
    private final String nombreArchivo;
    private final String tipoSalida;
    private final String nombreArchivoHTML;
    private final String nombrePlantillaHTML;
    private final String dbDatabase;
    private final String dbUser;
    private final String dbPassword;

    public Configuracion(
            String tipoArchivo,
            String nombreArchivo,
            String tipoSalida,
            String nombreArchivoHTML,
            String nombrePlantillaHTML) {
        this(tipoArchivo, nombreArchivo, tipoSalida, nombreArchivoHTML, nombrePlantillaHTML, "", "", "");
    }

    public Configuracion(
            String tipoArchivo,
            String nombreArchivo,
            String tipoSalida,
            String nombreArchivoHTML,
            String nombrePlantillaHTML,
            String dbDatabase,
            String dbUser,
            String dbPassword) {
        this.tipoArchivo = tipoArchivo == null ? "" : tipoArchivo;
        this.nombreArchivo = nombreArchivo == null ? "" : nombreArchivo;
        this.tipoSalida = tipoSalida == null ? "" : tipoSalida;
        this.nombreArchivoHTML = nombreArchivoHTML == null ? "" : nombreArchivoHTML;
        this.nombrePlantillaHTML = nombrePlantillaHTML == null ? "" : nombrePlantillaHTML;
        this.dbDatabase = dbDatabase == null ? "" : dbDatabase;
        this.dbUser = dbUser == null ? "" : dbUser;
        this.dbPassword = dbPassword == null ? "" : dbPassword;
    }

    public Configuracion() {
        try {
            String contenido = Files.readString(Path.of(ARCHIVOCONFIG));
            JsonElement elemento = JsonParser.parseString(contenido);

            JsonObject fila;
            if (elemento.isJsonArray()) {
                JsonArray arreglo = elemento.getAsJsonArray();
                if (arreglo.isEmpty()) {
                    throw new RuntimeException("config.json está vacío");
                }
                fila = arreglo.get(0).getAsJsonObject();
            } else {
                fila = elemento.getAsJsonObject();
            }

            this.tipoArchivo = obtenerTexto(fila, "TipoEntrada", "tipoEntrada", "tipoArchivo");
            this.nombreArchivo = obtenerTexto(fila, "nombreArchivo", "NombreArchivo");
            this.tipoSalida = obtenerTexto(fila, "tipoSalida", "TipoSalida");
            this.nombreArchivoHTML = obtenerTexto(fila, "nombreArchivoHTML", "resultados/lista.html");
            this.nombrePlantillaHTML = obtenerTexto(fila, "nombrePlantillaHTML", "nombrePantillaHTML", "plantillaHTML");
            this.dbDatabase = obtenerTexto(fila, "DB_Database", "dbDatabase");
            this.dbUser = obtenerTexto(fila, "DB_User", "dbUser");
            this.dbPassword = obtenerTexto(fila, "DB_Password", "dbPassword");
        } catch (Exception e) {
            throw new RuntimeException("Error al leer el archivo de configuracion", e);
        }
    }

    private static String obtenerTexto(JsonObject obj, String... claves) {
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

    public String getTipoArchivo() { return tipoArchivo; }
    public String getTipoEntrada() { return tipoArchivo; }
    public String getNombreArchivo() { return nombreArchivo; }
    public String getTipoSalida() { return tipoSalida; }
    public String getNombreArchivoHTML() { return nombreArchivoHTML; }
    public String getNombrePlantillaHTML() { return nombrePlantillaHTML; }
    public String getPlantillaHTML() { return nombrePlantillaHTML; }
    public String getDB_Database() { return dbDatabase; }
    public String getDB_User() { return dbUser; }
    public String getDB_Password() { return dbPassword; }
}