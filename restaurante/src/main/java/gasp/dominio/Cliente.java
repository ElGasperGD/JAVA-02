package gasp.dominio;

public class Cliente {
    private int id;
    private String nombres;
    private String apellidos;
    private String telefono;
    private String correo;

    public Cliente(int id, String nombres, String apellidos, String telefono, String correo) {
        this.id = id;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.telefono = telefono;
        this.correo = correo;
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

    public String getCorreo() {
        return this.correo;
    }
}