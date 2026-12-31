package algoritmos;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import modelo.ResultadoSimulacion;
import java.util.List;
import java.util.Queue;
import modelo.AcontecimientoSimulacion;
import modelo.TipoAcontecimiento;
import modelo.TipoAlgoritmo;
/**
 *
 * @author José Andrés Astudillo Pacheco
 */

/**
 * 
 * AlgoritmoOptimo: clase que IMPLEMENTA la INTERFAZ y desarrolla EL ALGORITMO OPTIMO
 */
public class AlgoritmoFIFO implements AlgoritmoReemplazo {
    private Queue<Integer> colaReferencias; //estructura de COLA para las referencias
    private List<Integer> marcosReferencias;
    private int numAciertos;
    private int numFallos;
    private List<AcontecimientoSimulacion> listaAcontecimientos; 
    
    @Override
    public ResultadoSimulacion ejecutar(List<Integer> referencias, int numeroMarcos) {
        colaReferencias = new ArrayDeque<>();
        marcosReferencias = new ArrayList<>(Collections.nCopies(numeroMarcos, null));
        numAciertos = 0;
        numFallos = 0;
        listaAcontecimientos = new ArrayList<>();
        //con esto rempresentamos una lista con [0,0,0] cada una REPRESENTA
        //un marco VACIO
        
        //marcosReferencias = new ArrayList<>(numeroMarcos); //reserva la CAPACIDAD,
        //NO crea los espacios vacios, por lo cual el tamaño de la LISTA será 0
        List<Integer> referenciasListaEnlazada = new LinkedList<>();
        for(int ref : referencias){
            if(marcosReferencias.contains(ref)){
                //acierto: PÁGINA ya está almacenada en un MARCO
                numAciertos++; //aumenta la CANTIDAD de aciertos
                //agregamos el acierto como ACONTECIMIENTO
                listaAcontecimientos.add(new AcontecimientoSimulacion(ref,
                TipoAcontecimiento.ACIERTO_PAGINA, new ArrayList<>(marcosReferencias), 0));
            } else {
                //como es FALLO aumentamos el contador
                numFallos++;
                //fallo SIN REEMPLAZO
                int paginaReemplazada = 0;
                if(marcosReferencias.contains(null)){
                    int indiceMarcoVacio = marcosReferencias.indexOf(null);
                    marcosReferencias.set(indiceMarcoVacio, ref);
                    colaReferencias.offer(ref); //Agregamos A LA COLA
                } else {
                    //fallo CON REEMPLAZO
                    paginaReemplazada = colaReferencias.poll();
                    int indicePaginaReemplazada = marcosReferencias.indexOf
                    (paginaReemplazada);
                    marcosReferencias.set(indicePaginaReemplazada, ref);
                    colaReferencias.offer(ref); //agrega la nueva pagina al FINAL
                    //de la COLA
                }
                //agregamos el FALLO como ACONTECIMIENTO
                listaAcontecimientos.add(new AcontecimientoSimulacion(ref,
                TipoAcontecimiento.FALLO_PAGINA, new ArrayList<>(marcosReferencias), 
                paginaReemplazada));
            }
        }
        return new ResultadoSimulacion(listaAcontecimientos, numAciertos, 
            numFallos, numeroMarcos, TipoAlgoritmo.ALGORITMO_FIFO);
    }
}    
    
