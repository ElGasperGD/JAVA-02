package gasp.presentacion;

import gasp.dominio.Cliente;
import gasp.dominio.Cocina;
import gasp.dominio.Comanda;
import gasp.dominio.DetalleComanda;
import gasp.dominio.Empleado;
import gasp.dominio.Mesa;
import gasp.dominio.Pedido;
import gasp.dominio.Producto;
import gasp.dominio.Reserva;
import gasp.dominio.SistemaRestaurante;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class RestauranteHTML {
    private final String archivoSalida;
    private final String archivoPlantilla;

    public RestauranteHTML(String archivoSalida) {
        this(archivoSalida, "plantillaHTML.txt");
    }

    public RestauranteHTML(String archivoSalida, String archivoPlantilla) {
        this.archivoSalida = (archivoSalida != null && !archivoSalida.isBlank())
                ? archivoSalida.trim()
                : "lista.html";
        this.archivoPlantilla = (archivoPlantilla != null && !archivoPlantilla.isBlank())
                ? archivoPlantilla.trim()
                : "plantillaHTML.txt";
    }

    public void show(SistemaRestaurante sistema) {
        if (sistema == null) {
            sistema = new SistemaRestaurante();
        }

        String plantilla = cargarPlantilla();
        String contenidoHtml = construirTablas(sistema);
        String resumen = "Empleados: " + sistema.getEmpleados().size()
                + " | Mesas: " + sistema.getMesas().size()
                + " | Clientes: " + sistema.getClientes().size()
                + " | Productos: " + sistema.getProductos().size()
                + " | Pedidos: " + sistema.getPedidos().size()
                + " | Cocinas: " + sistema.getCocinas().size()
                + " | Comandas: " + sistema.getComandas().size()
                + " | Detalles: " + sistema.getDetallesComanda().size()
                + " | Reservas: " + sistema.getReservas().size();

        String htmlFinal = plantilla
                .replace("{{TITULO}}", escaparHtml("Sistema Restaurante"))
                .replace("{{RESUMEN}}", escaparHtml(resumen))
                .replace("{{CONTENIDO}}", contenidoHtml);

        try {
            Files.writeString(Path.of(archivoSalida), htmlFinal, StandardCharsets.UTF_8);
            System.out.println("HTML generado en: " + archivoSalida);
        } catch (IOException e) {
            System.out.println("Error al escribir el archivo HTML " + archivoSalida + ": " + e.getMessage());
        }
    }

    private String cargarPlantilla() {
        Path ruta = Path.of(archivoPlantilla);
        if (Files.exists(ruta)) {
            try {
                return Files.readString(ruta, StandardCharsets.UTF_8);
            } catch (IOException e) {
                System.out.println("Aviso: no se pudo leer " + archivoPlantilla + ", se usará plantilla base.");
            }
        } else {
            System.out.println("Aviso: no se encontró " + archivoPlantilla + ", se usará plantilla base.");
        }

        return """
                <!DOCTYPE html>
                <html lang="es">
                <head>
                  <meta charset="UTF-8">
                  <title>{{TITULO}}</title>
                  <style>
                    body { font-family: Arial, sans-serif; margin: 24px; }
                    table { width: 100%; border-collapse: collapse; margin-bottom: 24px; }
                    th, td { border: 1px solid #ccc; padding: 8px; text-align: left; }
                    th { background-color: #222; color: #fff; }
                  </style>
                </head>
                <body>
                  <h1>{{TITULO}}</h1>
                  <p>{{RESUMEN}}</p>
                  {{CONTENIDO}}
                </body>
                </html>
                """;
    }

    private String construirTablas(SistemaRestaurante sistema) {
        StringBuilder sb = new StringBuilder();

        sb.append("<h2>Empleados</h2>");
        sb.append("<table><tr><th>ID</th><th>Nombres</th><th>Apellidos</th><th>Teléfono</th><th>Cargo</th><th>Usuario</th><th>Estado</th></tr>");
        for (Empleado e : sistema.getEmpleados()) {
            sb.append("<tr>")
              .append(celda(e.getId()))
              .append(celda(e.getNombres()))
              .append(celda(e.getApellidos()))
              .append(celda(e.getTelefono()))
              .append(celda(e.getCargo()))
              .append(celda(e.getUsuario()))
              .append(celda(e.getEstado()))
              .append("</tr>");
        }
        sb.append("</table>");

        sb.append("<h2>Mesas</h2>");
        sb.append("<table><tr><th>ID</th><th>Número</th><th>Capacidad</th><th>Ubicación</th><th>Estado</th></tr>");
        for (Mesa m : sistema.getMesas()) {
            sb.append("<tr>")
              .append(celda(m.getId()))
              .append(celda(m.getNumero()))
              .append(celda(m.getCapacidad()))
              .append(celda(m.getUbicacion()))
              .append(celda(m.getEstado()))
              .append("</tr>");
        }
        sb.append("</table>");

        sb.append("<h2>Clientes</h2>");
        sb.append("<table><tr><th>ID</th><th>Nombres</th><th>Apellidos</th><th>Teléfono</th><th>Correo</th></tr>");
        for (Cliente c : sistema.getClientes()) {
            sb.append("<tr>")
              .append(celda(c.getId()))
              .append(celda(c.getNombres()))
              .append(celda(c.getApellidos()))
              .append(celda(c.getTelefono()))
              .append(celda(c.getCorreo()))
              .append("</tr>");
        }
        sb.append("</table>");

        sb.append("<h2>Productos</h2>");
        sb.append("<table><tr><th>ID</th><th>Nombre</th><th>Descripción</th><th>Categoría</th><th>Disponible</th></tr>");
        for (Producto p : sistema.getProductos()) {
            sb.append("<tr>")
              .append(celda(p.getId()))
              .append(celda(p.getNombre()))
              .append(celda(p.getDescripcion()))
              .append(celda(p.getCategoria()))
              .append(celda(p.isDisponible()))
              .append("</tr>");
        }
        sb.append("</table>");

        sb.append("<h2>Pedidos</h2>");
        sb.append("<table><tr><th>ID</th><th>Cliente ID</th><th>Empleado ID</th><th>Mesa ID</th><th>Fecha/Hora</th><th>Estado</th></tr>");
        for (Pedido pe : sistema.getPedidos()) {
            sb.append("<tr>")
              .append(celda(pe.getId()))
              .append(celda(pe.getClienteId()))
              .append(celda(pe.getEmpleadoId()))
              .append(celda(pe.getMesaId()))
              .append(celda(pe.getFechaHora()))
              .append(celda(pe.getEstado()))
              .append("</tr>");
        }
        sb.append("</table>");

        sb.append("<h2>Cocinas</h2>");
        sb.append("<table><tr><th>ID</th><th>Nombre</th><th>Descripción</th><th>Estado</th></tr>");
        for (Cocina co : sistema.getCocinas()) {
            sb.append("<tr>")
              .append(celda(co.getId()))
              .append(celda(co.getNombre()))
              .append(celda(co.getDescripcion()))
              .append(celda(co.getEstado()))
              .append("</tr>");
        }
        sb.append("</table>");

        sb.append("<h2>Comandas</h2>");
        sb.append("<table><tr><th>ID</th><th>Pedido ID</th><th>Cocina ID</th><th>Fecha/Hora</th><th>Estado</th><th>Observación</th></tr>");
        for (Comanda cm : sistema.getComandas()) {
            sb.append("<tr>")
              .append(celda(cm.getId()))
              .append(celda(cm.getPedidoId()))
              .append(celda(cm.getCocinaId()))
              .append(celda(cm.getFechaHora()))
              .append(celda(cm.getEstado()))
              .append(celda(cm.getObservacion()))
              .append("</tr>");
        }
        sb.append("</table>");

        sb.append("<h2>Detalles de Comanda</h2>");
        sb.append("<table><tr><th>ID</th><th>Comanda ID</th><th>Producto ID</th><th>Cantidad</th><th>Nota</th></tr>");
        for (DetalleComanda dc : sistema.getDetallesComanda()) {
            sb.append("<tr>")
              .append(celda(dc.getId()))
              .append(celda(dc.getComandaId()))
              .append(celda(dc.getProductoId()))
              .append(celda(dc.getCantidad()))
              .append(celda(dc.getNota()))
              .append("</tr>");
        }
        sb.append("</table>");

        sb.append("<h2>Reservas</h2>");
        sb.append("<table><tr><th>ID</th><th>Cliente ID</th><th>Mesa ID</th><th>Fecha/Hora</th><th>Personas</th><th>Estado</th><th>Observación</th></tr>");
        for (Reserva r : sistema.getReservas()) {
            sb.append("<tr>")
              .append(celda(r.getId()))
              .append(celda(r.getClienteId()))
              .append(celda(r.getMesaId()))
              .append(celda(r.getFechaHora()))
              .append(celda(r.getNumPersonas()))
              .append(celda(r.getEstado()))
              .append(celda(r.getObservacion()))
              .append("</tr>");
        }
        sb.append("</table>");

        return sb.toString();
    }

    private String celda(Object valor) {
        return "<td>" + escaparHtml(valor == null ? "" : String.valueOf(valor)) + "</td>";
    }

    private String escaparHtml(String texto) {
        return texto
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;");
    }
}