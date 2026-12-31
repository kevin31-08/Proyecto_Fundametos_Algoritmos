/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package algoritmos;

import modelo.ResultadoSimulacion;
import java.util.List;

/**
 *
 * @author Juan
 */
/**
 * 
 * AlgoritmoReemplazo: INTERFAZ con una OPERACION COMUN que los 3 algoritmos 
 * ofrecen, EJECUTAR UNA SIMULACION y DEVOLVER resultados
 */
public interface AlgoritmoReemplazo {
    ResultadoSimulacion ejecutar(List<Integer> referencias, int numeroMarcos);
}
