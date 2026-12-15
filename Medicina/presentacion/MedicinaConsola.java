package presentacion;

import dominio.Medicina;
import java.util.List;

public class MedicinaConsola {

    // ATRIBUTOS

    // CONSTRUCTOR

    // METODOS
    public void show(List<Medicina> lista) {
        int contador = 0;
        for (Medicina medicina : lista) {
            contador++;
            System.out.println(contador + ": - " + medicina.getCodigo() + " | " + medicina.getNombre()
                    + " : " + medicina.getCantidad() + " : " + medicina.getPrecio()
                    + " : " + medicina.getLaboratorio());
        }
    }
}