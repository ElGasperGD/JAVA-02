package gasp.dominio;

public class Empleado {
    private int id;
    private String nombres;
    private String apellidos;
    private String telefono;
    private String cargo;
    private String usuario;
    private String estado;

    public Empleado(int id, String nombres, String apellidos, String telefono, String cargo, String usuario, String estado) {
        this.id = id;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.telefono = telefono;
        this.cargo = cargo;
        this.usuario = usuario;
        this.estado = estado;
    }

    public int getId() {
        return this.id;
    }

    public String getNombres() {
        return this.nombres;
    }

    public String getApellidos() {
        return this.apellidos;
    }

    public String getTelefono() {
        return this.telefono;
    }

    public String getCargo() {
        return this.cargo;
    }

    public String getUsuario() {
        return this.usuario;
    }

    public String getEstado() {
        return this.estado;
    }
}