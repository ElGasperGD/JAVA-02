public class Medicina {

    // Definición de atributos
    private String codigo;
    private String medicina;
    private String laboratorio;
    private int cantidad;
    private double precio;

    // Constructor
    public Medicina(String codigo, String medicina, String laboratorio, int cantidad, double precio) {
        this.codigo = codigo;
        this.medicina = medicina;
        this.laboratorio = laboratorio;
	this.cantidad = cantidad;
	this.precio = precio;
    }

    // Métodos getter
    public String getCodigo() {
        return this.codigo;
    }

    public String getMedicina() {
        return this.medicina;
    }

    public String getLaboratorio() {
        return this.laboratorio;
    }

    public int getCantidad() {
        return this.cantidad;
    }

   public Double getPrecio() {
        return this.precio;
    }

}