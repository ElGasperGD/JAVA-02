package dominio;

public class Medicina {
    // Definición de atributos
    private String codigo;
    private String nombre;
    private String cantidad;
    private String precio;
    private String laboratorio;

    // Método constructor
    public Medicina(String codigo, String nombre, String cantidad, String precio, String laboratorio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.precio = precio;
        this.laboratorio = laboratorio;
    }

    // Métodos para acceder a los atributos
    public String getCodigo() {
        return this.codigo;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getCantidad() {
        return this.cantidad;
    }

    public String getPrecio() {
        return this.precio;
    }

    public String getLaboratorio() {
        return this.laboratorio;
    }
}