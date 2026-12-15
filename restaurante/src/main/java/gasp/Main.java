package gasp;

import gasp.aplicacion.ConfiguracionFactory;
import gasp.aplicacion.RestauranteRepositorioFactory;
import gasp.dominio.Configuracion;
import gasp.dominio.SistemaRestaurante;
import gasp.infraestructura.RestauranteRepositorio;
import gasp.presentacion.RestauranteConsola;
import gasp.presentacion.RestauranteHTML;

public class Main {
    public static void main(String[] args) {
        try {
            Configuracion config = ConfiguracionFactory.get();

            RestauranteRepositorio repo = RestauranteRepositorioFactory.get(
                    config.getTipoArchivo(),
                    config.getNombreArchivo()
            );

            SistemaRestaurante sistema = repo.getSistema();
            if (sistema == null) {
                sistema = new SistemaRestaurante();
            }

            if ("CONSOLA".equalsIgnoreCase(config.getTipoSalida())) {
                new RestauranteConsola().show(sistema);
            } else if ("HTML".equalsIgnoreCase(config.getTipoSalida())) {
                new RestauranteConsola().show(sistema);
                new RestauranteHTML(
                        config.getNombreArchivoHTML(),
                        config.getNombrePlantillaHTML()
                ).show(sistema);
            } else {
                System.out.println("Tipo de salida no soportado: " + config.getTipoSalida());
            }
        } catch (Exception e) {
            System.out.println("Error al cargar o ejecutar con la configuración: " + e.getMessage());
            e.printStackTrace();
        }
    }
}