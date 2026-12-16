package gasp.aplicacion;

import gasp.dominio.Configuracion;
import gasp.dominio.SistemaRestaurante;
import gasp.presentacion.RestauranteConsola;
import gasp.presentacion.RestauranteHTML;

public class PresentacionFactory {

    public static void mostrar(Configuracion config, SistemaRestaurante sistema) {
        String tipoSalida = config.getTipoSalida();

        if ("CONSOLA".equalsIgnoreCase(tipoSalida)) {
            new RestauranteConsola().show(sistema);
        } else if ("HTML".equalsIgnoreCase(tipoSalida)) {
            new RestauranteConsola().show(sistema);
            new RestauranteHTML(
                    config.getNombreArchivoHTML(),
                    config.getNombrePlantillaHTML()
            ).show(sistema);
        } else {
            System.out.println("Tipo de salida no soportado: " + tipoSalida);
        }
    }
}