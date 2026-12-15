package presentacion;

import dominio.Medicina;
import java.awt.Desktop;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class MedicinaHTML {

    // ATRIBUTOS

    // CONSTRUCTOR
    public MedicinaHTML() {
    }

    // METODOS
    public void generar(List<Medicina> lista, String rutaSalida) {
        StringBuilder html = new StringBuilder();

        html.append("<!DOCTYPE html>\n");
        html.append("<html>\n");
        html.append("<head>\n");
        html.append("<meta charset=\"UTF-8\">\n");
        html.append("<title>Medicinas</title>\n");
        html.append("</head>\n");
        html.append("<body>\n");
        html.append("<h2>Listado de Medicinas</h2>\n");
        html.append("<table border=\"1\" cellpadding=\"6\">\n");
        html.append("<tr>");
        html.append("<th>#</th>");
        html.append("<th>Codigo</th>");
        html.append("<th>Nombre</th>");
        html.append("<th>Cantidad</th>");
        html.append("<th>Precio</th>");
        html.append("<th>Laboratorio</th>");
        html.append("</tr>\n");

        int i = 0;
        for (Medicina m : lista) {
            i++;
            html.append("<tr>");
            html.append("<td>").append(i).append("</td>");
            html.append("<td>").append(m.getCodigo()).append("</td>");
            html.append("<td>").append(m.getNombre()).append("</td>");
            html.append("<td>").append(m.getCantidad()).append("</td>");
            html.append("<td>").append(m.getPrecio()).append("</td>");
            html.append("<td>").append(m.getLaboratorio()).append("</td>");
            html.append("</tr>\n");
        }

        html.append("</table>\n");
        html.append("</body>\n");
        html.append("</html>");

        try {
            Path salida = Path.of(rutaSalida);
            if (salida.getParent() != null) {
                Files.createDirectories(salida.getParent());
            }
            Files.writeString(salida, html.toString(), StandardCharsets.UTF_8);
            System.out.println("HTML generado en: " + salida.toAbsolutePath());

            abrirEnNavegador(salida);
        } catch (Exception e) {
            throw new RuntimeException("Error al escribir el HTML", e);
        }
    }

    private void abrirEnNavegador(Path archivo) {
        Path rutaAbsoluta = archivo.toAbsolutePath();
        try {
            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
                Desktop.getDesktop().browse(rutaAbsoluta.toUri());
                return;
            }
        } catch (Exception ignored) {
        }

        try {
            new ProcessBuilder("cmd", "/c", "start", "", rutaAbsoluta.toString()).start();
        } catch (Exception e) {
            System.out.println("No se pudo abrir automáticamente: " + e.getMessage());
        }
    }
}