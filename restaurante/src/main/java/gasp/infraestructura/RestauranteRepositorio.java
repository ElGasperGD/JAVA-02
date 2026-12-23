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

public interface RestauranteRepositorio {
    SistemaRestaurante getSistema();

    default boolean soportaEscritura() {
        return false;
    }

    // --- Clientes ---
    default boolean existeCliente(int id) {
        throw new UnsupportedOperationException("Operación no soportada.");
    }
    default void insertarCliente(Cliente c) {
        throw new UnsupportedOperationException("Operación no soportada.");
    }
    default void actualizarCliente(Cliente c) {
        throw new UnsupportedOperationException("Operación no soportada.");
    }
    default void eliminarCliente(int id) {
        throw new UnsupportedOperationException("Operación no soportada.");
    }

    // --- Empleados ---
    default boolean existeEmpleado(int id) {
        throw new UnsupportedOperationException("Operación no soportada.");
    }
    default void insertarEmpleado(Empleado e) {
        throw new UnsupportedOperationException("Operación no soportada.");
    }
    default void actualizarEmpleado(Empleado e) {
        throw new UnsupportedOperationException("Operación no soportada.");
    }
    default void eliminarEmpleado(int id) {
        throw new UnsupportedOperationException("Operación no soportada.");
    }

    // --- Mesas ---
    default boolean existeMesa(int id) {
        throw new UnsupportedOperationException("Operación no soportada.");
    }
    default void insertarMesa(Mesa m) {
        throw new UnsupportedOperationException("Operación no soportada.");
    }
    default void actualizarMesa(Mesa m) {
        throw new UnsupportedOperationException("Operación no soportada.");
    }
    default void eliminarMesa(int id) {
        throw new UnsupportedOperationException("Operación no soportada.");
    }

    // --- Productos ---
    default boolean existeProducto(int id) {
        throw new UnsupportedOperationException("Operación no soportada.");
    }
    default void insertarProducto(Producto p) {
        throw new UnsupportedOperationException("Operación no soportada.");
    }
    default void actualizarProducto(Producto p) {
        throw new UnsupportedOperationException("Operación no soportada.");
    }
    default void eliminarProducto(int id) {
        throw new UnsupportedOperationException("Operación no soportada.");
    }

    // --- Pedidos ---
    default boolean existePedido(int id) {
        throw new UnsupportedOperationException("Operación no soportada.");
    }
    default void insertarPedido(Pedido p) {
        throw new UnsupportedOperationException("Operación no soportada.");
    }
    default void actualizarPedido(Pedido p) {
        throw new UnsupportedOperationException("Operación no soportada.");
    }
    default void eliminarPedido(int id) {
        throw new UnsupportedOperationException("Operación no soportada.");
    }

    // --- Cocinas ---
    default boolean existeCocina(int id) {
        throw new UnsupportedOperationException("Operación no soportada.");
    }
    default void insertarCocina(Cocina c) {
        throw new UnsupportedOperationException("Operación no soportada.");
    }
    default void actualizarCocina(Cocina c) {
        throw new UnsupportedOperationException("Operación no soportada.");
    }
    default void eliminarCocina(int id) {
        throw new UnsupportedOperationException("Operación no soportada.");
    }

    // --- Comandas ---
    default boolean existeComanda(int id) {
        throw new UnsupportedOperationException("Operación no soportada.");
    }
    default void insertarComanda(Comanda c) {
        throw new UnsupportedOperationException("Operación no soportada.");
    }
    default void actualizarComanda(Comanda c) {
        throw new UnsupportedOperationException("Operación no soportada.");
    }
    default void eliminarComanda(int id) {
        throw new UnsupportedOperationException("Operación no soportada.");
    }

    // --- Detalles Comanda ---
    default boolean existeDetalleComanda(int id) {
        throw new UnsupportedOperationException("Operación no soportada.");
    }
    default void insertarDetalleComanda(DetalleComanda d) {
        throw new UnsupportedOperationException("Operación no soportada.");
    }
    default void actualizarDetalleComanda(DetalleComanda d) {
        throw new UnsupportedOperationException("Operación no soportada.");
    }
    default void eliminarDetalleComanda(int id) {
        throw new UnsupportedOperationException("Operación no soportada.");
    }

    // --- Reservas ---
    default boolean existeReserva(int id) {
        throw new UnsupportedOperationException("Operación no soportada.");
    }
    default void insertarReserva(Reserva r) {
        throw new UnsupportedOperationException("Operación no soportada.");
    }
    default void actualizarReserva(Reserva r) {
        throw new UnsupportedOperationException("Operación no soportada.");
    }
    default void eliminarReserva(int id) {
        throw new UnsupportedOperationException("Operación no soportada.");
    }
}