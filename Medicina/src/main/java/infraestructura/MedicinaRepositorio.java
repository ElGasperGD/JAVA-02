package infraestructura;

import java.util.List;
import dominio.Medicina;

public interface MedicinaRepositorio {
    List<Medicina> getAll();
}