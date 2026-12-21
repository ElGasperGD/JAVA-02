package gasp.aplicacion;

import gasp.dominio.Configuracion;
import gasp.infraestructura.RestauranteRepositorio;
import gasp.infraestructura.RestauranteRepositorioBD;
import gasp.infraestructura.RestauranteRepositorioJSON;
import gasp.infraestructura.RestauranteRepositorioTXT;

public class RestauranteRepositorioFactory {

    public static RestauranteRepositorio get(String tipoArchivo, String nombreArchivo) {
        if (tipoArchivo == null || tipoArchivo.isBlank()) {
            throw new RuntimeException("Error al crear el repositorio: tipo de entrada vacío");
        }
        return switch (tipoArchivo.trim().toUpperCase()) {
            case "TXT" -> new RestauranteRepositorioTXT(nombreArchivo);
            case "JSON" -> new RestauranteRepositorioJSON(nombreArchivo);
            default -> throw new RuntimeException("Error al crear el repositorio: " + tipoArchivo);
        };
    }

    public static RestauranteRepositorio get(Configuracion config) {
        if (config == null) {
            throw new RuntimeException("Error al crear el repositorio: configuración nula");
        }
        String tipo = config.getTipoEntrada();
        if (tipo == null || tipo.isBlank()) {
            tipo = config.getTipoArchivo();
        }
        if (tipo == null || tipo.isBlank()) {
            throw new RuntimeException("Error al crear el repositorio: tipo de entrada no definido");
        }

        return switch (tipo.trim().toUpperCase()) {
            case "TXT" -> new RestauranteRepositorioTXT(config.getNombreArchivo());
            case "JSON" -> new RestauranteRepositorioJSON(config.getNombreArchivo());
            case "BD", "DB", "MYSQL", "POSTGRES", "POSTGRESQL", "JDBC" -> new RestauranteRepositorioBD(
                    config.getDB_Database(),
                    config.getDB_User(),
                    config.getDB_Password()
            );
            default -> throw new RuntimeException("Error al crear el repositorio: " + tipo);
        };
    }
}