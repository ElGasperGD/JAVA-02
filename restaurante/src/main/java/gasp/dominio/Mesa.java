package gasp.dominio;

public class Mesa {
    private int id;
    private int numero;
    private int capacidad;
    private String ubicacion;
    private String estado;

    public Mesa(int id, int numero, int capacidad, String ubicacion, String estado) {
        this.id = id;
        this.numero = numero;
        this.capacidad = capacidad;
        this.ubicacion = ubicacion;
        this.estado = estado;
    }

    public int getId() {
        return this.id;
    }

    public int getNumero() {
        return this.numero;
    }

    public int getCapacidad() {
        return this.capacidad;
    }

    public String getUbicacion() {
        return this.ubicacion;
    }

    public String getEstado() {
        return this.estado;
    }
}