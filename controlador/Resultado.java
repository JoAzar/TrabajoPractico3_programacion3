package controlador;

import java.util.ArrayList;
import java.util.List;

public class Resultado {
	private String _tamanioDeLaGrilla;
	private long _tiempoDeEjecucionConPodas;
	private int _caminosExploradosDeEjecucionConPodas;
	private long _tiempoDeEjecucionSinPodas;
	private int _caminosExploradosDeEjecucionSinPodas;
	private List<Integer> _mejorCamino;

	public Resultado() {
		_tamanioDeLaGrilla = "";
		_tiempoDeEjecucionConPodas = 0;
		_caminosExploradosDeEjecucionConPodas = 0;
		_tiempoDeEjecucionSinPodas = 0;
		_caminosExploradosDeEjecucionSinPodas = 0;
		_mejorCamino = new ArrayList<>();
	}

	public String getTamanioDeLaGrilla() {
		return _tamanioDeLaGrilla;
	}

	public void setTamanioDeLaGrilla(String _tamanioDeLaGrilla) {
		this._tamanioDeLaGrilla = _tamanioDeLaGrilla;
	}

	public long getTiempoDeEjecucionConPodas() {
		return _tiempoDeEjecucionConPodas;
	}

	public void setTiempoDeEjecucionConPodas(long _tiempoDeEjecucionConPodas) {
		this._tiempoDeEjecucionConPodas = _tiempoDeEjecucionConPodas;
	}

	public int getCaminosExploradosDeEjecucionConPodas() {
		return _caminosExploradosDeEjecucionConPodas;
	}

	public void setCaminosExploradosDeEjecucionConPodas(int _caminosExploradosDeEjecucionConPodas) {
		this._caminosExploradosDeEjecucionConPodas = _caminosExploradosDeEjecucionConPodas;
	}

	public long getTiempoDeEjecucionSinPodas() {
		return _tiempoDeEjecucionSinPodas;
	}

	public void setTiempoDeEjecucionSinPodas(long _tiempoDeEjecucionSinPodas) {
		this._tiempoDeEjecucionSinPodas = _tiempoDeEjecucionSinPodas;
	}

	public int getCaminosExploradosDeEjecucionSinPodas() {
		return _caminosExploradosDeEjecucionSinPodas;
	}

	public void setCaminosExploradosDeEjecucionSinPodas(int _caminosExploradosDeEjecucionSinPodas) {
		this._caminosExploradosDeEjecucionSinPodas = _caminosExploradosDeEjecucionSinPodas;
	}

	public List<Integer> getMejorCamino() {
		return _mejorCamino;
	}

	public void setMejorCamino(List<Integer> mejorCamino) {
		this._mejorCamino = mejorCamino;
	}
}
