package graph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import com.google.gson.*;
import java.io.*;

public class GrafoDirigido {
	private int[][] _grafo;
	private int cantidadFilas;
	private int cantidadColumnas;
	HashMap<Integer, Integer> valoresNodos = new HashMap<>();
	HashMap<Integer, Integer> filaDeNodo = new HashMap<>();
	HashMap<Integer, Integer> columnaDeNodo = new HashMap<>();

//    public GrafoDirigido(int filas, int columnas) {
//        this.cantidadFilas = filas;
//        this.cantidadColumnas = columnas;
//
//        int cantidadNodos = filas * columnas;
//        _grafo = new int[cantidadNodos][cantidadNodos];
//
//        for (int i = 0; i < cantidadNodos; i++) {
//            for (int j = 0; j < cantidadNodos; j++) {
//                _grafo[i][j] = Integer.MAX_VALUE; // infinito
//            }
//        }
//    }

	public GrafoDirigido(int[][] matriz) {
		if(matriz == null || (matriz.length == 0 || matriz[0].length==0))
			throw new IllegalArgumentException("No se pueden crear grafos vacios");
		
		this.cantidadFilas = matriz.length;
		this.cantidadColumnas = matriz[0].length;
		int cantidadNodos = cantidadFilas * cantidadColumnas;

		_grafo = new int[cantidadNodos][cantidadNodos];

		// Inicializar el grafo con infinito (sin conexiones)
		for (int i = 0; i < cantidadNodos; i++) {
			for (int j = 0; j < cantidadNodos; j++) {
				_grafo[i][j] = Integer.MAX_VALUE; // infinito
			}
		}

		// construye el grafo desde la matriz
		for (int fila = 0; fila < cantidadFilas; fila++) {
			for (int col = 0; col < cantidadColumnas; col++) {
				int nodo = fila * cantidadColumnas + col;
				int valor = matriz[fila][col];

				valoresNodos.put(nodo, valor);

				filaDeNodo.put(nodo, fila);
				columnaDeNodo.put(nodo, col);

				// conecta con el nodo de la derecha (si existe)
				if (col + 1 < cantidadColumnas) {
					int nodoDerecha = fila * cantidadColumnas + (col + 1);
					agregarArco(nodo, nodoDerecha, 0);
				}

				// conecta con el nodo de abajo (si existe)
				if (fila + 1 < cantidadFilas) {
					int nodoAbajo = (fila + 1) * cantidadColumnas + col;
					agregarArco(nodo, nodoAbajo, 0);
				}
			}
		}
	}

	public static int[][] cargarGrafoDesdeJson(String archivo) {
		try (Reader reader = new FileReader(archivo)) {
			Gson gson = new Gson();
			int[][] matriz = gson.fromJson(reader, int[][].class);
			GrafoDirigido grafoDeArchivoJson = new GrafoDirigido(matriz);
			return matriz;
		}catch(IOException e) {
			System.out.println("Error al cargar desde JSON: " + e.getMessage());
			return null;
		}
	}

	public void agregarArco(int i, int j, int peso) {
		validarNodo(i);
		validarNodo(j);
		validarDiferente(i, j);
		_grafo[i][j] = peso;
	}

//	public void agregarArcoDerecha(int i, int j, int weight) {
//		validarNodo(i);
//		validarNodo(j);
//		validarDiferente(i, j);
//		_grafo[i][j + 1] = weight;
//
//	}

//	public void agregarArcoAbajo(int i, int j, int weight) {
//		validarNodo(i);
//		validarNodo(j);
//		validarDiferente(i, j);
//		_grafo[i + 1][j] = weight;
//	}

	public void eliminarArco(int i, int j) {
		validarNodo(i);
		validarNodo(j);
		validarDiferente(i, j);
		_grafo[i][j] = Integer.MAX_VALUE;
	}

	public Set<Integer> obtenerVecinos(int i) {
		validarNodo(i);
		Set<Integer> vecino = new HashSet<Integer>();
		for (int j = 0; j < obtenerTamanio(); j++) {
			if (i != j) {
				if (existeArco(i, j))
					vecino.add(j);

			}
		}
		return vecino;
	}

	private void validarNodo(int i) {
		if (i < 0)
			throw new IllegalArgumentException("El vértice no puede ser negativo: " + i);
		if (i >= _grafo.length)
			throw new IllegalArgumentException(
					"El valor del vértice debe estar en el rango [0, " + (_grafo.length - 1) + "]: " + i);
	}

	public int obtenerTamanio() {
		return _grafo.length;
	}

	public boolean existeArco(int i, int j) {
		validarNodo(i);
		validarNodo(j);
		validarDiferente(i, j);
//		System.out.println("¿Es " + valorDelNodo(i * cantidadColumnas + j) + " igual a " + "0 ?");
//		return valorDelNodo(i * cantidadColumnas + j) != 0;
		return _grafo[i][j] != Integer.MAX_VALUE;
	}

	private void validarDiferente(int i, int j) {
		if (i == j)
			throw new IllegalArgumentException(
					"Los vértices no pueden ser iguales, no se permiten loops: (" + i + ";" + j + ")");
	}

	public int obtenerPesoDelArco(int i, int j) {
		if (existeArco(i, j)) {
//			System.out.println("El peso de " + i + "," + j + " es: " + _grafo[i][j]);
//			return valorDelNodo(i * cantidadColumnas + j);
			return _grafo[i][j];
		}
		throw new IllegalArgumentException("No existe la arista entre " + i + " y " + j);
	}

	@Override
	public String toString() {
		String textoGrafo = "";

		for (int i = 0; i < _grafo.length; i++) {
			textoGrafo += "[";
			for (int j = 0; j < _grafo.length; j++) {
				if (i == j && i == _grafo.length - 1) {
					textoGrafo += 0;
				} else if (i == j) {
					textoGrafo += 0 + ",	";
				} else {
					if (j != _grafo.length - 1) {
						if (_grafo[i][j] == Integer.MAX_VALUE) {
							textoGrafo += "\u221E,	";
						} else {
							textoGrafo += _grafo[i][j] + ",	";
						}
					} else {
						if (_grafo[i][j] == Integer.MAX_VALUE) {
							textoGrafo += "\u221E";
						} else {
							textoGrafo += _grafo[i][j];
						}
					}
				}
			}
			textoGrafo += "]\n";
		}
		return textoGrafo;
	}

	public int pesoDe(int desde, int hasta) {
		validarNodo(desde);
		validarNodo(hasta);

		int peso = _grafo[desde][hasta];
		if (peso == Integer.MAX_VALUE) {
			throw new IllegalArgumentException("No existe arco entre " + desde + " y " + hasta);
		}
		return peso;
	}

//	public static GrafoDirigido construirGrafoDesdeMatriz(int[][] matriz) {
//	    int filas = matriz.length;
//	    int columnas = matriz[0].length;
//
//	    GrafoDirigido grafo = new GrafoDirigido(filas, columnas);
//
//	    for (int fila = 0; fila < filas; fila++) {
//	        for (int col = 0; col < columnas; col++) {
//	            int nodo = fila * columnas + col;
//	            int valor = matriz[fila][col];
//
//	            grafo.setValorNodo(nodo, valor);
//
//	            // Agrega arista a la derecha
//	            if (col + 1 < columnas) {
//	                int nodoDerecha = fila * columnas + (col + 1);
//	                grafo.agregarArco(nodo, nodoDerecha, 0);
//	            }
//
//	            // Agrega arista hacia abajo
//	            if (fila + 1 < filas) {
//	                int nodoAbajo = (fila + 1) * columnas + col;
//	                grafo.agregarArco(nodo, nodoAbajo, 0);
//	            }
//	        }
//	    }
//
//	    return grafo;
//	}
//	

	public List<Integer> obtenerAdyacentes(int vertice) {
		List<Integer> adyacentes = new ArrayList<>();

		int fila = vertice / cantidadColumnas;
		int columna = vertice % cantidadColumnas;

		// Derecha
		if (columna + 1 < cantidadColumnas) {
			adyacentes.add(fila * cantidadColumnas + (columna + 1));
		}

		// Abajo
		if (fila + 1 < cantidadFilas) {
			adyacentes.add((fila + 1) * cantidadColumnas + columna);
		}

		return adyacentes;
	}

	public int valorDelNodo(int nodo) {
		return valoresNodos.get(nodo);
	}

	public void setValorNodo(int nodo, int valor) {
		valoresNodos.put(nodo, valor);
	}

	public int getCantidadFilas() {
		return cantidadFilas;
	}

	public int getCantidadColumnas() {
		return cantidadColumnas;
	}

	public int getFilaDeNodo(int nodo) {
		return filaDeNodo.get(nodo);
	}

	public int getColumnaDeNodo(int nodo) {
		return columnaDeNodo.get(nodo);
	}

}
