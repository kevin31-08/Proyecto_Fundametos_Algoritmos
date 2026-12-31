package modelo;

import java.util.List;

/**
 *
 * @author José Andrés Astudillo Pacheco
 */

/**
 * 
 * AcontecimientoSimulacion: clase que almacena información sobre un ACONTECIMIENTO 
 * en específico(acierto, fallo de página con reemplazo y sin reemplazo)
 */
public class AcontecimientoSimulacion {
    private int referenciaSolicitada; //pagina que se está intentando cargar
    private TipoAcontecimiento tipoAcontecimiento; //indica ACIERTO o FALLO 
    private List<Integer> marcos; //Tipo de referencia, LISTA de las REFERENCIAS
    private int referenciaReemplazada; //0 = no se ha reemplazado NINGUNA PAGINA

    public AcontecimientoSimulacion(int referenciaSolicitada, TipoAcontecimiento tipoAcontecimiento, List<Integer> marcos, int referenciaReemplazada) {
        this.referenciaSolicitada = referenciaSolicitada;
        this.tipoAcontecimiento = tipoAcontecimiento;
        this.marcos = marcos;
        this.referenciaReemplazada = referenciaReemplazada;
    }

    public int getReferenciaReemplazada() {
        return referenciaReemplazada;
    }

    public int getReferenciaSolicitada() {
        return referenciaSolicitada;
    }

    public TipoAcontecimiento getTipoAcontecimiento() {
        return tipoAcontecimiento;
    }

    public List<Integer> getMarcos() {
        return marcos;
    }
    
    
    
}
