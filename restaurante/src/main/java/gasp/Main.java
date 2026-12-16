package gasp;

import gasp.aplicacion.ConfiguracionFactory;
import gasp.aplicacion.PresentacionFactory;
import gasp.aplicacion.RestauranteRepositorioFactory;
import gasp.dominio.Configuracion;
import gasp.dominio.SistemaRestaurante;
import gasp.infraestructura.RestauranteRepositorio;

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

            PresentacionFactory.mostrar(config, sistema);
        } catch (Exception e) {
            System.out.println("Error al cargar o ejecutar con la configuración: " + e.getMessage());
            e.printStackTrace();
        }
    }
}