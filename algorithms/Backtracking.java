package algorithms;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import graph.GrafoDirigido;

public class Backtracking {
	// me sirve para guardar estadisticas
	private GrafoDirigido _grafo;

	private List<Integer> _actual;
	private List<Integer> mejorCamino;
	private int cantidadCaminosGenerados;
	private int pasosDisponibles;

	public Backtracking(GrafoDirigido grafo) {
		_grafo = grafo;
		pasosDisponibles = grafo.getCantidadColumnas() + grafo.getCantidadFilas() - 1;
	}

	public List<Integer> resolver() {
		mejorCamino = new ArrayList<>();
		_actual = new ArrayList<>();
		_actual.add(0);
		int valorNodoInicial = _grafo.valorDelNodo(0);
		generarDesde(0, pasosDisponibles, valorNodoInicial);
		System.out.println("caminos: " + cantidadCaminosGenerados);
		return mejorCamino;

	}

	private boolean generarDesde(int vertice, int pasosRestantes, int suma) {

		if (Math.abs(suma) > pasosRestantes) {
			return false;
		}

		if (vertice == _grafo.obtenerTamanio() - 1) {
			// suma cada camino generado que llega al final del grafo
			cantidadCaminosGenerados++;
			System.out.println(_actual);
			System.out.println("carga: " + suma);
			if (suma == 0) {
				mejorCamino = clonar(_actual);
				System.out.println("¡Camino válido encontrado!: " + mejorCamino);
				return true;
			}
		}

		for (Integer sucesor : _grafo.obtenerVecinos(vertice)) {
			if (_actual.contains(sucesor)) {
				continue;
			}
			_actual.add(sucesor);
			boolean encontrado = generarDesde(sucesor, pasosRestantes - 1, suma + _grafo.valorDelNodo(sucesor));
			_actual.remove(sucesor);
			if (encontrado) {
				return true;
			}
		}
		return false;
	}

	private boolean esResultadoValido(Set<Integer> _actual) {
		return false;
	}

	// Clonacion de un conjunto de enteros
	private List<Integer> clonar(List<Integer> conjunto) {
		List<Integer> ret = new ArrayList<Integer>();
		for (Integer i : conjunto) {
			ret.add(i);
		}
		return ret;
	}

	public int obtenerCantidadDeCaminos() {
		return cantidadCaminosGenerados;
	}
}
