package servicio;

import algoritmos.AlgoritmoReemplazo;
import java.util.List;
import modelo.ResultadoSimulacion;
/**
 *
 * @author José Andrés Astudillo Pacheco
 */

/**
 * 
 * ControladorSimulacion: clase RESPONSABILIZADA de ejecutar el ALGORITMO SELECCIONADO 
 * pasándole las referencias y numero de marcos
 */
public class ControladorSimulacion {
    public ResultadoSimulacion ejecutarSimulacion(AlgoritmoReemplazo algoritmoSeleccionado, 
            List<Integer> referencias, int numeroMarcos){
        
        ResultadoSimulacion res = algoritmoSeleccionado.ejecutar(referencias, numeroMarcos);
        return res; //no ejecuta FIFO, OPTIMO ni LRU, delega esa responsabilidad al seleccionado
    }
}
