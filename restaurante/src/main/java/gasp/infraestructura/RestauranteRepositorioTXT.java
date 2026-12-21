package gasp.infraestructura;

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
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.List;

public class RestauranteRepositorioTXT implements RestauranteRepositorio {

    // // Atributos
    private final String nombreArchivo;

    // // Constructores
    public RestauranteRepositorioTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // // Métodos
    @Override
    public SistemaRestaurante getSistema() {
        try {
            List<String> lineas = Files.readAllLines(Path.of(nombreArchivo));
            SistemaRestaurante sistema = new SistemaRestaurante();

            for (int i = 0; i < lineas.size(); i++) {
                String fila = lineas.get(i);
                if (fila.isBlank()) {
                    continue;
                }

                System.out.println("fila " + fila);
                String[] campo = fila.split(";", -1);
                String tipo = campo[0].trim().toUpperCase();

                switch (tipo) {
                    case "EMPLEADO" -> sistema.getEmpleados().add(new Empleado(
                        Integer.parseInt(campo[1].trim()),
                        campo[2].trim(),
                        campo[3].trim(),
                        campo[4].trim(),
                        campo[5].trim(),
                        campo[6].trim(),
                        campo[7].trim()
                    ));
                    case "MESA" -> sistema.getMesas().add(new Mesa(
                        Integer.parseInt(campo[1].trim()),
                        Integer.parseInt(campo[2].trim()),
                        Integer.parseInt(campo[3].trim()),
                        campo[4].trim(),
                        campo[5].trim()
                    ));
                    case "CLIENTE" -> sistema.getClientes().add(new Cliente(
                        Integer.parseInt(campo[1].trim()),
                        campo[2].trim(),
                        campo[3].trim(),
                        campo[4].trim(),
                        campo[5].trim()
                    ));
                    case "PRODUCTO" -> sistema.getProductos().add(new Producto(
                        Integer.parseInt(campo[1].trim()),
                        campo[2].trim(),
                        campo[3].trim(),
                        campo[4].trim(),
                        Boolean.parseBoolean(campo[5].trim())
                    ));
                    case "PEDIDO" -> sistema.getPedidos().add(new Pedido(
                        Integer.parseInt(campo[1].trim()),
                        Integer.parseInt(campo[2].trim()),
                        Integer.parseInt(campo[3].trim()),
                        Integer.parseInt(campo[4].trim()),
                        LocalDateTime.parse(campo[5].trim()),
                        campo[6].trim()
                    ));
                    case "COCINA" -> sistema.getCocinas().add(new Cocina(
                        Integer.parseInt(campo[1].trim()),
                        campo[2].trim(),
                        campo[3].trim(),
                        campo[4].trim()
                    ));
                    case "COMANDA" -> sistema.getComandas().add(new Comanda(
                        Integer.parseInt(campo[1].trim()),
                        Integer.parseInt(campo[2].trim()),
                        Integer.parseInt(campo[3].trim()),
                        LocalDateTime.parse(campo[4].trim()),
                        campo[5].trim(),
                        campo.length > 6 ? campo[6].trim() : ""
                    ));
                    case "DETALLE_COMANDA" -> sistema.getDetallesComanda().add(new DetalleComanda(
                        Integer.parseInt(campo[1].trim()),
                        Integer.parseInt(campo[2].trim()),
                        Integer.parseInt(campo[3].trim()),
                        Integer.parseInt(campo[4].trim()),
                        campo.length > 5 ? campo[5].trim() : ""
                    ));
                    case "RESERVA" -> sistema.getReservas().add(new Reserva(
                        Integer.parseInt(campo[1].trim()),
                        Integer.parseInt(campo[2].trim()),
                        Integer.parseInt(campo[3].trim()),
                        LocalDateTime.parse(campo[4].trim()),
                        Integer.parseInt(campo[5].trim()),
                        campo[6].trim(),
                        campo.length > 7 ? campo[7].trim() : ""
                    ));
                    default -> System.out.println("Tipo de registro desconocido en TXT (linea " + (i + 1) + "): " + tipo);
                }
            }

            return sistema;
        } catch (Exception e) {
            throw new RuntimeException("Error lectura archivo TXT: " + nombreArchivo, e);
        }
    }
}