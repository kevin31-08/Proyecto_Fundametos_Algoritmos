package algoritmos;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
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
public class AlgoritmoOptimo implements AlgoritmoReemplazo {
    private List<Integer> marcosReferencias;
    private List<AcontecimientoSimulacion> listaAcontecimientos; 
    private HashMap<Integer, Queue<Integer>> mapaPosicionesFuturas;
    private int numAciertos;
    private int numFallos;
    
    @Override
    public ResultadoSimulacion ejecutar(List<Integer> referencias, int numeroMarcos) {
        marcosReferencias = new ArrayList<>(Collections.nCopies(numeroMarcos, null));
        listaAcontecimientos = new ArrayList<>();
        mapaPosicionesFuturas = new HashMap<>();
        numAciertos = 0;
        numFallos = 0;
        //recorrido de las REFERENCIAS para ASIGNAR a cada PAGINA sus APARICIONES
        for(int i = 0; i < referencias.size(); i++){
            int pagina = referencias.get(i);
            Queue<Integer> colaAsociadaPagina = mapaPosicionesFuturas.get(pagina);
            if(colaAsociadaPagina != null){
                colaAsociadaPagina.offer(i);
            } else {
                Queue<Integer> nuevaColaPosiciones = new ArrayDeque<>();
                nuevaColaPosiciones.offer(i);
                mapaPosicionesFuturas.put(pagina, nuevaColaPosiciones);
            }
        }
        for(int i = 0; i < referencias.size(); i++){
            int pagina = referencias.get(i);
            Queue<Integer> colaAsociadaPagina = mapaPosicionesFuturas.get(pagina);
            colaAsociadaPagina.poll();
            //si la PAGINA esta en MEMORIA
            if(marcosReferencias.contains(pagina)){
                //PAGINA en memoria --> ACIERTO 
                numAciertos++;
                listaAcontecimientos.add(new AcontecimientoSimulacion(
                pagina, TipoAcontecimiento.ACIERTO_PAGINA, 
                    new ArrayList<>(marcosReferencias), 0));
            } else {
                numFallos++;
                //PAGINA no en memoria --> FALLO
                if(marcosReferencias.contains(null)){
                    int indiceMarcoVacio = marcosReferencias.indexOf(null);
                    marcosReferencias.set(indiceMarcoVacio, pagina);
                    listaAcontecimientos.add(new AcontecimientoSimulacion(
                    pagina, TipoAcontecimiento.FALLO_PAGINA, 
                        new ArrayList<>(marcosReferencias), 0));
                } else {
                    //REEMPLAZO del ALGORITMO OPTIMO
                    Integer indiceMarcoPaginaReemplazar = null;
                    Integer posicionMasAlejadaPagina = null;
                    for(int j = 0; j < marcosReferencias.size(); j++){
                        //se obtiene la PAGINA del MARCO
                        int paginaEnMarco = marcosReferencias.get(j);
                        Queue<Integer> colaPagina = 
                                mapaPosicionesFuturas.get(paginaEnMarco);
                        Integer posicionFuturaPagina =  colaPagina.peek();
                        //SI la PAGINA no APARECE en la SECUENCIA, es la CANDIDATA
                        if(posicionFuturaPagina == null) { 
                            indiceMarcoPaginaReemplazar = j;
                            break;
                        //SI la PAGINA APARECE en la SECUENCIA
                        } else if (posicionMasAlejadaPagina == null ||
                                //posicion mas ALEJADA que la PAGINA ANTERIOR
                                posicionFuturaPagina > posicionMasAlejadaPagina) {
                            //guardar el INDICE del MARCO donde esta la PAGINA que VAMOS A REEMPLAZAR
                            indiceMarcoPaginaReemplazar = j;
                            //se actualiza LA POSICION MAS LEJANA luego de ENCONTRAR
                            //que la posicion actual es la mas lejana
                            posicionMasAlejadaPagina = posicionFuturaPagina;
                            
                        }
                    }
                    int referenciaReemplazada 
                            = marcosReferencias.get(indiceMarcoPaginaReemplazar);
                    marcosReferencias.set(indiceMarcoPaginaReemplazar, pagina);
                    listaAcontecimientos.add(new AcontecimientoSimulacion(
                    pagina, TipoAcontecimiento.FALLO_PAGINA, 
                        new ArrayList<>(marcosReferencias), referenciaReemplazada));
                }
            }
        }
    return new ResultadoSimulacion(listaAcontecimientos, numAciertos,
    numFallos, numeroMarcos, TipoAlgoritmo.ALGORITMO_OPTIMO);
    }
    
}
