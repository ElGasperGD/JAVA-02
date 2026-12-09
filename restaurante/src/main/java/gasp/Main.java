package gasp;

import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        ModeloRestaurante.SistemaRestaurante sistema = new ModeloRestaurante.SistemaRestaurante();

        // Empleado
        sistema.getEmpleados().add(new ModeloRestaurante.Empleado(1, "Carlos Alberto", "Mendoza Ruiz", "0991234567", "Mesero", "cmendoza", "activo"));
        sistema.getEmpleados().add(new ModeloRestaurante.Empleado(2, "Maria Fernanda", "Lopez Torres", "0987654321", "Mesera", "mlopez", "activo"));
        sistema.getEmpleados().add(new ModeloRestaurante.Empleado(3, "Andres Felipe", "Ramirez Soto", "0971122334", "Administrador", "aramirez", "activo"));
        sistema.getEmpleados().add(new ModeloRestaurante.Empleado(4, "Jorge Luis", "Castro Vega", "0965544332", "Cocinero", "jcastro", "activo"));
        sistema.getEmpleados().add(new ModeloRestaurante.Empleado(5, "Lucia Gabriela", "Ortiz Paredes", "0959988776", "Anfitriona", "lortiz", "activo"));

        // Mesa
        sistema.getMesas().add(new ModeloRestaurante.Mesa(1, 1, 2, "Ventana principal", "disponible"));
        sistema.getMesas().add(new ModeloRestaurante.Mesa(2, 2, 4, "Salon central", "ocupada"));
        sistema.getMesas().add(new ModeloRestaurante.Mesa(3, 3, 4, "Salon central", "reservada"));
        sistema.getMesas().add(new ModeloRestaurante.Mesa(4, 4, 6, "Terraza", "ocupada"));
        sistema.getMesas().add(new ModeloRestaurante.Mesa(5, 5, 8, "Salon privado", "disponible"));

        // Cliente
        sistema.getClientes().add(new ModeloRestaurante.Cliente(1, "Daniel Alejandro", "Perez Molina", "0998765432", "daniel.perez@example.com"));
        sistema.getClientes().add(new ModeloRestaurante.Cliente(2, "Valentina Sofia", "Gomez Rivera", "0981234567", "valentina.gomez@example.com"));
        sistema.getClientes().add(new ModeloRestaurante.Cliente(3, "Mateo Sebastian", "Torres Castillo", "0978877665", "mateo.torres@example.com"));
        sistema.getClientes().add(new ModeloRestaurante.Cliente(4, "Camila Isabel", "Vargas Leon", "0967788990", "camila.vargas@example.com"));
        sistema.getClientes().add(new ModeloRestaurante.Cliente(5, "Sebastian Emilio", "Navarro Cordero", "0954433221", "sebastian.navarro@example.com"));

        // Producto
        sistema.getProductos().add(new ModeloRestaurante.Producto(1, "Seco de Pollo", "Pollo guisado acompañado de arroz amarillo, maduro y ensalada.", "Plato principal", true));
        sistema.getProductos().add(new ModeloRestaurante.Producto(2, "Encebollado", "Sopa tradicional de pescado albacora con yuca y cebolla curtida.", "Sopa", true));
        sistema.getProductos().add(new ModeloRestaurante.Producto(3, "Llapingachos", "Tortillas de papa acompañadas de huevo frito, chorizo y aguacate.", "Plato principal", true));
        sistema.getProductos().add(new ModeloRestaurante.Producto(4, "Jugo de Mora", "Bebida natural preparada con mora fresca.", "Bebida", true));
        sistema.getProductos().add(new ModeloRestaurante.Producto(5, "Flan de Vainilla", "Postre tradicional horneado con baño de caramelo.", "Postre", true));

        // Pedido
        sistema.getPedidos().add(new ModeloRestaurante.Pedido(1, 1, 1, 2, LocalDateTime.parse("2026-12-09T12:30:00"), "en_preparacion"));
        sistema.getPedidos().add(new ModeloRestaurante.Pedido(2, 2, 2, 1, LocalDateTime.parse("2026-12-09T12:45:00"), "registrado"));
        sistema.getPedidos().add(new ModeloRestaurante.Pedido(3, 3, 1, 4, LocalDateTime.parse("2026-12-09T13:00:00"), "listo"));
        sistema.getPedidos().add(new ModeloRestaurante.Pedido(4, 4, 2, 3, LocalDateTime.parse("2026-12-09T13:15:00"), "entregado"));
        sistema.getPedidos().add(new ModeloRestaurante.Pedido(5, 5, 1, 5, LocalDateTime.parse("2026-12-09T13:30:00"), "en_preparacion"));

        // Cocina
        sistema.getCocinas().add(new ModeloRestaurante.Cocina(1, "Cocina Principal", "Preparacion de platos fuertes, guisos y sopas.", "activa"));
        sistema.getCocinas().add(new ModeloRestaurante.Cocina(2, "Estacion de Bebidas", "Preparacion de jugos naturales, batidos y refrescos.", "activa"));
        sistema.getCocinas().add(new ModeloRestaurante.Cocina(3, "Area de Parrilla", "Preparacion de carnes asadas, chorizos y guarniciones a la plancha.", "activa"));
        sistema.getCocinas().add(new ModeloRestaurante.Cocina(4, "Reposteria y Postres", "Emplatado y preparacion de postres frios y horneados.", "activa"));
        sistema.getCocinas().add(new ModeloRestaurante.Cocina(5, "Cocina Fria y Entradas", "Preparacion de ensaladas, ceviches y entradas frias.", "activa"));

        // Comanda
        sistema.getComandas().add(new ModeloRestaurante.Comanda(1, 1, 1, LocalDateTime.parse("2026-12-09T12:32:00"), "en_preparacion", "Servir el seco sin picante."));
        sistema.getComandas().add(new ModeloRestaurante.Comanda(2, 2, 1, LocalDateTime.parse("2026-12-09T12:47:00"), "pendiente", "Encebollado con porcion extra de chifle."));
        sistema.getComandas().add(new ModeloRestaurante.Comanda(3, 3, 3, LocalDateTime.parse("2026-12-09T13:02:00"), "lista", "Chorizo bien dorado."));
        sistema.getComandas().add(new ModeloRestaurante.Comanda(4, 4, 2, LocalDateTime.parse("2026-12-09T13:16:00"), "entregada", "Jugos con poco hielo."));
        sistema.getComandas().add(new ModeloRestaurante.Comanda(5, 5, 4, LocalDateTime.parse("2026-12-09T13:32:00"), "en_preparacion", "Postres para servir al final."));

        // Detalle_Comanda
        sistema.getDetallesComanda().add(new ModeloRestaurante.DetalleComanda(1, 1, 1, 2, "Sin aji ni picante."));
        sistema.getDetallesComanda().add(new ModeloRestaurante.DetalleComanda(2, 2, 2, 3, "Con bastante cebolla curtida."));
        sistema.getDetallesComanda().add(new ModeloRestaurante.DetalleComanda(3, 3, 3, 2, "Huevo termino medio."));
        sistema.getDetallesComanda().add(new ModeloRestaurante.DetalleComanda(4, 4, 4, 4, "Bajos en azucar."));
        sistema.getDetallesComanda().add(new ModeloRestaurante.DetalleComanda(5, 5, 5, 2, "Con caramelo extra."));

        // Reserva
        sistema.getReservas().add(new ModeloRestaurante.Reserva(1, 4, 3, LocalDateTime.parse("2026-12-09T19:00:00"), 4, "confirmada", "Celebracion de cumpleaños familiar."));
        sistema.getReservas().add(new ModeloRestaurante.Reserva(2, 1, 5, LocalDateTime.parse("2026-12-10T20:00:00"), 7, "pendiente", "Reunion de trabajo, solicitan zona tranquila."));
        sistema.getReservas().add(new ModeloRestaurante.Reserva(3, 2, 1, LocalDateTime.parse("2026-12-11T13:00:00"), 2, "confirmada", "Mesa junto a la ventana."));
        sistema.getReservas().add(new ModeloRestaurante.Reserva(4, 3, 4, LocalDateTime.parse("2026-12-12T14:30:00"), 5, "confirmada", "Almuerzo en terraza."));
        sistema.getReservas().add(new ModeloRestaurante.Reserva(5, 5, 2, LocalDateTime.parse("2026-12-13T19:30:00"), 4, "pendiente", "Requieren silla para bebe."));

        System.out.println("Pedidos cargados: " + sistema.getPedidos().size());
        System.out.println("Reservas cargadas: " + sistema.getReservas().size());
    }
}