package gasp.aplicacion;

import gasp.dominio.Configuracion;
import gasp.dominio.SistemaRestaurante;
import gasp.presentacion.RestauranteConsola;
import gasp.presentacion.RestauranteHTML;
import gasp.presentacion.RestauranteVentana;

public class PresentacionFactory {

    public static void mostrar(Configuracion config, SistemaRestaurante sistema) {
        String tipo = (config != null && config.getTipoSalida() != null)
                ? config.getTipoSalida().trim()
                : "Consola";

        switch (tipo) {
            case "Consola" -> new RestauranteConsola().show(sistema);
            case "HTML" -> new RestauranteHTML(
                    config.getNombreArchivoHTML(),
                    config.getNombrePlantillaHTML()
            ).show(sistema);
            case "Ventana" -> new RestauranteVentana("Sistema Restaurante", 950, 620).show(sistema);
            default -> throw new RuntimeException("El tipo de salida no está disponible: " + tipo);
        }
    }
}