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
import gasp.infraestructura.RestauranteRepositorio;
import java.awt.BorderLayout;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class RestauranteVentana {

    private final String titulo;
    private final int largo;
    private final int alto;
    private JLabel etiquetaResumen;
    private SistemaRestaurante sistemaActual;
    private RestauranteRepositorio repositorio;

    public RestauranteVentana(String titulo, int largo, int alto) {
        this.titulo = (titulo != null && !titulo.isBlank()) ? titulo.trim() : "Sistema Restaurante";
        this.largo = largo > 0 ? largo : 950;
        this.alto = alto > 0 ? alto : 620;
    }

    public void setRepositorio(RestauranteRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public void show(SistemaRestaurante sistema) {
        SistemaRestaurante datos = (sistema != null) ? sistema : new SistemaRestaurante();
        this.sistemaActual = datos;
        SwingUtilities.invokeLater(() -> dibujar(datos));
    }

    private void dibujar(SistemaRestaurante sistema) {
        JFrame ventana = new JFrame(titulo);
        ventana.setSize(largo, alto);
        ventana.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        ventana.setLocationRelativeTo(null);
        ventana.setLayout(new BorderLayout(8, 8));

        etiquetaResumen = new JLabel(construirResumen(sistema));
        ventana.add(etiquetaResumen, BorderLayout.NORTH);

        JTabbedPane pestanas = new JTabbedPane();

        pestanas.addTab("Empleados", crearPestanaEntidad(
                "Empleado",
                new String[]{"ID", "Nombres", "Apellidos", "Teléfono", "Cargo", "Usuario", "Estado"},
                sistema.getEmpleados(), this::filaEmpleado, this::idEmpleado, this::construirEmpleado
        ));
        pestanas.addTab("Mesas", crearPestanaEntidad(
                "Mesa",
                new String[]{"ID", "Número", "Capacidad", "Ubicación", "Estado"},
                sistema.getMesas(), this::filaMesa, this::idMesa, this::construirMesa
        ));
        pestanas.addTab("Clientes", crearPestanaEntidad(
                "Cliente",
                new String[]{"ID", "Nombres", "Apellidos", "Teléfono", "Correo"},
                sistema.getClientes(), this::filaCliente, this::idCliente, this::construirCliente
        ));
        pestanas.addTab("Productos", crearPestanaEntidad(
                "Producto",
                new String[]{"ID", "Nombre", "Descripción", "Categoría", "Disponible"},
                sistema.getProductos(), this::filaProducto, this::idProducto, this::construirProducto
        ));
        pestanas.addTab("Pedidos", crearPestanaEntidad(
                "Pedido",
                new String[]{"ID", "Cliente ID", "Empleado ID", "Mesa ID", "Fecha/Hora", "Estado"},
                sistema.getPedidos(), this::filaPedido, this::idPedido, this::construirPedido
        ));
        pestanas.addTab("Cocinas", crearPestanaEntidad(
                "Cocina",
                new String[]{"ID", "Nombre", "Descripción", "Estado"},
                sistema.getCocinas(), this::filaCocina, this::idCocina, this::construirCocina
        ));
        pestanas.addTab("Comandas", crearPestanaEntidad(
                "Comanda",
                new String[]{"ID", "Pedido ID", "Cocina ID", "Fecha/Hora", "Estado", "Observación"},
                sistema.getComandas(), this::filaComanda, this::idComanda, this::construirComanda
        ));
        pestanas.addTab("Detalles Comanda", crearPestanaEntidad(
                "Detalle Comanda",
                new String[]{"ID", "Comanda ID", "Producto ID", "Cantidad", "Nota"},
                sistema.getDetallesComanda(), this::filaDetalleComanda, this::idDetalleComanda, this::construirDetalleComanda
        ));
        pestanas.addTab("Reservas", crearPestanaEntidad(
                "Reserva",
                new String[]{"ID", "Cliente ID", "Mesa ID", "Fecha/Hora", "Personas", "Estado", "Observación"},
                sistema.getReservas(), this::filaReserva, this::idReserva, this::construirReserva
        ));

        ventana.add(pestanas, BorderLayout.CENTER);
        ventana.setVisible(true);
    }

    @FunctionalInterface private interface MapeadorFila<T> { Object[] mapear(T item); }
    @FunctionalInterface private interface ExtractorId<T> { String getId(T item); }
    @FunctionalInterface private interface ConstructorEntidad<T> { T construir(T anterior, RestauranteFormularioPanel form); }

    private <T> JPanel crearPestanaEntidad(
            String nombreEntidad,
            String[] columnas,
            List<T> lista,
            MapeadorFila<T> mapeador,
            ExtractorId<T> extractorId,
            ConstructorEntidad<T> constructorEntidad
    ) {
        JPanel panelPrincipal = new JPanel(new BorderLayout(8, 8));
        RestauranteFormularioPanel formulario = new RestauranteFormularioPanel(nombreEntidad, columnas);
        RestauranteTabla<T> tablaEntidad = new RestauranteTabla<>(columnas, lista, mapeador::mapear);
        JTable tabla = tablaEntidad.getTabla();
        DefaultTableModel modelo = tablaEntidad.getModelo();

        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int filaVista = tabla.getSelectedRow();
                if (filaVista >= 0) {
                    int filaModelo = tabla.convertRowIndexToModel(filaVista);
                    for (int col = 0; col < columnas.length; col++) {
                        formulario.setValor(columnas[col], modelo.getValueAt(filaModelo, col));
                    }
                }
            }
        });

        formulario.getBtnConsultar().addActionListener(e -> {
            String idBuscado = formulario.getValor(columnas[0]).trim();
            if (idBuscado.isEmpty()) {
                JOptionPane.showMessageDialog(panelPrincipal, "Ingrese el " + columnas[0] + " para consultar.");
                return;
            }
            for (int i = 0; i < lista.size(); i++) {
                T item = lista.get(i);
                if (idBuscado.equalsIgnoreCase(extractorId.getId(item))) {
                    Object[] datosFila = mapeador.mapear(item);
                    for (int col = 0; col < columnas.length; col++) {
                        formulario.setValor(columnas[col], datosFila[col]);
                    }
                    int filaVista = tabla.convertRowIndexToView(i);
                    if (filaVista >= 0) {
                        tabla.setRowSelectionInterval(filaVista, filaVista);
                    }
                    return;
                }
            }
            JOptionPane.showMessageDialog(panelPrincipal, "No se encontró " + nombreEntidad + " con " + columnas[0] + ": " + idBuscado);
        });

        formulario.getBtnGrabar().addActionListener(e -> {
            String idTexto = formulario.getValor(columnas[0]).trim();
            if (idTexto.isEmpty()) {
                JOptionPane.showMessageDialog(panelPrincipal, "El campo " + columnas[0] + " es obligatorio.");
                return;
            }

            int indiceExistente = -1;
            T anterior = null;
            for (int i = 0; i < lista.size(); i++) {
                T actual = lista.get(i);
                if (idTexto.equalsIgnoreCase(extractorId.getId(actual))) {
                    indiceExistente = i;
                    anterior = actual;
                    break;
                }
            }

            T entidad = constructorEntidad.construir(anterior, formulario);

            try {
                boolean existeEnBD = false;
                if (repositorio != null && repositorio.soportaEscritura()) {
                    int idNum = Integer.parseInt(idTexto);
                    existeEnBD = existeEnBD(nombreEntidad, idNum);
                    if (indiceExistente >= 0 || existeEnBD) {
                        actualizarEnBD(nombreEntidad, entidad);
                    } else {
                        insertarEnBD(nombreEntidad, entidad);
                    }
                }

                if (indiceExistente >= 0) {
                    lista.set(indiceExistente, entidad);
                    JOptionPane.showMessageDialog(panelPrincipal, nombreEntidad + " actualizado.");
                } else {
                    lista.add(entidad);
                    JOptionPane.showMessageDialog(panelPrincipal, nombreEntidad + " grabado.");
                }

                tablaEntidad.actualizarDatos(lista);
                actualizarResumenGlobal();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(panelPrincipal, "El ID debe ser numérico.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (RuntimeException ex) {
                JOptionPane.showMessageDialog(panelPrincipal, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        formulario.getBtnBorrar().addActionListener(e -> {
            String idTexto = formulario.getValor(columnas[0]).trim();
            if (idTexto.isEmpty()) {
                JOptionPane.showMessageDialog(panelPrincipal, "Indique el " + columnas[0] + " a borrar.");
                return;
            }

            try {
                if (repositorio != null && repositorio.soportaEscritura()) {
                    int idNum = Integer.parseInt(idTexto);
                    eliminarEnBD(nombreEntidad, idNum);
                }

                boolean eliminado = lista.removeIf(item -> idTexto.equalsIgnoreCase(extractorId.getId(item)));
                if (eliminado) {
                    tablaEntidad.actualizarDatos(lista);
                    formulario.limpiarCampos();
                    actualizarResumenGlobal();
                    JOptionPane.showMessageDialog(panelPrincipal, nombreEntidad + " eliminado.");
                } else {
                    JOptionPane.showMessageDialog(panelPrincipal, "No se encontró ningún registro con " + columnas[0] + ": " + idTexto);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(panelPrincipal, "El ID debe ser numérico.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (RuntimeException ex) {
                JOptionPane.showMessageDialog(panelPrincipal, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        panelPrincipal.add(formulario.getPanel(), BorderLayout.WEST);
        panelPrincipal.add(tablaEntidad.getPanel(), BorderLayout.CENTER);
        return panelPrincipal;
    }

    private boolean existeEnBD(String entidad, int id) {
        return switch (entidad) {
            case "Cliente" -> repositorio.existeCliente(id);
            case "Empleado" -> repositorio.existeEmpleado(id);
            case "Mesa" -> repositorio.existeMesa(id);
            case "Producto" -> repositorio.existeProducto(id);
            case "Pedido" -> repositorio.existePedido(id);
            case "Cocina" -> repositorio.existeCocina(id);
            case "Comanda" -> repositorio.existeComanda(id);
            case "Detalle Comanda" -> repositorio.existeDetalleComanda(id);
            case "Reserva" -> repositorio.existeReserva(id);
            default -> false;
        };
    }

    private void insertarEnBD(String entidad, Object obj) {
        switch (entidad) {
            case "Cliente" -> repositorio.insertarCliente((Cliente) obj);
            case "Empleado" -> repositorio.insertarEmpleado((Empleado) obj);
            case "Mesa" -> repositorio.insertarMesa((Mesa) obj);
            case "Producto" -> repositorio.insertarProducto((Producto) obj);
            case "Pedido" -> repositorio.insertarPedido((Pedido) obj);
            case "Cocina" -> repositorio.insertarCocina((Cocina) obj);
            case "Comanda" -> repositorio.insertarComanda((Comanda) obj);
            case "Detalle Comanda" -> repositorio.insertarDetalleComanda((DetalleComanda) obj);
            case "Reserva" -> repositorio.insertarReserva((Reserva) obj);
            default -> { }
        }
    }

    private void actualizarEnBD(String entidad, Object obj) {
        switch (entidad) {
            case "Cliente" -> repositorio.actualizarCliente((Cliente) obj);
            case "Empleado" -> repositorio.actualizarEmpleado((Empleado) obj);
            case "Mesa" -> repositorio.actualizarMesa((Mesa) obj);
            case "Producto" -> repositorio.actualizarProducto((Producto) obj);
            case "Pedido" -> repositorio.actualizarPedido((Pedido) obj);
            case "Cocina" -> repositorio.actualizarCocina((Cocina) obj);
            case "Comanda" -> repositorio.actualizarComanda((Comanda) obj);
            case "Detalle Comanda" -> repositorio.actualizarDetalleComanda((DetalleComanda) obj);
            case "Reserva" -> repositorio.actualizarReserva((Reserva) obj);
            default -> { }
        }
    }

    private void eliminarEnBD(String entidad, int id) {
        switch (entidad) {
            case "Cliente" -> repositorio.eliminarCliente(id);
            case "Empleado" -> repositorio.eliminarEmpleado(id);
            case "Mesa" -> repositorio.eliminarMesa(id);
            case "Producto" -> repositorio.eliminarProducto(id);
            case "Pedido" -> repositorio.eliminarPedido(id);
            case "Cocina" -> repositorio.eliminarCocina(id);
            case "Comanda" -> repositorio.eliminarComanda(id);
            case "Detalle Comanda" -> repositorio.eliminarDetalleComanda(id);
            case "Reserva" -> repositorio.eliminarReserva(id);
            default -> { }
        }
    }

    private void actualizarResumenGlobal() {
        if (etiquetaResumen != null && sistemaActual != null) {
            etiquetaResumen.setText(construirResumen(sistemaActual));
        }
    }

    private String construirResumen(SistemaRestaurante sistema) {
        return "Empleados: " + sistema.getEmpleados().size()
                + " | Mesas: " + sistema.getMesas().size()
                + " | Clientes: " + sistema.getClientes().size()
                + " | Productos: " + sistema.getProductos().size()
                + " | Pedidos: " + sistema.getPedidos().size()
                + " | Cocinas: " + sistema.getCocinas().size()
                + " | Comandas: " + sistema.getComandas().size()
                + " | Detalles: " + sistema.getDetallesComanda().size()
                + " | Reservas: " + sistema.getReservas().size();
    }

    // --- Mappers y constructores ---
    private Object[] filaEmpleado(Empleado e) { return new Object[]{e.getId(), e.getNombres(), e.getApellidos(), e.getTelefono(), e.getCargo(), e.getUsuario(), e.getEstado()}; }
    private String idEmpleado(Empleado e) { return String.valueOf(e.getId()); }
    private Empleado construirEmpleado(Empleado anterior, RestauranteFormularioPanel f) {
        int idBase = anterior != null ? anterior.getId() : 0;
        return new Empleado(parseIntSeguro(f.getValor("ID"), idBase), f.getValor("Nombres"), f.getValor("Apellidos"),
                f.getValor("Teléfono"), f.getValor("Cargo"), f.getValor("Usuario"), f.getValor("Estado"));
    }

    private Object[] filaMesa(Mesa m) { return new Object[]{m.getId(), m.getNumero(), m.getCapacidad(), m.getUbicacion(), m.getEstado()}; }
    private String idMesa(Mesa m) { return String.valueOf(m.getId()); }
    private Mesa construirMesa(Mesa anterior, RestauranteFormularioPanel f) {
        int idBase = anterior != null ? anterior.getId() : 0;
        int numBase = anterior != null ? anterior.getNumero() : 0;
        int capBase = anterior != null ? anterior.getCapacidad() : 0;
        return new Mesa(parseIntSeguro(f.getValor("ID"), idBase), parseIntSeguro(f.getValor("Número"), numBase),
                parseIntSeguro(f.getValor("Capacidad"), capBase), f.getValor("Ubicación"), f.getValor("Estado"));
    }

    private Object[] filaCliente(Cliente c) { return new Object[]{c.getId(), c.getNombres(), c.getApellidos(), c.getTelefono(), c.getCorreo()}; }
    private String idCliente(Cliente c) { return String.valueOf(c.getId()); }
    private Cliente construirCliente(Cliente anterior, RestauranteFormularioPanel f) {
        int idBase = anterior != null ? anterior.getId() : 0;
        return new Cliente(parseIntSeguro(f.getValor("ID"), idBase), f.getValor("Nombres"), f.getValor("Apellidos"),
                f.getValor("Teléfono"), f.getValor("Correo"));
    }

    private Object[] filaProducto(Producto p) { return new Object[]{p.getId(), p.getNombre(), p.getDescripcion(), p.getCategoria(), p.isDisponible()}; }
    private String idProducto(Producto p) { return String.valueOf(p.getId()); }
    private Producto construirProducto(Producto anterior, RestauranteFormularioPanel f) {
        int idBase = anterior != null ? anterior.getId() : 0;
        return new Producto(parseIntSeguro(f.getValor("ID"), idBase), f.getValor("Nombre"), f.getValor("Descripción"),
                f.getValor("Categoría"), Boolean.parseBoolean(f.getValor("Disponible")));
    }

    private Object[] filaPedido(Pedido pe) { return new Object[]{pe.getId(), pe.getClienteId(), pe.getEmpleadoId(), pe.getMesaId(), pe.getFechaHora(), pe.getEstado()}; }
    private String idPedido(Pedido pe) { return String.valueOf(pe.getId()); }
    private Pedido construirPedido(Pedido anterior, RestauranteFormularioPanel f) {
        int idBase = anterior != null ? anterior.getId() : 0;
        int cliBase = anterior != null ? anterior.getClienteId() : 0;
        int empBase = anterior != null ? anterior.getEmpleadoId() : 0;
        int mesaBase = anterior != null ? anterior.getMesaId() : 0;
        LocalDateTime fechaBase = anterior != null ? anterior.getFechaHora() : LocalDateTime.now();
        return new Pedido(parseIntSeguro(f.getValor("ID"), idBase), parseIntSeguro(f.getValor("Cliente ID"), cliBase),
                parseIntSeguro(f.getValor("Empleado ID"), empBase), parseIntSeguro(f.getValor("Mesa ID"), mesaBase),
                parseFechaSeguro(f.getValor("Fecha/Hora"), fechaBase), f.getValor("Estado"));
    }

    private Object[] filaCocina(Cocina co) { return new Object[]{co.getId(), co.getNombre(), co.getDescripcion(), co.getEstado()}; }
    private String idCocina(Cocina co) { return String.valueOf(co.getId()); }
    private Cocina construirCocina(Cocina anterior, RestauranteFormularioPanel f) {
        int idBase = anterior != null ? anterior.getId() : 0;
        return new Cocina(parseIntSeguro(f.getValor("ID"), idBase), f.getValor("Nombre"), f.getValor("Descripción"), f.getValor("Estado"));
    }

    private Object[] filaComanda(Comanda cm) { return new Object[]{cm.getId(), cm.getPedidoId(), cm.getCocinaId(), cm.getFechaHora(), cm.getEstado(), cm.getObservacion()}; }
    private String idComanda(Comanda cm) { return String.valueOf(cm.getId()); }
    private Comanda construirComanda(Comanda anterior, RestauranteFormularioPanel f) {
        int idBase = anterior != null ? anterior.getId() : 0;
        int pedBase = anterior != null ? anterior.getPedidoId() : 0;
        int cocBase = anterior != null ? anterior.getCocinaId() : 0;
        LocalDateTime fechaBase = anterior != null ? anterior.getFechaHora() : LocalDateTime.now();
        return new Comanda(parseIntSeguro(f.getValor("ID"), idBase), parseIntSeguro(f.getValor("Pedido ID"), pedBase),
                parseIntSeguro(f.getValor("Cocina ID"), cocBase), parseFechaSeguro(f.getValor("Fecha/Hora"), fechaBase),
                f.getValor("Estado"), f.getValor("Observación"));
    }

    private Object[] filaDetalleComanda(DetalleComanda dc) { return new Object[]{dc.getId(), dc.getComandaId(), dc.getProductoId(), dc.getCantidad(), dc.getNota()}; }
    private String idDetalleComanda(DetalleComanda 	dc) { return String.valueOf(dc.getId()); }
    private DetalleComanda construirDetalleComanda(DetalleComanda anterior, RestauranteFormularioPanel f) {
        int idBase = anterior != null ? anterior.getId() : 0;
        int comBase = anterior != null ? anterior.getComandaId() : 0;
        int prodBase = anterior != null ? anterior.getProductoId() : 0;
        int cantBase = anterior != null ? anterior.getCantidad() : 0;
        return new DetalleComanda(parseIntSeguro(f.getValor("ID"), idBase), parseIntSeguro(f.getValor("Comanda ID"), comBase),
                parseIntSeguro(f.getValor("Producto ID"), prodBase), parseIntSeguro(f.getValor("Cantidad"), cantBase), f.getValor("Nota"));
    }

    private Object[] filaReserva(Reserva r) { return new Object[]{r.getId(), r.getClienteId(), r.getMesaId(), r.getFechaHora(), r.getNumPersonas(), r.getEstado(), r.getObservacion()}; }
    private String idReserva(Reserva r) { return String.valueOf(r.getId()); }
    private Reserva construirReserva(Reserva anterior, RestauranteFormularioPanel f) {
        int idBase = anterior != null ? anterior.getId() : 0;
        int cliBase = anterior != null ? anterior.getClienteId() : 0;
        int mesaBase = anterior != null ? anterior.getMesaId() : 0;
        LocalDateTime fechaBase = anterior != null ? anterior.getFechaHora() : LocalDateTime.now();
        int persBase = anterior != null ? anterior.getNumPersonas() : 0;
        return new Reserva(parseIntSeguro(f.getValor("ID"), idBase), parseIntSeguro(f.getValor("Cliente ID"), cliBase),
                parseIntSeguro(f.getValor("Mesa ID"), mesaBase), parseFechaSeguro(f.getValor("Fecha/Hora"), fechaBase),
                parseIntSeguro(f.getValor("Personas"), persBase), f.getValor("Estado"), f.getValor("Observación"));
    }

    private int parseIntSeguro(String texto, int porDefecto) {
        try { return Integer.parseInt(texto.trim()); } catch (NumberFormatException ex) { return porDefecto; }
    }

    private LocalDateTime parseFechaSeguro(String texto, LocalDateTime porDefecto) {
        if (texto == null || texto.isBlank()) return porDefecto;
        try { return LocalDateTime.parse(texto.trim()); } catch (DateTimeParseException ex) { return porDefecto; }
    }
}