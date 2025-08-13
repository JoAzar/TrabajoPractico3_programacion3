package view;

import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.util.List;

import javax.swing.JLabel;
import javax.swing.JPanel;

import controlador.Controlador;

@SuppressWarnings("serial")
public class PanelGrillaContenido extends JPanel implements ObserverGrilla {
	private int _cantFilas;
	private int _cantColumnas;
	private Celda[][] celdas;
	private Controlador _controlador;

	public PanelGrillaContenido(Controlador controlador) {
		_controlador = controlador;
		_cantFilas = _controlador.obtenerCantidadFilas();
		_cantColumnas = _controlador.obtenerCantidadColumnas();
		celdas = new Celda[_cantFilas][_cantColumnas];

		mostrarMensajeDeGrillaNoCargada();
	}

	private void mostrarMensajeDeGrillaNoCargada() {
		setLayout(new GridBagLayout()); // Para centrar el texto
		JLabel _mensajeInicial = new JLabel("Cargue una grilla desde un archivo o genere una aleatoriamente.");
		add(_mensajeInicial);
	}

	@Override
	public void actualizarVista() {
		removeAll();

		_cantFilas = _controlador.obtenerCantidadFilas();
		_cantColumnas = _controlador.obtenerCantidadColumnas();
		int[][] matriz = _controlador.get_grillaActual();

		setLayout(new GridLayout(_cantFilas, _cantColumnas, 0, 0));

		celdas = new Celda[_cantFilas][_cantColumnas];

		for (int f = 0; f < _cantFilas; f++) {
			for (int c = 0; c < _cantColumnas; c++) {
				celdas[f][c] = new Celda(matriz[f][c]);
				add(celdas[f][c]);
			}
		}

		revalidate();
		repaint();
	}

	@Override
	public void pintarCamino() {

		for (Integer nodo : _controlador.obtenerMejorCamino()) {
			int fila = _controlador.obtenerFilaDeNodo(nodo);
			int columna = _controlador.obtenerColumnaDeNodo(nodo);
			celdas[fila][columna].pintarCeldaQuePerteneceACamino();
//			System.out.println(nodo);
		}

//		celdas[0][0].pintarCeldaQuePerteneceACamino();
//		celdas[_controlador.obtenerCantidadFilas() - 1][_controlador.obtenerCantidadColumnas() - 1]
//				.pintarCeldaQuePerteneceACamino();
	}
}
