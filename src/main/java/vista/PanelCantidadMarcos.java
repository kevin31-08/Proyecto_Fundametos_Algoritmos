package vista;

import java.awt.FlowLayout;
import java.awt.Font;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 *
 * @author José Andrés Astudillo Pacheco
 */
public class PanelCantidadMarcos extends JPanel {
    private JLabel lblCantidadMarcos;
    private JTextField txtNumeroMarcos;
    
    public PanelCantidadMarcos(){
        setLayout(new FlowLayout());
        lblCantidadMarcos = new JLabel("");
        setFont(new Font("Consolas", Font.BOLD, 14));
        txtNumeroMarcos = new JTextField(6);
        add(lblCantidadMarcos);
        add(txtNumeroMarcos);
        setBorder(BorderFactory.createTitledBorder("Configuracion de memoria"));
    }
    
    public int getNumeroMarcos(){
        return Integer.parseInt(txtNumeroMarcos.getText()); //txtNumeroMarcos
        //tiene lo que el usuario ha ESCRITO, asi que se lo convierte de texto
        //a numero con el parseInt
    }
    //public List<Integer> getReferencias(){
        //return referencias; //referencias representa LA LISTA construida MEDIANTE
        //LOS CAMPOS de ENTRADA hecho por kevin
        
}

