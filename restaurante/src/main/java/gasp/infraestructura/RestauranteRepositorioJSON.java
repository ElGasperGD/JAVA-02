package gasp.infraestructura;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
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

public class RestauranteRepositorioJSON implements RestauranteRepositorio {

    // // Atributos
    private final String nombreArchivo;

    // // Constructores
    public RestauranteRepositorioJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // // Métodos
    @Override
    public SistemaRestaurante getSistema() {
        try {
            String contenido = Files.readString(Path.of(nombreArchivo));
            JsonObject raiz = JsonParser.parseString(contenido).getAsJsonObject();
            SistemaRestaurante sistema = new SistemaRestaurante();

            JsonArray empleados = getArrayOrNull(raiz, "empleados");
            if (empleados != null) {
                for (JsonElement elem : empleados) {
                    JsonObject o = elem.getAsJsonObject();
                    sistema.getEmpleados().add(new Empleado(
                        o.get("id").getAsInt(),
                        o.get("nombres").getAsString(),
                        o.get("apellidos").getAsString(),
                        o.get("telefono").getAsString(),
                        o.get("cargo").getAsString(),
                        o.get("usuario").getAsString(),
                        o.get("estado").getAsString()
                    ));
                }
            }

            JsonArray mesas = getArrayOrNull(raiz, "mesas");
            if (mesas != null) {
                for (JsonElement elem : mesas) {
                    JsonObject o = elem.getAsJsonObject();
                    sistema.getMesas().add(new Mesa(
                        o.get("id").getAsInt(),
                        o.get("numero").getAsInt(),
                        o.get("capacidad").getAsInt(),
                        o.get("ubicacion").getAsString(),
                        o.get("estado").getAsString()
                    ));
                }
            }

            JsonArray clientes = getArrayOrNull(raiz, "clientes");
            if (clientes != null) {
                for (JsonElement elem : clientes) {
                    JsonObject o = elem.getAsJsonObject();
                    sistema.getClientes().add(new Cliente(
                        o.get("id").getAsInt(),
                        o.get("nombres").getAsString(),
                        o.get("apellidos").getAsString(),
                        o.get("telefono").getAsString(),
                        o.get("correo").getAsString()
                    ));
                }
            }

            JsonArray productos = getArrayOrNull(raiz, "productos");
            if (productos != null) {
                for (JsonElement elem : productos) {
                    JsonObject o = elem.getAsJsonObject();
                    sistema.getProductos().add(new Producto(
                        o.get("id").getAsInt(),
                        o.get("nombre").getAsString(),
                        o.get("descripcion").getAsString(),
                        o.get("categoria").getAsString(),
                        o.get("disponible").getAsBoolean()
                    ));
                }
            }

            JsonArray pedidos = getArrayOrNull(raiz, "pedidos");
            if (pedidos != null) {
                for (JsonElement elem : pedidos) {
                    JsonObject o = elem.getAsJsonObject();
                    sistema.getPedidos().add(new Pedido(
                        o.get("id").getAsInt(),
                        o.get("clienteId").getAsInt(),
                        o.get("empleadoId").getAsInt(),
                        o.get("mesaId").getAsInt(),
                        LocalDateTime.parse(o.get("fechaHora").getAsString()),
                        o.get("estado").getAsString()
                    ));
                }
            }

            JsonArray cocinas = getArrayOrNull(raiz, "cocinas");
            if (cocinas != null) {
                for (JsonElement elem : cocinas) {
                    JsonObject o = elem.getAsJsonObject();
                    sistema.getCocinas().add(new Cocina(
                        o.get("id").getAsInt(),
                        o.get("nombre").getAsString(),
                        o.get("descripcion").getAsString(),
                        o.get("estado").getAsString()
                    ));
                }
            }

            JsonArray comandas = getArrayOrNull(raiz, "comandas");
            if (comandas != null) {
                for (JsonElement elem : comandas) {
                    JsonObject o = elem.getAsJsonObject();
                    sistema.getComandas().add(new Comanda(
                        o.get("id").getAsInt(),
                        o.get("pedidoId").getAsInt(),
                        o.get("cocinaId").getAsInt(),
                        LocalDateTime.parse(o.get("fechaHora").getAsString()),
                        o.get("estado").getAsString(),
                        getStringOrEmpty(o, "observacion")
                    ));
                }
            }

            JsonArray detalles = getArrayOrNull(raiz, "detallesComanda");
            if (detalles != null) {
                for (JsonElement elem : detalles) {
                    JsonObject o = elem.getAsJsonObject();
                    sistema.getDetallesComanda().add(new DetalleComanda(
                        o.get("id").getAsInt(),
                        o.get("comandaId").getAsInt(),
                        o.get("productoId").getAsInt(),
                        o.get("cantidad").getAsInt(),
                        getStringOrEmpty(o, "nota")
                    ));
                }
            }

            JsonArray reservas = getArrayOrNull(raiz, "reservas");
            if (reservas != null) {
                for (JsonElement elem : reservas) {
                    JsonObject o = elem.getAsJsonObject();
                    sistema.getReservas().add(new Reserva(
                        o.get("id").getAsInt(),
                        o.get("clienteId").getAsInt(),
                        o.get("mesaId").getAsInt(),
                        LocalDateTime.parse(o.get("fechaHora").getAsString()),
                        o.get("numPersonas").getAsInt(),
                        o.get("estado").getAsString(),
                        getStringOrEmpty(o, "observacion")
                    ));
                }
            }

            return sistema;
        } catch (Exception e) {
            throw new RuntimeException("Error lectura archivo JSON: " + nombreArchivo, e);
        }
    }

    private JsonArray getArrayOrNull(JsonObject raiz, String clave) {
        if (raiz.has(clave) && raiz.get(clave).isJsonArray()) {
            return raiz.getAsJsonArray(clave);
        }
        return null;
    }

    private String getStringOrEmpty(JsonObject obj, String clave) {
        if (obj.has(clave) && !obj.get(clave).isJsonNull()) {
            return obj.get(clave).getAsString();
        }
        return "";
    }
}