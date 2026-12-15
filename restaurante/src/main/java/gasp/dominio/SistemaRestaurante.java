package gasp.dominio;

import java.util.ArrayList;
import java.util.List;

public class SistemaRestaurante {
    private final List<Empleado> empleados = new ArrayList<>();
    private final List<Mesa> mesas = new ArrayList<>();
    private final List<Cliente> clientes = new ArrayList<>();
    private final List<Producto> productos = new ArrayList<>();
    private final List<Pedido> pedidos = new ArrayList<>();
    private final List<Cocina> cocinas = new ArrayList<>();
    private final List<Comanda> comandas = new ArrayList<>();
    private final List<DetalleComanda> detallesComanda = new ArrayList<>();
    private final List<Reserva> reservas = new ArrayList<>();

    public List<Empleado> getEmpleados() {
        return this.empleados;
    }

    public List<Mesa> getMesas() {
        return this.mesas;
    }

    public List<Cliente> getClientes() {
        return this.clientes;
    }

    public List<Producto> getProductos() {
        return this.productos;
    }

    public List<Pedido> getPedidos() {
        return this.pedidos;
    }

    public List<Cocina> getCocinas() {
        return this.cocinas;
    }

    public List<Comanda> getComandas() {
        return this.comandas;
    }

    public List<DetalleComanda> getDetallesComanda() {
        return this.detallesComanda;
    }

    public List<Reserva> getReservas() {
        return this.reservas;
    }
}