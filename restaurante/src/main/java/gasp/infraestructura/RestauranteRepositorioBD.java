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

    public RestauranteRepositorioBD(String DB_Database, String DB_User, String DB_Password) {
        this.DB_Database = normalizarUrlMySQL(DB_Database);
        this.DB_User = DB_User == null ? "" : DB_User.trim();
        this.DB_Password = DB_Password == null ? "" : DB_Password;
    }

    @Override
    public SistemaRestaurante getSistema() {
        if (DB_Database.isBlank()) {
            throw new IllegalStateException("La URL de conexión JDBC (DB_Database) está vacía.");
        }

        SistemaRestaurante sistema = new SistemaRestaurante();
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(DB_Database, DB_User, DB_Password)) {
                cargarEmpleados(conn, sistema);
                cargarMesas(conn, sistema);
                cargarClientes(conn, sistema);
                cargarProductos(conn, sistema);
                cargarPedidos(conn, sistema);
                cargarCocinas(conn, sistema);
                cargarComandas(conn, sistema);
                cargarDetallesComanda(conn, sistema);
                cargarReservas(conn, sistema);
            }
            return sistema;
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("No se encontró el driver JDBC de MySQL (com.mysql.cj.jdbc.Driver).", e);
        } catch (SQLException e) {
            String mensaje = "Error al consultar la base de datos MySQL (" + DB_Database + "): " + e.getMessage();
            throw new RuntimeException(mensaje, e);
        }
    }

    private String normalizarUrlMySQL(String rawUrl) {
        if (rawUrl == null || rawUrl.isBlank()) {
            return "";
        }
        String limpia = rawUrl.trim();
        return limpia.startsWith("jdbc:mysql://") ? limpia : "jdbc:mysql://" + limpia;
    }

    private <T> void cargarLista(
            Connection conn,
            String sql,
            List<T> destino,
            FilaMapper<T> mapper
    ) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet puntero = ps.executeQuery()) {
            while (puntero.next()) {
                destino.add(mapper.map(puntero));
            }
        }
    }

    private void cargarEmpleados(Connection conn, SistemaRestaurante sistema) throws SQLException {
        String sql = "SELECT id, nombres, apellidos, telefono, cargo, usuario, estado FROM empleados";
        cargarLista(conn, sql, sistema.getEmpleados(), rs -> new Empleado(
            rs.getInt("id"),
            nullToEmpty(rs.getString("nombres")),
            nullToEmpty(rs.getString("apellidos")),
            nullToEmpty(rs.getString("telefono")),
            nullToEmpty(rs.getString("cargo")),
            nullToEmpty(rs.getString("usuario")),
            nullToEmpty(rs.getString("estado"))
        ));
    }

    private void cargarMesas(Connection conn, SistemaRestaurante sistema) throws SQLException {
        String sql = "SELECT id, numero, capacidad, ubicacion, estado FROM mesas";
        cargarLista(conn, sql, sistema.getMesas(), rs -> new Mesa(
            rs.getInt("id"),
            rs.getInt("numero"),
            rs.getInt("capacidad"),
            nullToEmpty(rs.getString("ubicacion")),
            nullToEmpty(rs.getString("estado"))
        ));
    }

    private void cargarClientes(Connection conn, SistemaRestaurante sistema) throws SQLException {
        String sql = "SELECT id, nombres, apellidos, telefono, correo FROM clientes";
        cargarLista(conn, sql, sistema.getClientes(), rs -> new Cliente(
            rs.getInt("id"),
            nullToEmpty(rs.getString("nombres")),
            nullToEmpty(rs.getString("apellidos")),
            nullToEmpty(rs.getString("telefono")),
            nullToEmpty(rs.getString("correo"))
        ));
    }

    private void cargarProductos(Connection conn, SistemaRestaurante sistema) throws SQLException {
        String sql = "SELECT id, nombre, descripcion, categoria, disponible FROM productos";
        cargarLista(conn, sql, sistema.getProductos(), rs -> new Producto(
            rs.getInt("id"),
            nullToEmpty(rs.getString("nombre")),
            nullToEmpty(rs.getString("descripcion")),
            nullToEmpty(rs.getString("categoria")),
            rs.getBoolean("disponible")
        ));
    }

    private void cargarPedidos(Connection conn, SistemaRestaurante sistema) throws SQLException {
        String sql = "SELECT id, clienteId, empleadoId, mesaId, fechaHora, estado FROM pedidos";
        cargarLista(conn, sql, sistema.getPedidos(), rs -> new Pedido(
            rs.getInt("id"),
            rs.getInt("clienteId"),
            rs.getInt("empleadoId"),
            rs.getInt("mesaId"),
            toLocalDateTime(rs.getTimestamp("fechaHora")),
            nullToEmpty(rs.getString("estado"))
        ));
    }

    private void cargarCocinas(Connection conn, SistemaRestaurante sistema) throws SQLException {
        String sql = "SELECT id, nombre, descripcion, estado FROM cocinas";
        cargarLista(conn, sql, sistema.getCocinas(), rs -> new Cocina(
            rs.getInt("id"),
            nullToEmpty(rs.getString("nombre")),
            nullToEmpty(rs.getString("descripcion")),
            nullToEmpty(rs.getString("estado"))
        ));
    }

    private void cargarComandas(Connection conn, SistemaRestaurante sistema) throws SQLException {
        String sql = "SELECT id, pedidoId, cocinaId, fechaHora, estado, observacion FROM comandas";
        cargarLista(conn, sql, sistema.getComandas(), rs -> new Comanda(
            rs.getInt("id"),
            rs.getInt("pedidoId"),
            rs.getInt("cocinaId"),
            toLocalDateTime(rs.getTimestamp("fechaHora")),
            nullToEmpty(rs.getString("estado")),
            nullToEmpty(rs.getString("observacion"))
        ));
    }

    private void cargarDetallesComanda(Connection conn, SistemaRestaurante sistema) throws SQLException {
        String sql = "SELECT id, comandaId, productoId, cantidad, nota FROM detallesComanda";
        cargarLista(conn, sql, sistema.getDetallesComanda(), rs -> new DetalleComanda(
            rs.getInt("id"),
            rs.getInt("comandaId"),
            rs.getInt("productoId"),
            rs.getInt("cantidad"),
            nullToEmpty(rs.getString("nota"))
        ));
    }

    private void cargarReservas(Connection conn, SistemaRestaurante sistema) throws SQLException {
        String sql = "SELECT id, clienteId, mesaId, fechaHora, numPersonas, estado, observacion FROM reservas";
        cargarLista(conn, sql, sistema.getReservas(), rs -> new Reserva(
            rs.getInt("id"),
            rs.getInt("clienteId"),
            rs.getInt("mesaId"),
            toLocalDateTime(rs.getTimestamp("fechaHora")),
            rs.getInt("numPersonas"),
            nullToEmpty(rs.getString("estado")),
            nullToEmpty(rs.getString("observacion"))
        ));
    }

    private LocalDateTime toLocalDateTime(Timestamp ts) {
        return ts != null ? ts.toLocalDateTime() : null;
    }

    private String nullToEmpty(String valor) {
        return valor != null ? valor : "";
    }
}