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
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

public class RestauranteRepositorioBD implements RestauranteRepositorio {

    private final String DB_Database;
    private final String DB_User;
    private final String DB_Password;

    @FunctionalInterface
    private interface FilaMapper<T> {
        T map(ResultSet cursor) throws SQLException;
    }

    @FunctionalInterface
    private interface Binder {
        void bind(PreparedStatement ps) throws SQLException;
    }

    public RestauranteRepositorioBD(String DB_Database, String DB_User, String DB_Password) {
        this.DB_Database = normalizarUrlMySQL(DB_Database);
        this.DB_User = DB_User == null ? "" : DB_User.trim();
        this.DB_Password = DB_Password == null ? "" : DB_Password;
    }

    @Override
    public boolean soportaEscritura() {
        return true;
    }

    @Override
    public SistemaRestaurante getSistema() {
        if (DB_Database.isBlank()) {
            throw new IllegalStateException("La URL de conexión JDBC (DB_Database) está vacía.");
        }

        SistemaRestaurante sistema = new SistemaRestaurante();
        try (Connection conn = abrirConexion()) {
            cargarEmpleados(conn, sistema);
            cargarMesas(conn, sistema);
            cargarClientes(conn, sistema);
            cargarProductos(conn, sistema);
            cargarPedidos(conn, sistema);
            cargarCocinas(conn, sistema);
            cargarComandas(conn, sistema);
            cargarDetallesComanda(conn, sistema);
            cargarReservas(conn, sistema);
            return sistema;
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("No se encontró el driver JDBC de MySQL (com.mysql.cj.jdbc.Driver).", e);
        } catch (SQLException e) {
            throw new RuntimeException("Error al consultar la base de datos MySQL (" + DB_Database + "): " + e.getMessage(), e);
        }
    }

    // --- Helpers genéricos JDBC ---

    private Connection abrirConexion() throws SQLException, ClassNotFoundException {
        if (DB_Database.isBlank()) {
            throw new IllegalStateException("La URL de conexión JDBC (DB_Database) está vacía.");
        }
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(DB_Database, DB_User, DB_Password);
    }

    private boolean existePorId(String tabla, int id) {
        String sql = "SELECT 1 FROM " + tabla + " WHERE id = ? LIMIT 1";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (Exception e) {
            throw new RuntimeException("Error al verificar si existe registro en " + tabla + " con ID " + id, e);
        }
    }

    private int ejecutarEscritura(String sql, Binder binder, String mensajeError) {
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            binder.bind(ps);
            return ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(mensajeError + ": " + e.getMessage(), e);
        }
    }

    private void ejecutarUpdateObligatorio(String sql, Binder binder, String tabla, int id, String accion) {
        int filas = ejecutarEscritura(sql, binder, "Error al " + accion + " en " + tabla);
        if (filas == 0) {
            throw new IllegalStateException("No existe registro en " + tabla + " con ID " + id + " para " + accion + ".");
        }
    }

    // --- Clientes ---

    @Override public boolean existeCliente(int id) { return existePorId("clientes", id); }

    @Override
    public void insertarCliente(Cliente c) {
        ejecutarEscritura(
                "INSERT INTO clientes (id, nombres, apellidos, telefono, correo) VALUES (?, ?, ?, ?, ?)",
                ps -> {
                    ps.setInt(1, c.getId());
                    ps.setString(2, c.getNombres());
                    ps.setString(3, c.getApellidos());
                    ps.setString(4, c.getTelefono());
                    ps.setString(5, c.getCorreo());
                },
                "Error al insertar cliente"
        );
    }

    @Override
    public void actualizarCliente(Cliente c) {
        ejecutarUpdateObligatorio(
                "UPDATE clientes SET nombres = ?, apellidos = ?, telefono = ?, correo = ? WHERE id = ?",
                ps -> {
                    ps.setString(1, c.getNombres());
                    ps.setString(2, c.getApellidos());
                    ps.setString(3, c.getTelefono());
                    ps.setString(4, c.getCorreo());
                    ps.setInt(5, c.getId());
                },
                "clientes", c.getId(), "actualizar"
        );
    }

    @Override
    public void eliminarCliente(int id) {
        ejecutarUpdateObligatorio(
                "DELETE FROM clientes WHERE id = ?",
                ps -> ps.setInt(1, id),
                "clientes", id, "eliminar"
        );
    }

    // --- Empleados ---

    @Override public boolean existeEmpleado(int id) { return existePorId("empleados", id); }

    @Override
    public void insertarEmpleado(Empleado e) {
        ejecutarEscritura(
                "INSERT INTO empleados (id, nombres, apellidos, telefono, cargo, usuario, estado) VALUES (?, ?, ?, ?, ?, ?, ?)",
                ps -> {
                    ps.setInt(1, e.getId());
                    ps.setString(2, e.getNombres());
                    ps.setString(3, e.getApellidos());
                    ps.setString(4, e.getTelefono());
                    ps.setString(5, e.getCargo());
                    ps.setString(6, e.getUsuario());
                    ps.setString(7, e.getEstado());
                },
                "Error al insertar empleado"
        );
    }

    @Override
    public void actualizarEmpleado(Empleado e) {
        ejecutarUpdateObligatorio(
                "UPDATE empleados SET nombres = ?, apellidos = ?, telefono = ?, cargo = ?, usuario = ?, estado = ? WHERE id = ?",
                ps -> {
                    ps.setString(1, e.getNombres());
                    ps.setString(2, e.getApellidos());
                    ps.setString(3, e.getTelefono());
                    ps.setString(4, e.getCargo());
                    ps.setString(5, e.getUsuario());
                    ps.setString(6, e.getEstado());
                    ps.setInt(7, e.getId());
                },
                "empleados", e.getId(), "actualizar"
        );
    }

    @Override
    public void eliminarEmpleado(int id) {
        ejecutarUpdateObligatorio(
                "DELETE FROM empleados WHERE id = ?",
                ps -> ps.setInt(1, id),
                "empleados", id, "eliminar"
        );
    }

    // --- Mesas ---

    @Override public boolean existeMesa(int id) { return existePorId("mesas", id); }

    @Override
    public void insertarMesa(Mesa m) {
        ejecutarEscritura(
                "INSERT INTO mesas (id, numero, capacidad, ubicacion, estado) VALUES (?, ?, ?, ?, ?)",
                ps -> {
                    ps.setInt(1, m.getId());
                    ps.setInt(2, m.getNumero());
                    ps.setInt(3, m.getCapacidad());
                    ps.setString(4, m.getUbicacion());
                    ps.setString(5, m.getEstado());
                },
                "Error al insertar mesa"
        );
    }

    @Override
    public void actualizarMesa(Mesa m) {
        ejecutarUpdateObligatorio(
                "UPDATE mesas SET numero = ?, capacidad = ?, ubicacion = ?, estado = ? WHERE id = ?",
                ps -> {
                    ps.setInt(1, m.getNumero());
                    ps.setInt(2, m.getCapacidad());
                    ps.setString(3, m.getUbicacion());
                    ps.setString(4, m.getEstado());
                    ps.setInt(5, m.getId());
                },
                "mesas", m.getId(), "actualizar"
        );
    }

    @Override
    public void eliminarMesa(int id) {
        ejecutarUpdateObligatorio(
                "DELETE FROM mesas WHERE id = ?",
                ps -> ps.setInt(1, id),
                "mesas", id, "eliminar"
        );
    }

    // --- Productos ---

    @Override public boolean existeProducto(int id) { return existePorId("productos", id); }

    @Override
    public void insertarProducto(Producto p) {
        ejecutarEscritura(
                "INSERT INTO productos (id, nombre, descripcion, categoria, disponible) VALUES (?, ?, ?, ?, ?)",
                ps -> {
                    ps.setInt(1, p.getId());
                    ps.setString(2, p.getNombre());
                    ps.setString(3, p.getDescripcion());
                    ps.setString(4, p.getCategoria());
                    ps.setBoolean(5, p.isDisponible());
                },
                "Error al insertar producto"
        );
    }

    @Override
    public void actualizarProducto(Producto p) {
        ejecutarUpdateObligatorio(
                "UPDATE productos SET nombre = ?, descripcion = ?, categoria = ?, disponible = ? WHERE id = ?",
                ps -> {
                    ps.setString(1, p.getNombre());
                    ps.setString(2, p.getDescripcion());
                    ps.setString(3, p.getCategoria());
                    ps.setBoolean(4, p.isDisponible());
                    ps.setInt(5, p.getId());
                },
                "productos", p.getId(), "actualizar"
        );
    }

    @Override
    public void eliminarProducto(int id) {
        ejecutarUpdateObligatorio(
                "DELETE FROM productos WHERE id = ?",
                ps -> ps.setInt(1, id),
                "productos", id, "eliminar"
        );
    }

    // --- Pedidos ---

    @Override public boolean existePedido(int id) { return existePorId("pedidos", id); }

    @Override
    public void insertarPedido(Pedido p) {
        ejecutarEscritura(
                "INSERT INTO pedidos (id, clienteId, empleadoId, mesaId, fechaHora, estado) VALUES (?, ?, ?, ?, ?, ?)",
                ps -> {
                    ps.setInt(1, p.getId());
                    ps.setInt(2, p.getClienteId());
                    ps.setInt(3, p.getEmpleadoId());
                    ps.setInt(4, p.getMesaId());
                    ps.setTimestamp(5, toTimestamp(p.getFechaHora()));
                    ps.setString(6, p.getEstado());
                },
                "Error al insertar pedido"
        );
    }

    @Override
    public void actualizarPedido(Pedido p) {
        ejecutarUpdateObligatorio(
                "UPDATE pedidos SET clienteId = ?, empleadoId = ?, mesaId = ?, fechaHora = ?, estado = ? WHERE id = ?",
                ps -> {
                    ps.setInt(1, p.getClienteId());
                    ps.setInt(2, p.getEmpleadoId());
                    ps.setInt(3, p.getMesaId());
                    ps.setTimestamp(4, toTimestamp(p.getFechaHora()));
                    ps.setString(5, p.getEstado());
                    ps.setInt(6, p.getId());
                },
                "pedidos", p.getId(), "actualizar"
        );
    }

    @Override
    public void eliminarPedido(int id) {
        ejecutarUpdateObligatorio(
                "DELETE FROM pedidos WHERE id = ?",
                ps -> ps.setInt(1, id),
                "pedidos", id, "eliminar"
        );
    }

    // --- Cocinas ---

    @Override public boolean existeCocina(int id) { return existePorId("cocinas", id); }

    @Override
    public void insertarCocina(Cocina c) {
        ejecutarEscritura(
                "INSERT INTO cocinas (id, nombre, descripcion, estado) VALUES (?, ?, ?, ?)",
                ps -> {
                    ps.setInt(1, c.getId());
                    ps.setString(2, c.getNombre());
                    ps.setString(3, c.getDescripcion());
                    ps.setString(4, c.getEstado());
                },
                "Error al insertar cocina"
        );
    }

    @Override
    public void actualizarCocina(Cocina c) {
        ejecutarUpdateObligatorio(
                "UPDATE cocinas SET nombre = ?, descripcion = ?, estado = ? WHERE id = ?",
                ps -> {
                    ps.setString(1, c.getNombre());
                    ps.setString(2, c.getDescripcion());
                    ps.setString(3, c.getEstado());
                    ps.setInt(4, c.getId());
                },
                "cocinas", c.getId(), "actualizar"
        );
    }

    @Override
    public void eliminarCocina(int id) {
        ejecutarUpdateObligatorio(
                "DELETE FROM cocinas WHERE id = ?",
                ps -> ps.setInt(1, id),
                "cocinas", id, "eliminar"
        );
    }

    // --- Comandas ---

    @Override public boolean existeComanda(int id) { return existePorId("comandas", id); }

    @Override
    public void insertarComanda(Comanda c) {
        ejecutarEscritura(
                "INSERT INTO comandas (id, pedidoId, cocinaId, fechaHora, estado, observacion) VALUES (?, ?, ?, ?, ?, ?)",
                ps -> {
                    ps.setInt(1, c.getId());
                    ps.setInt(2, c.getPedidoId());
                    ps.setInt(3, c.getCocinaId());
                    ps.setTimestamp(4, toTimestamp(c.getFechaHora()));
                    ps.setString(5, c.getEstado());
                    ps.setString(6, c.getObservacion());
                },
                "Error al insertar comanda"
        );
    }

    @Override
    public void actualizarComanda(Comanda c) {
        ejecutarUpdateObligatorio(
                "UPDATE comandas SET pedidoId = ?, cocinaId = ?, fechaHora = ?, estado = ?, observacion = ? WHERE id = ?",
                ps -> {
                    ps.setInt(1, c.getPedidoId());
                    ps.setInt(2, c.getCocinaId());
                    ps.setTimestamp(3, toTimestamp(c.getFechaHora()));
                    ps.setString(4, c.getEstado());
                    ps.setString(5, c.getObservacion());
                    ps.setInt(6, c.getId());
                },
                "comandas", c.getId(), "actualizar"
        );
    }

    @Override
    public void eliminarComanda(int id) {
        ejecutarUpdateObligatorio(
                "DELETE FROM comandas WHERE id = ?",
                ps -> ps.setInt(1, id),
                "comandas", id, "eliminar"
        );
    }

    // --- Detalles Comanda ---

    @Override public boolean existeDetalleComanda(int id) { return existePorId("detallesComanda", id); }

    @Override
    public void insertarDetalleComanda(DetalleComanda d) {
        ejecutarEscritura(
                "INSERT INTO detallesComanda (id, comandaId, productoId, cantidad, nota) VALUES (?, ?, ?, ?, ?)",
                ps -> {
                    ps.setInt(1, d.getId());
                    ps.setInt(2, d.getComandaId());
                    ps.setInt(3, d.getProductoId());
                    ps.setInt(4, d.getCantidad());
                    ps.setString(5, d.getNota());
                },
                "Error al insertar detalle de comanda"
        );
    }

    @Override
    public void actualizarDetalleComanda(DetalleComanda d) {
        ejecutarUpdateObligatorio(
                "UPDATE detallesComanda SET comandaId = ?, productoId = ?, cantidad = ?, nota = ? WHERE id = ?",
                ps -> {
                    ps.setInt(1, d.getComandaId());
                    ps.setInt(2, d.getProductoId());
                    ps.setInt(3, d.getCantidad());
                    ps.setString(4, d.getNota());
                    ps.setInt(5, d.getId());
                },
                "detallesComanda", d.getId(), "actualizar"
        );
    }

    @Override
    public void eliminarDetalleComanda(int id) {
        ejecutarUpdateObligatorio(
                "DELETE FROM detallesComanda WHERE id = ?",
                ps -> ps.setInt(1, id),
                "detallesComanda", id, "eliminar"
        );
    }

    // --- Reservas ---

    @Override public boolean existeReserva(int id) { return existePorId("reservas", id); }

    @Override
    public void insertarReserva(Reserva r) {
        ejecutarEscritura(
                "INSERT INTO reservas (id, clienteId, mesaId, fechaHora, numPersonas, estado, observacion) VALUES (?, ?, ?, ?, ?, ?, ?)",
                ps -> {
                    ps.setInt(1, r.getId());
                    ps.setInt(2, r.getClienteId());
                    ps.setInt(3, r.getMesaId());
                    ps.setTimestamp(4, toTimestamp(r.getFechaHora()));
                    ps.setInt(5, r.getNumPersonas());
                    ps.setString(6, r.getEstado());
                    ps.setString(7, r.getObservacion());
                },
                "Error al insertar reserva"
        );
    }

    @Override
    public void actualizarReserva(Reserva r) {
        ejecutarUpdateObligatorio(
                "UPDATE reservas SET clienteId = ?, mesaId = ?, fechaHora = ?, numPersonas = ?, estado = ?, observacion = ? WHERE id = ?",
                ps -> {
                    ps.setInt(1, r.getClienteId());
                    ps.setInt(2, r.getMesaId());
                    ps.setTimestamp(3, toTimestamp(r.getFechaHora()));
                    ps.setInt(4, r.getNumPersonas());
                    ps.setString(5, r.getEstado());
                    ps.setString(6, r.getObservacion());
                    ps.setInt(7, r.getId());
                },
                "reservas", r.getId(), "actualizar"
        );
    }

    @Override
    public void eliminarReserva(int id) {
        ejecutarUpdateObligatorio(
                "DELETE FROM reservas WHERE id = ?",
                ps -> ps.setInt(1, id),
                "reservas", id, "eliminar"
        );
    }

    // --- Carga completa ---

    private String normalizarUrlMySQL(String rawUrl) {
        if (rawUrl == null || rawUrl.isBlank()) {
            return "";
        }
        String limpia = rawUrl.trim();
        return limpia.startsWith("jdbc:mysql://") ? limpia : "jdbc:mysql://" + limpia;
    }

    private <T> void cargarLista(Connection conn, String sql, List<T> destino, FilaMapper<T> mapper) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet puntero = ps.executeQuery()) {
            while (puntero.next()) {
                destino.add(mapper.map(puntero));
            }
        }
    }

    private void cargarEmpleados(Connection conn, SistemaRestaurante sistema) throws SQLException {
        cargarLista(conn, "SELECT id, nombres, apellidos, telefono, cargo, usuario, estado FROM empleados", sistema.getEmpleados(),
                rs -> new Empleado(rs.getInt("id"), nullToEmpty(rs.getString("nombres")), nullToEmpty(rs.getString("apellidos")),
                        nullToEmpty(rs.getString("telefono")), nullToEmpty(rs.getString("cargo")),
                        nullToEmpty(rs.getString("usuario")), nullToEmpty(rs.getString("estado"))));
    }

    private void cargarMesas(Connection conn, SistemaRestaurante sistema) throws SQLException {
        cargarLista(conn, "SELECT id, numero, capacidad, ubicacion, estado FROM mesas", sistema.getMesas(),
                rs -> new Mesa(rs.getInt("id"), rs.getInt("numero"), rs.getInt("capacidad"),
                        nullToEmpty(rs.getString("ubicacion")), nullToEmpty(rs.getString("estado"))));
    }

    private void cargarClientes(Connection conn, SistemaRestaurante sistema) throws SQLException {
        cargarLista(conn, "SELECT id, nombres, apellidos, telefono, correo FROM clientes", sistema.getClientes(),
                rs -> new Cliente(rs.getInt("id"), nullToEmpty(rs.getString("nombres")), nullToEmpty(rs.getString("apellidos")),
                        nullToEmpty(rs.getString("telefono")), nullToEmpty(rs.getString("correo"))));
    }

    private void cargarProductos(Connection conn, SistemaRestaurante sistema) throws SQLException {
        cargarLista(conn, "SELECT id, nombre, descripcion, categoria, disponible FROM productos", sistema.getProductos(),
                rs -> new Producto(rs.getInt("id"), nullToEmpty(rs.getString("nombre")), nullToEmpty(rs.getString("descripcion")),
                        nullToEmpty(rs.getString("categoria")), rs.getBoolean("disponible")));
    }

    private void cargarPedidos(Connection conn, SistemaRestaurante sistema) throws SQLException {
        cargarLista(conn, "SELECT id, clienteId, empleadoId, mesaId, fechaHora, estado FROM pedidos", sistema.getPedidos(),
                rs -> new Pedido(rs.getInt("id"), rs.getInt("clienteId"), rs.getInt("empleadoId"), rs.getInt("mesaId"),
                        toLocalDateTime(rs.getTimestamp("fechaHora")), nullToEmpty(rs.getString("estado"))));
    }

    private void cargarCocinas(Connection conn, SistemaRestaurante sistema) throws SQLException {
        cargarLista(conn, "SELECT id, nombre, descripcion, estado FROM cocinas", sistema.getCocinas(),
                rs -> new Cocina(rs.getInt("id"), nullToEmpty(rs.getString("nombre")),
                        nullToEmpty(rs.getString("descripcion")), nullToEmpty(rs.getString("estado"))));
    }

    private void cargarComandas(Connection conn, SistemaRestaurante sistema) throws SQLException {
        cargarLista(conn, "SELECT id, pedidoId, cocinaId, fechaHora, estado, observacion FROM comandas", sistema.getComandas(),
                rs -> new Comanda(rs.getInt("id"), rs.getInt("pedidoId"), rs.getInt("cocinaId"),
                        toLocalDateTime(rs.getTimestamp("fechaHora")), nullToEmpty(rs.getString("estado")),
                        nullToEmpty(rs.getString("observacion"))));
    }

    private void cargarDetallesComanda(Connection conn, SistemaRestaurante sistema) throws SQLException {
        cargarLista(conn, "SELECT id, comandaId, productoId, cantidad, nota FROM detallesComanda", sistema.getDetallesComanda(),
                rs -> new DetalleComanda(rs.getInt("id"), rs.getInt("comandaId"), rs.getInt("productoId"),
                        rs.getInt("cantidad"), nullToEmpty(rs.getString("nota"))));
    }

    private void cargarReservas(Connection conn, SistemaRestaurante sistema) throws SQLException {
        cargarLista(conn, "SELECT id, clienteId, mesaId, fechaHora, numPersonas, estado, observacion FROM reservas", sistema.getReservas(),
                rs -> new Reserva(rs.getInt("id"), rs.getInt("clienteId"), rs.getInt("mesaId"),
                        toLocalDateTime(rs.getTimestamp("fechaHora")), rs.getInt("numPersonas"),
                        nullToEmpty(rs.getString("estado")), nullToEmpty(rs.getString("observacion"))));
    }

    private LocalDateTime toLocalDateTime(Timestamp ts) {
        return ts != null ? ts.toLocalDateTime() : null;
    }

    private Timestamp toTimestamp(LocalDateTime ldt) {
        return ldt != null ? Timestamp.valueOf(ldt) : null;
    }

    private String nullToEmpty(String valor) {
        return valor != null ? valor : "";
    }
}