package gasp.dominio;

public class DetalleComanda {
    private int id;
    private int comandaId;
    private int productoId;
    private int cantidad;
    private String nota;

    public DetalleComanda(int id, int comandaId, int productoId, int cantidad, String nota) {
        this.id = id;
        this.comandaId = comandaId;
        this.productoId = productoId;
        this.cantidad = cantidad;
        this.nota = nota;
    }

    public int getId() {
        return this.id;
    }

    public int getComandaId() {
        return this.comandaId;
    }

    public int getProductoId() {
        return this.productoId;
    }

    public int getCantidad() {
        return this.cantidad;
    }

    public String getNota() {
        return this.nota;
    }
}