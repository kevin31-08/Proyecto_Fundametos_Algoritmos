package vista;

import algoritmos.AlgoritmoFIFO;
import algoritmos.AlgoritmoLRU;
import algoritmos.AlgoritmoOptimo;
import algoritmos.AlgoritmoReemplazo;
import java.awt.FlowLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import servicio.ControladorSimulacion;

/**
 *
 * @author José Andrés Astudillo Pacheco
 */
public class PanelSeleccionAlgoritmo extends JPanel {
    private JButton btnFifo;
    private JButton btnOptimo;
    private JButton btnLRU;
    private AlgoritmoReemplazo algoritmoReemplazo; //algoritmo
    private PanelConfiguracionSimulacion panelConfiguracionSimulacion;
    private VentanaPrincipal ventanaCreada;
    
    //en lugar de crear un new ControladorSimulacion para cada BOTON
    //existe uno solo que se recibe en el constructor
    public PanelSeleccionAlgoritmo(VentanaPrincipal ventanaCreada,
            PanelConfiguracionSimulacion panelConfiguracionSimulacion){
        this.panelConfiguracionSimulacion = panelConfiguracionSimulacion;
        this.ventanaCreada = ventanaCreada;
        setBorder(BorderFactory.createTitledBorder("Algoritmo de Fallo"));
        setLayout(new FlowLayout());
        //creacion de BOTONES
        btnFifo = new JButton("FIFO");
        //nuevo: setToolTipText muestra un MENSAJE al colocar el CURSOR encima
        //de un componente
        btnFifo.setToolTipText("FIFO puede presentar Anomalía de Belady");
        btnOptimo = new JButton("OPT");
        btnLRU = new JButton("LRU");
        add(btnFifo);
        add(btnOptimo);
        add(btnLRU);
        btnFifo.addActionListener(e ->  {
            algoritmoReemplazo = new AlgoritmoFIFO();
            //el boton COMUNICA a la VENTANA que es una CLASE que POSEE
            //TODOS los DATOS de los DEMAS PANELES para la EJECUCION del
            //ALGORITMO, LA VENTANA LLAMA AL CONTROLADOR
            //LA VENTANA posee TODOS LOS DATOS porque es necesario UNIR
            //los panelees DE LAS REFERENCIAS y los PANELES DE LOS MARCOS
            //EN LA VENTANA se unen todos estos
            ventanaCreadaKevin.seleccionarAlgoritmo(algoritmoReemplazo); //referencias, numeroMarcos
            int respuestaAnalisisBelady = JOptionPane.showConfirmDialog(this, 
                    "¿Desea realizar el análisis de la Anomalía de Belady?",
                    "Análisis de Belady", JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE);
            if(respuestaAnalisisBelady == JOptionPane.YES_OPTION){
                panelConfiguracionSimulacion.mostrarPanelAnalisisBelady();
            } else {
                panelConfiguracionSimulacion.ocultarPanelAnalisisBelady();
            }
        });
        btnOptimo.addActionListener(e -> {
            algoritmoReemplazo = new AlgoritmoOptimo();
            panelConfiguracionSimulacion.ocultarPanelAnalisisBelady();
            ventanaCreadaKevin.seleccionarAlgoritmo(algoritmoReemplazo); //referencias, numeroMarcos
        });
        
        btnLRU.addActionListener(e -> {
            algoritmoReemplazo = new AlgoritmoLRU();
            panelConfiguracionSimulacion.ocultarPanelAnalisisBelady();
            ventanaCreadaKevin.seleccionarAlgoritmo(algoritmoReemplazo);
        });
    }
}
