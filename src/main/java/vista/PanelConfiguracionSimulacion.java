package vista;

import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JPanel;

/**
 *
 * @author José Andrés Astudillo Pacheco
 */
public class PanelConfiguracionSimulacion extends JPanel {
    private PanelCantidadMarcos panelCantidadMarcos;
    private PanelSeleccionAlgoritmo panelSeleccionAlgoritmo;
    private PanelAnalisisBelady panelAnalisisBelady;
    
    public PanelConfiguracionSimulacion(VentanaPrincipal ventanaCreada){
        //modifica el BORDE agregandole un TITULO al PANEL
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createTitledBorder("Configuración de simulación"));
        setFont(new Font("Consolas", Font.BOLD, 18));
        panelCantidadMarcos = new PanelCantidadMarcos();
        panelSeleccionAlgoritmo = new PanelSeleccionAlgoritmo(ventanaCreada, this);
        panelAnalisisBelady = new PanelAnalisisBelady();
        add(panelCantidadMarcos);
        add(panelSeleccionAlgoritmo);
        add(panelAnalisisBelady);
        panelAnalisisBelady.setVisible(false);
    }
    
    public int getNumeroMarcos() {
        return panelCantidadMarcos.getNumeroMarcos();
    }
    public void mostrarPanelAnalisisBelady(){
        panelAnalisisBelady.setVisible(true);
    }

    public void ocultarPanelAnalisisBelady() {
       panelAnalisisBelady.setVisible(false);
    }
}
