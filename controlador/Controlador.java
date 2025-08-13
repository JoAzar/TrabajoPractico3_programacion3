package controlador;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import algorithms.Backtracking;
import algorithms.BacktrackingStar;
import algorithms.FuerzaBruta;
import graph.GrafoDirigido;

public class Controlador {
	private GrafoDirigido _grafo;
	private List<Resultado> _resultados;
	private String _mensajeResultado;
	private List<Integer> _mejorCaminoActual;
	private int[][] _grillaActual;

	public Controlador() {
		_grillaActual = new int[1][1];
		_grafo = new GrafoDirigido(_grillaActual);
		_resultados = new ArrayList<>();
		_mejorCaminoActual = new ArrayList<>();
		_mensajeResultado = "Presione Buscar camino para obtener un \nresultado.";
	}

	public void inicializarGrafo(GrafoDirigido grafo) {
		_grafo = grafo;
	}

	public GrafoDirigido obtenerGrafo() {
		return _grafo;
	}

	public void cargarArchivo(String archivo) {
		_grillaActual = GrafoDirigido.cargarGrafoDesdeJson(archivo);
		if(_grillaActual != null) _grafo = new GrafoDirigido(_grillaActual);
	}

	public int obtenerTamanioGrafo() {
		return _grafo.obtenerTamanio();
	}

	public int obtenerCantidadFilas() {
		return _grafo.getCantidadFilas();
	}

	public int obtenerCantidadColumnas() {
		return _grafo.getCantidadColumnas();
	}

	public void buscarCaminoSinPodas() {
		int cantidadFilas = _grafo.getCantidadFilas();
		int cantidadColumnas = _grafo.getCantidadColumnas();

		FuerzaBruta fb = new FuerzaBruta(_grafo);

		long tiempoInicioDeEjecucion = System.currentTimeMillis();
		_mejorCaminoActual = fb.obtenerFuerzaBruta();
		long tiempoFinDeInicioDeEjecucion = System.currentTimeMillis();

		long tiempoDeEjecucionSinPodas = tiempoFinDeInicioDeEjecucion - tiempoInicioDeEjecucion;
		int caminosExploradosDeEjecucionSinPodas = fb.obtenerCantidadDeCaminos();

		Resultado nuevoResultado = new Resultado();
		nuevoResultado.setTamanioDeLaGrilla(cantidadFilas + "x" + cantidadColumnas);

		nuevoResultado.setTiempoDeEjecucionConPodas(0);
		nuevoResultado.setCaminosExploradosDeEjecucionConPodas(0);

		nuevoResultado.setTiempoDeEjecucionSinPodas(tiempoDeEjecucionSinPodas);
		nuevoResultado.setCaminosExploradosDeEjecucionSinPodas(caminosExploradosDeEjecucionSinPodas);

		nuevoResultado.setMejorCamino(_mejorCaminoActual);

		_resultados.add(nuevoResultado);
		_mensajeResultado = "¡Camino válido encontrado! \n";
		_mensajeResultado += "Tiempo de ejecución: " + tiempoDeEjecucionSinPodas + "ms" + "\n";
		_mensajeResultado += "Caminos encontrados: " + caminosExploradosDeEjecucionSinPodas + "\n";


	}

	public void buscarCaminoConPodas() {
		int cantidadFilas = _grafo.getCantidadFilas();
		int cantidadColumnas = _grafo.getCantidadColumnas();

		// Con Podas: Backtracking
		Backtracking bt = new Backtracking(_grafo);

		long tiempoInicioDeEjecucion = System.currentTimeMillis();
		_mejorCaminoActual = bt.resolver();
		long tiempoFinDeInicioDeEjecucion = System.currentTimeMillis();

		long tiempoDeEjecucionConPodas = tiempoFinDeInicioDeEjecucion - tiempoInicioDeEjecucion;
		int caminosExploradosDeEjecucionConPodas = bt.obtenerCantidadDeCaminos();

		Resultado nuevoResultado = new Resultado();
		nuevoResultado.setTamanioDeLaGrilla(cantidadFilas + "x" + cantidadColumnas);

		nuevoResultado.setTiempoDeEjecucionConPodas(tiempoDeEjecucionConPodas);
		nuevoResultado.setCaminosExploradosDeEjecucionConPodas(caminosExploradosDeEjecucionConPodas);

		nuevoResultado.setTiempoDeEjecucionSinPodas(0);
		nuevoResultado.setCaminosExploradosDeEjecucionSinPodas(0);

		nuevoResultado.setMejorCamino(_mejorCaminoActual);

		_resultados.add(nuevoResultado);
		_mensajeResultado = "¡Camino válido encontrado! \n";
		_mensajeResultado += "Tiempo de ejecución: " + tiempoDeEjecucionConPodas + "ms" + "\n";
		_mensajeResultado += "Caminos encontrados: " + caminosExploradosDeEjecucionConPodas + "\n";
	}
	
	public void buscarCaminoConPodas2() {
		int cantidadFilas = _grafo.getCantidadFilas();
		int cantidadColumnas = _grafo.getCantidadColumnas();
		BacktrackingStar bt = new BacktrackingStar(_grafo);

		long tiempoInicioDeEjecucion = System.currentTimeMillis();
		_mejorCaminoActual = bt.resolver();
		long tiempoFinDeInicioDeEjecucion = System.currentTimeMillis();

		long tiempoDeEjecucionConPodas = tiempoFinDeInicioDeEjecucion - tiempoInicioDeEjecucion;
		int caminosExploradosDeEjecucionConPodas = bt.obtenerCantidadDeCaminos();

		Resultado nuevoResultado = new Resultado();
		nuevoResultado.setTamanioDeLaGrilla(cantidadFilas + "x" + cantidadColumnas);

		nuevoResultado.setTiempoDeEjecucionConPodas(tiempoDeEjecucionConPodas);
		nuevoResultado.setCaminosExploradosDeEjecucionConPodas(caminosExploradosDeEjecucionConPodas);

		nuevoResultado.setTiempoDeEjecucionSinPodas(0);
		nuevoResultado.setCaminosExploradosDeEjecucionSinPodas(0);

		nuevoResultado.setMejorCamino(_mejorCaminoActual);

		_resultados.add(nuevoResultado);
		_mensajeResultado = "¡Camino válido encontrado! \n";
		_mensajeResultado += "Tiempo de ejecución: " + tiempoDeEjecucionConPodas + "ms" + "\n";
		_mensajeResultado += "Caminos encontrados: " + caminosExploradosDeEjecucionConPodas + "\n";
	}

	public List<Resultado> obtenerResultados() {
		return _resultados;
	}

	public String mensajeResultadoBuscarCamino() {
		return _mensajeResultado;
	}

	public void crearGrillaAleatoriaConCargas() {
		Random random = new Random();

		int filas = random.nextInt(10, 15);
		int columnas = filas + 1;

		int[][] matriz = new int[filas][columnas];

		for (int i = 0; i < filas; i++) {
			for (int j = 0; j < columnas; j++) {
				if (random.nextBoolean()) {
					matriz[i][j] = -1;
				} else {
					matriz[i][j] = 1;
				}
			}
		}

		_grafo = new GrafoDirigido(matriz);
		_grillaActual = matriz;
	}

	public int[][] get_grillaActual() {
		return _grillaActual;
	}

	public void set_grillaActual(int[][] _grillaActual) {
		this._grillaActual = _grillaActual;
	}

	public List<Integer> obtenerMejorCamino() {
		return _mejorCaminoActual;
	}

	public int obtenerFilaDeNodo(int nodo) {
		return _grafo.getFilaDeNodo(nodo);
	}

	public int obtenerColumnaDeNodo(int nodo) {
		return _grafo.getColumnaDeNodo(nodo);
	}
}