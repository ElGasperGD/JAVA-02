package gasp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ModeloRestaurante {

    public record Empleado(
        int idEmpleado,
        String nombres,
        String apellidos,
        String telefono,
        String cargo,
        String usuario,
        String estado
    ) {}

    public record Mesa(
        int idMesa,
        int numeroMesa,
        int capacidad,
        String ubicacion,
        String estado
    ) {}

    public record Cliente(
        int idCliente,
        String nombres,
        String apellidos,
        String telefono,
        String correo
    ) {}

    public record Producto(
        int idProducto,
        String nombre,
        String descripcion,
        String categoria,
        boolean disponibilidad
    ) {}

    public record Pedido(
        int idPedido,
        int idCliente,
        int idEmpleado,
        int idMesa,
        LocalDateTime fechaPedido,
        String estadoPedido
    ) {}

    public record Cocina(
        int idCocina,
        String nombre,
        String descripcion,
        String estado
    ) {}

    public record Comanda(
        int idComanda,
        int idPedido,
        int idCocina,
        LocalDateTime fechaEnvio,
        String estadoComanda,
        String observaciones
    ) {}

    public record DetalleComanda(
        int idDetalle,
        int idComanda,
        int idProducto,
        int cantidad,
        String observaciones
    ) {}

    public record Reserva(
        int idReserva,
        int idCliente,
        int idMesa,
        LocalDateTime fechaReserva,
        int numeroPersonas,
        String estadoReserva,
        String observaciones
    ) {}

    public static class SistemaRestaurante {
        private final List<Empleado> empleados = new ArrayList<>();
        private final List<Mesa> mesas = new ArrayList<>();
        private final List<Cliente> clientes = new ArrayList<>();
        private final List<Producto> productos = new ArrayList<>();
        private final List<Pedido> pedidos = new ArrayList<>();
        private final List<Cocina> cocinas = new ArrayList<>();
        private final List<Comanda> comandas = new ArrayList<>();
        private final List<DetalleComanda> detallesComanda = new ArrayList<>();
        private final List<Reserva> reservas = new ArrayList<>();

        public List<Empleado> getEmpleados() { return empleados; }
        public List<Mesa> getMesas() { return mesas; }
        public List<Cliente> getClientes() { return clientes; }
        public List<Producto> getProductos() { return productos; }
        public List<Pedido> getPedidos() { return pedidos; }
        public List<Cocina> getCocinas() { return cocinas; }
        public List<Comanda> getComandas() { return comandas; }
        public List<DetalleComanda> getDetallesComanda() { return detallesComanda; }
        public List<Reserva> getReservas() { return reservas; }
    }
}