
import javax.swing.JFrame;
import servicio.ControladorSimulacion;
import vista.PanelConfiguracionSimulacion;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Juan
 */
public class VentanaPrincipal extends JFrame {

    private ControladorSimulacion controladorSimulacion;

    private PanelConfiguracionSimulacion panelConfiguracionSimulacion;

    // Otros paneles, por ejemplo, el de referencias.
    private PanelReferencias panelReferencias;

    private AlgoritmoReemplazo algoritmoSeleccionado;

    public VentanaPrincipal() {

        controladorSimulacion = new ControladorSimulacion();

        // Creación de los paneles
        panelConfiguracionSimulacion =
                new PanelConfiguracionSimulacion(this);

        panelReferencias = new PanelReferencias();

        // Aquí se agregan los paneles a la ventana
    }

    public void seleccionarAlgoritmo(AlgoritmoReemplazo algoritmo) {
        algoritmoSeleccionado = algoritmo;
    }
}
