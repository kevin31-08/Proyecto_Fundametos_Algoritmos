package modelo;

import java.util.List;

/**
 *
 * @author José Andrés Astudillo Pacheco
 */
/**
 * 
 * ResultadoSimulacion: clase que AGRUPA los RESULTADOS de toda una EJECUCION,
 * es decir los ACONTECIMIENTOS, FALLOS, ACIERTOS
 */
public class ResultadoSimulacion {
    private List<AcontecimientoSimulacion> listaAcontecimientos; //lista de objetos, cada objeto contendrá un ACONTECIMIENTO
    //este acontecimiento bien puede ser ACIERTO, FALLO con o SIN reemplazo
    private int numeroAciertos;
    private int numeroFallos;
    private int numeroMarcos;
    private TipoAlgoritmo tipoAlgoritmo; //representará el TIPO de ALGORITMO (FIFO, OPTIMO, LRU)

    public ResultadoSimulacion(List<AcontecimientoSimulacion> listaAcontecimientos, int numeroAciertos, int numeroFallos, int numeroMarcos, TipoAlgoritmo tipoAlgoritmo) {
        this.listaAcontecimientos = listaAcontecimientos;
        this.numeroAciertos = numeroAciertos;
        this.numeroFallos = numeroFallos;
        this.numeroMarcos = numeroMarcos;
        this.tipoAlgoritmo = tipoAlgoritmo;
    }
    
    
    public int getNumeroAciertos() {
        return numeroAciertos;
    }

    public int getNumeroFallos() {
        return numeroFallos;
    }

    public List<AcontecimientoSimulacion> getListaAcontecimientos() {
        return listaAcontecimientos;
    }
    
    
    
    
}
