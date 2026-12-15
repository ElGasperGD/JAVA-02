package gasp.aplicacion;

import gasp.infraestructura.RestauranteRepositorio;
import gasp.infraestructura.RestauranteRepositorioJSON;
import gasp.infraestructura.RestauranteRepositorioTXT;

public class RestauranteRepositorioFactory {

    public static RestauranteRepositorio get(String tipoArchivo, String nombreArchivo) {
        if (tipoArchivo == null) {
            throw new RuntimeException("Error al crear el repositorio");
        }
        return switch (tipoArchivo.trim().toUpperCase()) {
            case "TXT" -> new RestauranteRepositorioTXT(nombreArchivo);
            case "JSON" -> new RestauranteRepositorioJSON(nombreArchivo);
            default -> throw new RuntimeException("Error al crear el repositorio");
        };
    }
}