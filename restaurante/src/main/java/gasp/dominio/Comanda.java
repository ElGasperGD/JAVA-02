package gasp.dominio;

import java.time.LocalDateTime;

public class Comanda {
    private int id;
    private int pedidoId;
    private int cocinaId;
    private LocalDateTime fechaHora;
    private String estado;
    private String observacion;

    public Comanda(int id, int pedidoId, int cocinaId, LocalDateTime fechaHora, String estado, String observacion) {
        this.id = id;
        this.pedidoId = pedidoId;
        this.cocinaId = cocinaId;
        this.fechaHora = fechaHora;
        this.estado = estado;
        this.observacion = observacion;
    }

    public int getId() {
        return this.id;
    }

    public int getPedidoId() {
        return this.pedidoId;
    }

    public int getCocinaId() {
        return this.cocinaId;
    }

    public LocalDateTime getFechaHora() {
        return this.fechaHora;
    }

    public String getEstado() {
        return this.estado;
    }

    public String getObservacion() {
        return this.observacion;
    }
}