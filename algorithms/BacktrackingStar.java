package algorithms;

import graph.GrafoDirigido;
import java.util.*;

public class BacktrackingStar {

	private GrafoDirigido _grafo;
    private List<Integer> mejorCamino;
    private int cantidadCaminosGenerados;

    public BacktrackingStar(GrafoDirigido grafo) {
        _grafo = grafo;
    }

    public List<Integer> resolver() {
    	long tiempoInicioDeEjecucion = System.currentTimeMillis();
        mejorCamino = new ArrayList<>();
        List<Integer> actual = new ArrayList<>();
        actual.add(0);
        int valorNodoInicial = _grafo.valorDelNodo(0);
        generarDesde(0, actual, valorNodoInicial);
        long tiempoFinDeEjecucion = System.currentTimeMillis();
        long tiempoDeEjecucion = tiempoFinDeEjecucion - tiempoInicioDeEjecucion;
        System.out.println("Caminos generados: " + cantidadCaminosGenerados);
        System.out.println("Tiempo de ejecución de Backtracking Star: "+tiempoDeEjecucion+" ms");
        return mejorCamino;
    }

    private boolean generarDesde(int vertice, List<Integer> actual, int suma) {
            if(vertice == _grafo.obtenerTamanio() - 1) {
                cantidadCaminosGenerados++;
                if(suma == 0) {
                	mejorCamino = new ArrayList<>(actual);
                	return true;
                }
            }
            for(Integer sucesor : _grafo.obtenerVecinos(vertice)) {
                if(!actual.contains(sucesor)) {
                	actual.add(sucesor);
                	if(generarDesde(sucesor, actual, suma + _grafo.valorDelNodo(sucesor))) {
                		return true;
                	}
                	actual.remove(actual.size() -1);
                }	
            }
            return false;
    }
    
    public int obtenerCantDeCaminos() {
    	return cantidadCaminosGenerados;
    }

}
