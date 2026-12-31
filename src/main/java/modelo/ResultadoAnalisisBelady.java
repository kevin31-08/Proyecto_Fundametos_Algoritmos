
package modelo;

import java.util.List;

/**
 *
 * @author Juan
 */
public class ResultadoAnalisisBelady {
    private List<ResultadoSimulacion> resultadosObtenidos;
    private boolean hayAnomaliaBelady;
    
    public ResultadoAnalisisBelady(List<ResultadoSimulacion> resultadosObtenidos,
            boolean hayAnomalia){
        this.resultadosObtenidos = resultadosObtenidos;
        this.hayAnomaliaBelady = hayAnomalia;
    }
    //getters para que la INTERFAZ pueda CONSULTAR resultados

    public List<ResultadoSimulacion> getResultadosObtenidos() {
        return resultadosObtenidos;
    }
    
    public boolean getHayAnomaliaBelady(){
        return hayAnomaliaBelady;
    }
}
