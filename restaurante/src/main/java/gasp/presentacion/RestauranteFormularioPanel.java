package gasp.presentacion;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class RestauranteFormularioPanel {

   
    // 1. ATRIBUTOS

    private final JPanel panel;
    private final Map<String, JTextField> campos = new LinkedHashMap<>();
    private final JButton btnConsultar = new JButton("Consultar");
    private final JButton btnGrabar = new JButton("Grabar");
    private final JButton btnBorrar = new JButton("Borrar");


    // 2. CONSTRUCTOR Y ARMADO VISUAL
 
    public RestauranteFormularioPanel(String tituloSeccion, String[] etiquetasCampos) {
        // Contenedor principal con borde de título
        panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createTitledBorder(tituloSeccion));

        // Cuadrícula de etiquetas y campos (0 filas dinámicas, 2 columnas, 5px de separación)
        JPanel gridCampos = new JPanel(new GridLayout(0, 2, 5, 5));
        for (String etiqueta : etiquetasCampos) {
            JLabel lbl = new JLabel(etiqueta + ":");
            JTextField txt = new JTextField(12);
            txt.setMargin(new Insets(3, 5, 3, 5));
            campos.put(etiqueta, txt);
            gridCampos.add(lbl);
            gridCampos.add(txt);
        }

        // Envolvemos gridCampos en NORTH para que conserve su altura natural
        // y no se estire verticalmente al ocupar el centro del panel
        JPanel contenedorCampos = new JPanel(new BorderLayout());
        contenedorCampos.add(gridCampos, BorderLayout.NORTH);

        // Panel inferior con los botones de acción
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 6, 4));
        panelBotones.add(btnConsultar);
        panelBotones.add(btnGrabar);
        panelBotones.add(btnBorrar);

        // Ensamblaje del panel
        panel.add(contenedorCampos, BorderLayout.CENTER);
        panel.add(panelBotones, BorderLayout.SOUTH);
    }


    // 3. LECTURA, ESCRITURA Y LIMPIEZA DE CAMPOS

    public String getValor(String etiqueta) {
        JTextField campo = campos.get(etiqueta);
        return (campo != null) ? campo.getText().trim() : "";
    }

    public void setValor(String etiqueta, Object valor) {
        JTextField campo = campos.get(etiqueta);
        if (campo != null) {
            campo.setText(valor != null ? String.valueOf(valor) : "");
        }
    }

    public void limpiarCampos() {
        for (JTextField campo : campos.values()) {
            campo.setText("");
        }
    }

   
    // 4. GETTERS DE PANEL Y BOTONES

    public JPanel getPanel() {
        return panel;
    }

    public JButton getBtnConsultar() {
        return btnConsultar;
    }

    public JButton getBtnGrabar() {
        return btnGrabar;
    }

    public JButton getBtnBorrar() {
        return btnBorrar;
    }
}