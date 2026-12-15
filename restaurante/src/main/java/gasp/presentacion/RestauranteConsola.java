package gasp.presentacion;

import gasp.dominio.SistemaRestaurante;

public class RestauranteConsola {
    public void show(SistemaRestaurante sistema) {
        System.out.println("=== Resumen Sistema Restaurante ===");
        System.out.println("Empleados: " + sistema.getEmpleados().size());
        System.out.println("Mesas: " + sistema.getMesas().size());
        System.out.println("Clientes: " + sistema.getClientes().size());
        System.out.println("Productos: " + sistema.getProductos().size());
        System.out.println("Pedidos: " + sistema.getPedidos().size());
        System.out.println("Cocinas: " + sistema.getCocinas().size());
        System.out.println("Comandas: " + sistema.getComandas().size());
        System.out.println("Detalles de comanda: " + sistema.getDetallesComanda().size());
        System.out.println("Reservas: " + sistema.getReservas().size());
    }
}