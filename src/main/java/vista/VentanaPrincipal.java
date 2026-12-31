package vista;

import javax.swing.JFrame;

/**
 *
 * @author José Andrés Astudillo Pacheco
 */

public class VentanaPrincipal extends JFrame {
    private PanelConfiguracionSimulacion panelConfiguracionSimulacion;
    public VentanaPrincipal(){
        panelConfiguracionSimulacion = new PanelConfiguracionSimulacion(this);
    }
}
