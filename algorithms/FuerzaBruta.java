package algorithms;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import graph.GrafoDirigido;

public class FuerzaBruta {
	private GrafoDirigido grafo;
	public int cantidadGenerados = 0;
	public int destino;
	private List<Integer> caminoActual;
	private List<Integer> mejorCamino;

	public FuerzaBruta(GrafoDirigido grafo) {
		this.grafo = grafo;
	}

	public List<Integer> obtenerFuerzaBruta() {
		caminoActual = new ArrayList<>();
		mejorCamino = new ArrayList<>();

		destino = grafo.getCantidadColumnas() * grafo.getCantidadFilas() - 1;
		caminoActual.add(0);
		int valorInicial = grafo.valorDelNodo(0);
		obtenerFuerzaBruta(0, valorInicial, 0);
		return mejorCamino;
	}

	// pensar como usar contadorPasos, no supe como implementarlo
	private void obtenerFuerzaBruta(int vertice, int suma, int contadorPasos) {
		if (vertice == destino) {
			System.out.println("→ Llegué al destino con suma: " + suma + " | Camino: " + caminoActual
					+ "Pasos totales: " + caminoActual.size());
			if (suma == 0) {
				mejorCamino = clonar(caminoActual);
				cantidadGenerados++;
				System.out.println("¡Camino válido encontrado!: " + mejorCamino);
			}
			return;
		}
//	    if (Math.abs(suma) >= (grafo.getCantidadColumnas()+grafo.getCantidadFilas()-1) - this.caminoActual.size()) {
//    		System.out.print("hice este camino: " + caminoActual + " suma " + suma);
//    		System.out.println(" hiciste " + caminoActual.size() + " pasos");
//    		return;
//    	}

		for (Integer sucesor : grafo.obtenerVecinos(vertice)) {
			caminoActual.add(sucesor);
			obtenerFuerzaBruta(sucesor, suma + grafo.valorDelNodo(sucesor), contadorPasos + 1);
			caminoActual.remove(sucesor);
		}
	}

	// Clonacion de un conjunto de enteros
	private List<Integer> clonar(List<Integer> conjunto) {
		List<Integer> ret = new ArrayList<Integer>();
		for (Integer i : conjunto) {
			ret.add(i);
		}
		return ret;
	}

	// Falta completar
	public int obtenerCantidadDeCaminos() {
		return cantidadGenerados;
	}
}
