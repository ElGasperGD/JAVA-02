package gasp.dominio;

import java.time.LocalDateTime;

public class Pedido {
    private int id;
    private int clienteId;
    private int empleadoId;
    private int mesaId;
    private LocalDateTime fechaHora;
    private String estado;

    public Pedido(int id, int clienteId, int empleadoId, int mesaId, LocalDateTime fechaHora, String estado) {
        this.id = id;
        this.clienteId = clienteId;
        this.empleadoId = empleadoId;
        this.mesaId = mesaId;
        this.fechaHora = fechaHora;
        this.estado = estado;
    }

    public int getId() {
        return this.id;
    }

    public int getClienteId() {
        return this.clienteId;
    }

    public int getEmpleadoId() {
        return this.empleadoId;
    }

    public int getMesaId() {
        return this.mesaId;
    }

    public LocalDateTime getFechaHora() {
        return this.fechaHora;
    }

    public String getEstado() {
        return this.estado;
    }
}