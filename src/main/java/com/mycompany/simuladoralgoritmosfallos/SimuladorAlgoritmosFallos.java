
package com.mycompany.simuladoralgoritmosfallos;

import algoritmos.AlgoritmoFIFO;
import algoritmos.AlgoritmoLRU;
import algoritmos.AlgoritmoOptimo;
import java.util.Arrays;
import java.util.List;
import modelo.AcontecimientoSimulacion;
import modelo.ResultadoSimulacion;

/**
 *
 * @author José Andrés Astudillo Pacheco
 * 
 */

/**
 * 
 * SimuladorAlgoritmosFallos: clase que CONTIENE LAS PRUEBAS de EJECUCION
 * tanto de FIFO, OPTIMO y LRU (NO es el main principal)
 */
public class SimuladorAlgoritmosFallos {
    public static void main(String[] args) {
        //simulaciones: algoritmo fifo
        AlgoritmoFIFO algoritmoFifo = new AlgoritmoFIFO();
        List<Integer> referencias = Arrays.asList(1,2,3,1,4,2);
        ResultadoSimulacion resultado = algoritmoFifo.ejecutar(referencias, 3);
        System.out.println("NUM Aciertos: " + resultado.getNumeroAciertos());
        System.out.println("NUM Fallos: " + resultado.getNumeroFallos());
        for(AcontecimientoSimulacion ac : resultado.getListaAcontecimientos()){
            System.out.println("Pagina : " + ac.getReferenciaSolicitada() + 
                    " | Tipo: " + ac.getTipoAcontecimiento() + " | Marcos: " 
                    + ac.getMarcos() + " | Reemplazada: " + 
                    ac.getReferenciaReemplazada()); 
        }
        
        //simulaciones: algoritmo optimo
        AlgoritmoOptimo algoritmoOptimo = new AlgoritmoOptimo();
        List<Integer> referenciasOptimo = Arrays.asList(1,2,3,4,2,5,1);
        ResultadoSimulacion resultadoOptimo = algoritmoOptimo.ejecutar(referenciasOptimo, 3);
        System.out.println("== Algoritmo OPTIMO ==");
        for(AcontecimientoSimulacion ac : resultadoOptimo.getListaAcontecimientos()){
            System.out.println("Pagina : " + ac.getReferenciaSolicitada() + 
                    " | Tipo: " + ac.getTipoAcontecimiento() + " | Marcos: " 
                    + ac.getMarcos() + " | Reemplazada: " + 
                    ac.getReferenciaReemplazada()); 
        }
        
        System.out.println("== Algoritmo OPTIMO : PRUEBA elección de página FUTURA ==");
        List<Integer> referenciasOptimoSegundo = Arrays.asList(1,2,3,4,1,2,5,1,2,3,4,5);
        ResultadoSimulacion resultadoOptimoSegundo = algoritmoOptimo.ejecutar(referenciasOptimoSegundo, 3);
        for(AcontecimientoSimulacion ac : resultadoOptimoSegundo.getListaAcontecimientos()){
            System.out.println("Pagina : " + ac.getReferenciaSolicitada() + 
                    " | Tipo: " + ac.getTipoAcontecimiento() + " | Marcos: " 
                    + ac.getMarcos() + " | Reemplazada: " + 
                    ac.getReferenciaReemplazada()); 
        }
        
        System.out.println("== Algoritmo OPTIMO :  "
                + "PRUEBA selección de página cuya utilización está más LEJOS");
        List<Integer> referenciasOptimoTercero = Arrays.asList(1,2,3,4,5,1,2,3,4,5);
        int numeroMarcos = 3;
        ResultadoSimulacion resultadoOptimoTercero = 
                algoritmoOptimo.ejecutar(referenciasOptimoTercero, numeroMarcos);
        for(AcontecimientoSimulacion ac : resultadoOptimoTercero.getListaAcontecimientos()){
            System.out.println("Pagina : " + ac.getReferenciaSolicitada() + 
                    " | Tipo: " + ac.getTipoAcontecimiento() + " | Marcos: " 
                    + ac.getMarcos() + " | Reemplazada: " + 
                    ac.getReferenciaReemplazada()); 
        }
        
        System.out.println("== Algoritmo OPTIMO : PRUEBA todas las paginas dejan de usarse");
        List<Integer> referenciasOptimoCuarto = Arrays.asList(1,2,3,4,5);
        ResultadoSimulacion resultadoOptimoCuarto = 
                algoritmoOptimo.ejecutar(referenciasOptimoCuarto, numeroMarcos);
        for(AcontecimientoSimulacion ac : resultadoOptimoCuarto.getListaAcontecimientos()){
            System.out.println("Pagina : " + ac.getReferenciaSolicitada() + 
                    " | Tipo: " + ac.getTipoAcontecimiento() + " | Marcos: " 
                    + ac.getMarcos() + " | Reemplazada: " + 
                    ac.getReferenciaReemplazada()); 
        }
        
        System.out.println("== Algoritmo OPTIMO : PRUEBA reemplazos consecutivos");
        List<Integer> referenciasOptimoQuinto = Arrays.asList(1,2,3,4,5,6,7);
        ResultadoSimulacion resultadoOptimoQuinto = 
                algoritmoOptimo.ejecutar(referenciasOptimoQuinto, numeroMarcos);
        for(AcontecimientoSimulacion ac : resultadoOptimoQuinto.getListaAcontecimientos()){
            System.out.println("Pagina : " + ac.getReferenciaSolicitada() + 
                    " | Tipo: " + ac.getTipoAcontecimiento() + " | Marcos: " 
                    + ac.getMarcos() + " | Reemplazada: " + 
                    ac.getReferenciaReemplazada()); 
        }
        
        System.out.println("== Algoritmo OPTIMO : PRUEBA un solo marco ==");
        List<Integer> referenciasOptimoSexto = Arrays.asList(1,2, 1, 3, 2, 1);
        int numeroMarcosSexto = 1;
        ResultadoSimulacion resultadoOptimoSexto = 
                algoritmoOptimo.ejecutar(referenciasOptimoSexto, numeroMarcosSexto);
        for(AcontecimientoSimulacion ac : resultadoOptimoSexto.getListaAcontecimientos()){
            System.out.println("Pagina : " + ac.getReferenciaSolicitada() + 
                    " | Tipo: " + ac.getTipoAcontecimiento() + " | Marcos: " 
                    + ac.getMarcos() + " | Reemplazada: " + 
                    ac.getReferenciaReemplazada()); 
        }
        
        System.out.println("== Algoritmo OPTIMO : PRUEBA sin reemplazos ==");
        List<Integer> referenciasOptimoSeptimo = Arrays.asList(1, 2, 3, 1, 2, 3);
        int numeroMarcosSeptimo = 3;
        ResultadoSimulacion resultadoOptimoSeptimo =
        algoritmoOptimo.ejecutar(
                referenciasOptimoSeptimo,
                numeroMarcosSeptimo);
        for(AcontecimientoSimulacion ac : resultadoOptimoSeptimo.getListaAcontecimientos()){
        System.out.println("Pagina : " + ac.getReferenciaSolicitada() +
            " | Tipo: " + ac.getTipoAcontecimiento() +
            " | Marcos: " + ac.getMarcos() +
            " | Reemplazada: " + ac.getReferenciaReemplazada());
        }
        //simulaciones algoritmo LRU
        AlgoritmoLRU algoritmoLRU = new AlgoritmoLRU();
        System.out.println("== Algoritmo LRU : PRUEBA reemplazo de pagina menos usada recientemente ==");
        List<Integer> referenciasLRUPrimera = Arrays.asList(1, 2, 3, 4, 1, 2, 5);
        int numeroMarcosLRUPrimera = 3;
        ResultadoSimulacion resultadoLRUPrimera = algoritmoLRU.ejecutar(
                referenciasLRUPrimera, numeroMarcosLRUPrimera);
        for(AcontecimientoSimulacion ac : resultadoLRUPrimera.getListaAcontecimientos()){
        System.out.println("Pagina : " + ac.getReferenciaSolicitada() +
            " | Tipo: " + ac.getTipoAcontecimiento() +
            " | Marcos: " + ac.getMarcos() +
            " | Reemplazada: " + ac.getReferenciaReemplazada());
        }
        System.out.println("== Algoritmo LRU : PRUEBA aciertos que ACTUALIZAN la ultima ACTUALIZACION ==");
        List<Integer> referenciasLRUSegunda = Arrays.asList(1, 2, 3, 1, 4, 2, 5);
        int numeroMarcosLRUSegunda = 3;
        ResultadoSimulacion resultadoLRUSegunda = algoritmoLRU.ejecutar(referenciasLRUSegunda,
                numeroMarcosLRUSegunda);
        for(AcontecimientoSimulacion ac : resultadoLRUSegunda.getListaAcontecimientos()){
            System.out.println("Pagina : " + ac.getReferenciaSolicitada() +
            " | Tipo: " + ac.getTipoAcontecimiento() +
            " | Marcos: " + ac.getMarcos() +
            " | Reemplazada: " + ac.getReferenciaReemplazada());
        }
        System.out.println("== Algoritmo LRU : PRUEBA varios aciertos consecutivos ==");
        List<Integer> referenciasLRUTercera = Arrays.asList(1, 2, 3, 1, 2, 3, 4, 2, 5);
        int numeroMarcosLRUTercera = 3;
        ResultadoSimulacion resultadoLRUTercera = algoritmoLRU.ejecutar(
                referenciasLRUTercera,numeroMarcosLRUTercera);

        for(AcontecimientoSimulacion ac : resultadoLRUTercera.getListaAcontecimientos()){
        System.out.println("Pagina : " + ac.getReferenciaSolicitada() +
            " | Tipo: " + ac.getTipoAcontecimiento() +
            " | Marcos: " + ac.getMarcos() +
            " | Reemplazada: " + ac.getReferenciaReemplazada());
        }
        System.out.println("== Algoritmo LRU : PRUEBA pagina sin uso reciente ==");
        List<Integer> referenciasLRUCuarta = Arrays.asList(1, 2, 3, 4, 5, 6, 2);
        int numeroMarcosLRUCuarta = 3;
        ResultadoSimulacion resultadoLRUCuarta =
            algoritmoLRU.ejecutar(referenciasLRUCuarta, numeroMarcosLRUCuarta);

        for(AcontecimientoSimulacion ac : resultadoLRUCuarta.getListaAcontecimientos()){
            System.out.println("Pagina : " + ac.getReferenciaSolicitada() +
            " | Tipo: " + ac.getTipoAcontecimiento() +
            " | Marcos: " + ac.getMarcos() +
            " | Reemplazada: " + ac.getReferenciaReemplazada());
        }
        System.out.println("== Algoritmo LRU : CASO LIMITE un solo marco ==");
        List<Integer> referenciasLRULimite1 = Arrays.asList(1, 2, 1, 3, 2);
        int numeroMarcosLRULimite1 = 1;
        ResultadoSimulacion resultadoLRULimite1 =
        algoritmoLRU.ejecutar(referenciasLRULimite1, numeroMarcosLRULimite1);

        for(AcontecimientoSimulacion ac : resultadoLRULimite1.getListaAcontecimientos()){
            System.out.println("Pagina : " + ac.getReferenciaSolicitada() +
            " | Tipo: " + ac.getTipoAcontecimiento() +
            " | Marcos: " + ac.getMarcos() +
            " | Reemplazada: " + ac.getReferenciaReemplazada());
        }
        
        System.out.println("== Algoritmo LRU : CASO LIMITE todas las referencias iguales ==");
        List<Integer> referenciasLRULimite2 = Arrays.asList(5, 5, 5, 5, 5);
        int numeroMarcosLRULimite2 = 3;
        ResultadoSimulacion resultadoLRULimite2 = algoritmoLRU.ejecutar(
                referenciasLRULimite2,
                numeroMarcosLRULimite2);
        for(AcontecimientoSimulacion ac : resultadoLRULimite2.getListaAcontecimientos()){
            System.out.println("Pagina : " + ac.getReferenciaSolicitada() +
            " | Tipo: " + ac.getTipoAcontecimiento() +
            " | Marcos: " + ac.getMarcos() +
            " | Reemplazada: " + ac.getReferenciaReemplazada());
        }
        System.out.println("== Algoritmo LRU : CASO LIMITE numero marcos mayor"
                + " que referencias distintas");
        List<Integer> referenciasLRULimite3 = Arrays.asList(1,2,3,1,2);
        int numeroMarcosLRULimite3 = 5;
        ResultadoSimulacion resultadoLRULimite3 = algoritmoLRU.ejecutar(
                referenciasLRULimite3,
                numeroMarcosLRULimite3);
        for(AcontecimientoSimulacion ac : resultadoLRULimite3.getListaAcontecimientos()){
            System.out.println("Pagina : " + ac.getReferenciaSolicitada() +
            " | Tipo: " + ac.getTipoAcontecimiento() +
            " | Marcos: " + ac.getMarcos() +
            " | Reemplazada: " + ac.getReferenciaReemplazada());
        }
    }
}
