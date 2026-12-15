package gasp.dominio;

import java.time.LocalDateTime;

public class Reserva {
    private int id;
    private int clienteId;
    private int mesaId;
    private LocalDateTime fechaHora;
    private int numPersonas;
    private String estado;
    private String observacion;

    public Reserva(int id, int clienteId, int mesaId, LocalDateTime fechaHora, int numPersonas, String estado, String observacion) {
        this.id = id;
        this.clienteId = clienteId;
        this.mesaId = mesaId;
        this.fechaHora = fechaHora;
        this.numPersonas = numPersonas;
        this.estado = estado;
        this.observacion = observacion;
    }

    public int getId() {
        return this.id;
    }

    public int getClienteId() {
        return this.clienteId;
    }

    public int getMesaId() {
        return this.mesaId;
    }

    public LocalDateTime getFechaHora() {
        return this.fechaHora;
    }

    public int getNumPersonas() {
        return this.numPersonas;
    }

    public String getEstado() {
        return this.estado;
    }

    public String getObservacion() {
        return this.observacion;
    }
}