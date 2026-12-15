package gasp.dominio;

public class Producto {
    private int id;
    private String nombre;
    private String descripcion;
    private String categoria;
    private boolean disponible;

    public Producto(int id, String nombre, String descripcion, String categoria, boolean disponible) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.disponible = disponible;
    }

    public int getId() {
        return this.id;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getDescripcion() {
        return this.descripcion;
    }

    public String getCategoria() {
        return this.categoria;
    }

    public boolean isDisponible() {
        return this.disponible;
    }
}