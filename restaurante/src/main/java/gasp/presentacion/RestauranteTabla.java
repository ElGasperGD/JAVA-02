package gasp.presentacion;

import java.util.List;
import java.util.function.Function;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class RestauranteTabla<T> {

    private final String[] columnas;
    private final Function<T, Object[]> mapeadorFila;
    private final DefaultTableModel modelo;
    private final JTable tabla;
    private final JScrollPane panel;

    public RestauranteTabla(String[] columnas, List<T> lista, Function<T, Object[]> mapeadorFila) {
        this.columnas = columnas;
        this.mapeadorFila = mapeadorFila;
        this.modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        this.tabla = new JTable(modelo);
        this.tabla.setAutoCreateRowSorter(true);
        this.panel = new JScrollPane(tabla);

        actualizarDatos(lista);
    }

    public void actualizarDatos(List<T> lista) {
        modelo.setRowCount(0);
        if (lista == null) {
            return;
        }
        for (T item : lista) {
            modelo.addRow(mapeadorFila.apply(item));
        }
    }

    public String[] getColumnas() {
        return columnas;
    }

    public DefaultTableModel getModelo() {
        return modelo;
    }

    public JTable getTabla() {
        return tabla;
    }

    public JScrollPane getPanel() {
        return panel;
    }
}