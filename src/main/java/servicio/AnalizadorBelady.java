
package servicio;

import algoritmos.AlgoritmoReemplazo;
import java.util.ArrayList;
import java.util.List;
import modelo.ResultadoAnalisisBelady;
import modelo.ResultadoSimulacion;

/**
 *
 * @author Juan
 */
public class AnalizadorBelady {
    private AlgoritmoReemplazo algoritmo;
    private List<ResultadoSimulacion> resultados; //lista que ALMACENA los
    //resultados de las CUATRO ejecuciones
    
    public AnalizadorBelady(AlgoritmoReemplazo algoritmo){
        this.algoritmo = algoritmo;
    }
    public ResultadoAnalisisBelady realizarAnalisis(List<Integer> referencias, int numeroMarcosInicial){
        //metodo encargado de ejecutar el algoritmo FIFO con una cantidad 
        //CRECIENTE de marcos
        int numMarcos = numeroMarcosInicial;
        List<ResultadoSimulacion> resultados = new ArrayList<>(); 
        for(int i = numMarcos; i <= numMarcos + 3; i++){
            ResultadoSimulacion resultadoAlgoritmo = algoritmo.ejecutar(referencias, i);
            resultados.add(resultadoAlgoritmo);
        }
        boolean hayAnomalia = false; //bandera inicial
        for(int i = 0; i < resultados.size()-1; i++){ //-1 porque no se necesita
            //llegar al último elemento(no existe uno posterior)
            int fallosActuales = resultados.get(i).getNumeroFallos();
            int fallosSiguientes = resultados.get(i+1).getNumeroFallos();
            if(fallosSiguientes > fallosActuales){
                hayAnomalia = true;
            }
        }
        return new ResultadoAnalisisBelady(resultados, hayAnomalia);
    }
}
