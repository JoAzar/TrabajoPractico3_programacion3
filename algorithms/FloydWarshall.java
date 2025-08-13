package algorithms;

import graph.GrafoDirigido;

public class FloydWarshall {
	public static GrafoDirigido FloydWarshall(GrafoDirigido Grafo) {
		int tamanioDelGrafo = Grafo.obtenerTamanio();

		GrafoDirigido grafoDePesos = Grafo;
		// GrafoDirigido caminosMinimos = new GrafoDirigido(tamanioDelGrafo);

		for (int k = 0; k < tamanioDelGrafo; k++) {
			for (int i = 0; i < tamanioDelGrafo; i++) {
				if (k != i) {
					verificarCicloNegativo(Grafo, k, i);
					for (int j = 0; j < tamanioDelGrafo; j++) {
						if (verificarNodosDistintos(k, i, j)) {
							if (Grafo.existeArco(i, j)) {
								if (veririficarNoExisteCamino(Grafo, k, i, j)) {
									utilizarPesoCaminoDirecto(grafoDePesos, Grafo, i, j);
								} else {
									if (esCaminoDirectoMayor(Grafo, k, i, j)) {
										utilizarPesoConCaminoIntermedio(grafoDePesos, Grafo, k, i, j);
									} else {
										utilizarPesoCaminoDirecto(grafoDePesos, Grafo, i, j);
									}
								}
							} else {
								if (Grafo.existeArco(k, j)) {
									utilizarPesoConCaminoIntermedio(grafoDePesos, Grafo, k, i, j);
								}
							}
						}
					}
				}
			}
		}
		return grafoDePesos;
	}

	private static boolean verificarNodosDistintos(int k, int i, int j) {
		return k != j && i != j;
	}

	private static boolean veririficarNoExisteCamino(GrafoDirigido Grafo, int k, int i, int j) {
		return !Grafo.existeArco(k, j) || !Grafo.existeArco(i, k);
	}
	
	private static void utilizarPesoConCaminoIntermedio(GrafoDirigido grafoDePesos, GrafoDirigido Grafo, int k, int i, int j) {
		int pesoConNodoIntermedio = Grafo.obtenerPesoDelArco(i, k) + Grafo.obtenerPesoDelArco(k, j);
		grafoDePesos.agregarArco(i, j, pesoConNodoIntermedio);
	}
	
	private static void utilizarPesoCaminoDirecto(GrafoDirigido grafoDePesos, GrafoDirigido Grafo, int i, int j) {
		int pesoCaminoDirecto = Grafo.obtenerPesoDelArco(i, j);
		grafoDePesos.agregarArco(i, j, pesoCaminoDirecto);
	}

	private static boolean esCaminoDirectoMayor(GrafoDirigido Grafo, int k, int i, int j) {
		int pesoCaminoDirecto = Grafo.obtenerPesoDelArco(i, j);
		int pesoConNodoIntermedio = Grafo.obtenerPesoDelArco(i, k) + Grafo.obtenerPesoDelArco(k, j);
		if (pesoCaminoDirecto > pesoConNodoIntermedio)
			return true;
		else
			return false;
	}

	private static void verificarCicloNegativo(GrafoDirigido Grafo, int k, int i) {
		if (Grafo.existeArco(i, k) && Grafo.existeArco(k, i)
				&& Grafo.obtenerPesoDelArco(i, k) + Grafo.obtenerPesoDelArco(k, i) < 0) {
			throw new IllegalArgumentException("Hay ciclos negativos!");
		}
	}
}
