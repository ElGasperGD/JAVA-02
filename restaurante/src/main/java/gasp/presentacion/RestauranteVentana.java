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
import java.awt.BorderLayout;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class RestauranteVentana {

    private final String titulo;
    private final int largo;
    private final int alto;

    public RestauranteVentana(String titulo, int largo, int alto) {
        this.titulo = (titulo != null && !titulo.isBlank()) ? titulo.trim() : "Sistema Restaurante";
        this.largo = largo > 0 ? largo : 900;
        this.alto = alto > 0 ? alto : 600;
    }

    public void show(SistemaRestaurante sistema) {
        SistemaRestaurante datos = (sistema != null) ? sistema : new SistemaRestaurante();
        SwingUtilities.invokeLater(() -> dibujar(datos));
    }

    private void dibujar(SistemaRestaurante sistema) {
        JFrame ventana = new JFrame(titulo);
        ventana.setSize(largo, alto);
        ventana.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        ventana.setLocationRelativeTo(null);
        ventana.setLayout(new BorderLayout(8, 8));

        String resumen = "Empleados: " + sistema.getEmpleados().size()
                + " | Mesas: " + sistema.getMesas().size()
                + " | Clientes: " + sistema.getClientes().size()
                + " | Productos: " + sistema.getProductos().size()
                + " | Pedidos: " + sistema.getPedidos().size()
                + " | Cocinas: " + sistema.getCocinas().size()
                + " | Comandas: " + sistema.getComandas().size()
                + " | Detalles: " + sistema.getDetallesComanda().size()
                + " | Reservas: " + sistema.getReservas().size();

        JLabel etiquetaResumen = new JLabel(resumen, SwingConstants.CENTER);
        ventana.add(etiquetaResumen, BorderLayout.NORTH);

        JTabbedPane pestanas = new JTabbedPane();
        pestanas.addTab("Empleados", crearPanelTabla(
                new String[]{"ID", "Nombres", "Apellidos", "Teléfono", "Cargo", "Usuario", "Estado"},
                mapearEmpleados(sistema.getEmpleados())
        ));
        pestanas.addTab("Mesas", crearPanelTabla(
                new String[]{"ID", "Número", "Capacidad", "Ubicación", "Estado"},
                mapearMesas(sistema.getMesas())
        ));
        pestanas.addTab("Clientes", crearPanelTabla(
                new String[]{"ID", "Nombres", "Apellidos", "Teléfono", "Correo"},
                mapearClientes(sistema.getClientes())
        ));
        pestanas.addTab("Productos", crearPanelTabla(
                new String[]{"ID", "Nombre", "Descripción", "Categoría", "Disponible"},
                mapearProductos(sistema.getProductos())
        ));
        pestanas.addTab("Pedidos", crearPanelTabla(
                new String[]{"ID", "Cliente ID", "Empleado ID", "Mesa ID", "Fecha/Hora", "Estado"},
                mapearPedidos(sistema.getPedidos())
        ));
        pestanas.addTab("Cocinas", crearPanelTabla(
                new String[]{"ID", "Nombre", "Descripción", "Estado"},
                mapearCocinas(sistema.getCocinas())
        ));
        pestanas.addTab("Comandas", crearPanelTabla(
                new String[]{"ID", "Pedido ID", "Cocina ID", "Fecha/Hora", "Estado", "Observación"},
                mapearComandas(sistema.getComandas())
        ));
        pestanas.addTab("Detalles Comanda", crearPanelTabla(
                new String[]{"ID", "Comanda ID", "Producto ID", "Cantidad", "Nota"},
                mapearDetallesComanda(sistema.getDetallesComanda())
        ));
        pestanas.addTab("Reservas", crearPanelTabla(
                new String[]{"ID", "Cliente ID", "Mesa ID", "Fecha/Hora", "Personas", "Estado", "Observación"},
                mapearReservas(sistema.getReservas())
        ));

        ventana.add(pestanas, BorderLayout.CENTER);
        ventana.setVisible(true);
    }

    private JPanel crearPanelTabla(String[] columnas, Object[][] filas) {
        JPanel panel = new JPanel(new BorderLayout());
        DefaultTableModel modelo = new DefaultTableModel(filas, columnas) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable tabla = new JTable(modelo);
        tabla.setAutoCreateRowSorter(true);
        panel.add(new JScrollPane(tabla), BorderLayout.CENTER);
        return panel;
    }

    private Object[][] mapearEmpleados(List<Empleado> lista) {
        Object[][] filas = new Object[lista.size()][7];
        for (int i = 0; i < lista.size(); i++) {
            Empleado e = lista.get(i);
            filas[i] = new Object[]{
                e.getId(), e.getNombres(), e.getApellidos(),
                e.getTelefono(), e.getCargo(), e.getUsuario(), e.getEstado()
            };
        }
        return filas;
    }

    private Object[][] mapearMesas(List<Mesa> lista) {
        Object[][] filas = new Object[lista.size()][5];
        for (int i = 0; i < lista.size(); i++) {
            Mesa m = lista.get(i);
            filas[i] = new Object[]{
                m.getId(), m.getNumero(), m.getCapacidad(), m.getUbicacion(), m.getEstado()
            };
        }
        return filas;
    }

    private Object[][] mapearClientes(List<Cliente> lista) {
        Object[][] filas = new Object[lista.size()][5];
        for (int i = 0; i < lista.size(); i++) {
            Cliente c = lista.get(i);
            filas[i] = new Object[]{
                c.getId(), c.getNombres(), c.getApellidos(), c.getTelefono(), c.getCorreo()
            };
        }
        return filas;
    }

    private Object[][] mapearProductos(List<Producto> lista) {
        Object[][] filas = new Object[lista.size()][5];
        for (int i = 0; i < lista.size(); i++) {
            Producto p = lista.get(i);
            filas[i] = new Object[]{
                p.getId(), p.getNombre(), p.getDescripcion(), p.getCategoria(), p.isDisponible()
            };
        }
        return filas;
    }

    private Object[][] mapearPedidos(List<Pedido> lista) {
        Object[][] filas = new Object[lista.size()][6];
        for (int i = 0; i < lista.size(); i++) {
            Pedido pe = lista.get(i);
            filas[i] = new Object[]{
                pe.getId(), pe.getClienteId(), pe.getEmpleadoId(),
                pe.getMesaId(), pe.getFechaHora(), pe.getEstado()
            };
        }
        return filas;
    }

    private Object[][] mapearCocinas(List<Cocina> lista) {
        Object[][] filas = new Object[lista.size()][4];
        for (int i = 0; i < lista.size(); i++) {
            Cocina co = lista.get(i);
            filas[i] = new Object[]{
                co.getId(), co.getNombre(), co.getDescripcion(), co.getEstado()
            };
        }
        return filas;
    }

    private Object[][] mapearComandas(List<Comanda> lista) {
        Object[][] filas = new Object[lista.size()][6];
        for (int i = 0; i < lista.size(); i++) {
            Comanda cm = lista.get(i);
            filas[i] = new Object[]{
                cm.getId(), cm.getPedidoId(), cm.getCocinaId(),
                cm.getFechaHora(), cm.getEstado(), cm.getObservacion()
            };
        }
        return filas;
    }

    private Object[][] mapearDetallesComanda(List<DetalleComanda> lista) {
        Object[][] filas = new Object[lista.size()][5];
        for (int i = 0; i < lista.size(); i++) {
            DetalleComanda dc = lista.get(i);
            filas[i] = new Object[]{
                dc.getId(), dc.getComandaId(), dc.getProductoId(), dc.getCantidad(), dc.getNota()
            };
        }
        return filas;
    }

    private Object[][] mapearReservas(List<Reserva> lista) {
        Object[][] filas = new Object[lista.size()][7];
        for (int i = 0; i < lista.size(); i++) {
            Reserva r = lista.get(i);
            filas[i] = new Object[]{
                r.getId(), r.getClienteId(), r.getMesaId(),
                r.getFechaHora(), r.getNumPersonas(), r.getEstado(), r.getObservacion()
            };
        }
        return filas;
    }
}