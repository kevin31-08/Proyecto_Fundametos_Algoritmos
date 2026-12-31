
package vista;

import java.awt.FlowLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 *
 * @author Juan
 */
public class PanelAnalisisBelady extends JPanel{
    private JLabel lblDescripcion;
    private JButton btnEjecutarAnalisis;
    
    public PanelAnalisisBelady() {
        setLayout(new FlowLayout());
        setBorder(BorderFactory.createTitledBorder(
        "Análisis de la Anomalía de Belady"));
        btnEjecutarAnalisis = new JButton("Ejecutar análisis");
        add(btnEjecutarAnalisis);
    }
    
}
