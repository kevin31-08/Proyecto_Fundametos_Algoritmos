package algoritmos;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import modelo.ResultadoSimulacion;
import java.util.List;
import java.util.Map;
import modelo.AcontecimientoSimulacion;
import modelo.TipoAcontecimiento;
import modelo.TipoAlgoritmo;
/**
 *
 * @author José Andrés Astudillo Pacheco
 */

/**
 * 
 * AlgoritmoLRU: clase que IMPLEMENTA la INTERFAZ y desarrolla EL ALGORITMO LRU
 */
public class AlgoritmoLRU implements AlgoritmoReemplazo{
    //asociación sin RECORRIDO: PAGINA(key) <--> MARCO(value)
    private LinkedHashMap<Integer, Integer> mapaPaginaMarco; 
    //lista tanto de FALLOS como de ACIERTOS por IGUAL (acontecimientos)
    private List<AcontecimientoSimulacion> listaAcontecimientos; 
    private int numAciertos;
    private int numFallos;
    
    @Override
    public ResultadoSimulacion ejecutar(List<Integer> referencias, int numeroMarcos) {
        numAciertos = 0;
        numFallos = 0;
        int siguienteMarcoLibre = 0;
        //la capacidad inicial de almacenamiento del MAPA para almacenar elementos
        //será la CANTIDAD de MARCOS; NUNCA se pueden almacenar mas páginas 
        //en una cantidad n de MARCOS
        mapaPaginaMarco = new LinkedHashMap<>(numeroMarcos, 0.75f, true);
        listaAcontecimientos = new ArrayList<>();
        //comprobacion si la PAGINA esta ALMACENADA
        for(int ref : referencias){
            if(mapaPaginaMarco.get(ref) != null){
                //PAGINA existente -> registrar ACIERTO de PAGINA
                numAciertos++;
                listaAcontecimientos.add(new AcontecimientoSimulacion(ref,
                TipoAcontecimiento.ACIERTO_PAGINA, 
                        obtenerListaMarcos(numeroMarcos), 0));
            } else {
                //PAGINA NO existente -> registrar FALLO de PAGINA
                //SI FALLA y hay MARCOS disponibles:
                numFallos++;
                if(mapaPaginaMarco.size() < numeroMarcos){
                    //se guarda una asociacion PAGINA ref ->
                    mapaPaginaMarco.put(ref, siguienteMarcoLibre);
                    siguienteMarcoLibre++;
                    listaAcontecimientos.add(new AcontecimientoSimulacion(ref,
                    TipoAcontecimiento.FALLO_PAGINA, 
                        obtenerListaMarcos(numeroMarcos), 0));
                } else {
                    //PAGINA NO existente -> registrar FALLO de PAGINA
                    //SI FALLA y no hay MARCOS disponibles
                    Integer paginaVictimaReemplazar = 
                            mapaPaginaMarco.keySet().iterator().next(); //primera pagina
                    //devuelve el INDICE del MARCO donde estaba ALMACENADA LA PAGINA
                    int indicePaginaEliminada = 
                            mapaPaginaMarco.remove(paginaVictimaReemplazar);
                    //nueva pagina OCUPA la posicion DE LA PAGINA ELLIMINADA
                    mapaPaginaMarco.put(ref, indicePaginaEliminada);
                    //se REGISTRA la pagina victima en la LISTA DE SUCESOS
                    listaAcontecimientos.add(new AcontecimientoSimulacion(ref,
                    TipoAcontecimiento.FALLO_PAGINA, 
                        obtenerListaMarcos(numeroMarcos), paginaVictimaReemplazar));
                }
            }          
        }
    return new ResultadoSimulacion(listaAcontecimientos, numAciertos,
    numFallos, numeroMarcos, TipoAlgoritmo.ALGORITMO_LRU);
    }
    
    //metodo que representa LA POSICION de cada PAGINA en los MARCOS
    //permite OBTENER una LISTA con las PAGINAS almacenadas en sus posiciones
    //cada posicion es un MARCO
    private List<Integer> obtenerListaMarcos(int numeroMarcos){
        //crear una COLECCION con tantos elementos NULL como marcos EXISTAN
        //TRAS procesar cada REFERENCIA, se guarda una COPIA del estado de los MARCOS
        List<Integer> marcosReferencias = new ArrayList<>(Collections.nCopies(numeroMarcos, null));
        for(Map.Entry<Integer, Integer> entrada : mapaPaginaMarco.entrySet()){
            //colocar LA PAGINA en la posicion del MARCO correspondiente 
            marcosReferencias.set(entrada.getValue(), entrada.getKey());
        }
        return marcosReferencias;
    }
    
}
