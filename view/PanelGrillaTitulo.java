package view;

import java.awt.FlowLayout;
import java.awt.Font;

import javax.swing.JLabel;
import javax.swing.JPanel;

import controlador.Controlador;
import graph.GrafoDirigido;
import graph.GrafoObserver;

@SuppressWarnings("serial")
public class PanelGrillaTitulo extends JPanel implements ObserverGrilla {
	private JLabel _tituloLabel;
	private int _cantFilas;
	private int _cantColumnas;
	private Controlador _controlador;

	public PanelGrillaTitulo(Controlador controlador) {
		FlowLayout flowLayout = (FlowLayout) this.getLayout();
		flowLayout.setAlignment(FlowLayout.LEFT);
		_controlador = controlador;
		_cantFilas = controlador.obtenerTamanioGrafo();
		_cantColumnas = controlador.obtenerTamanioGrafo();
		_tituloLabel = new JLabel("Grilla " + "(" + _cantFilas + "x" + _cantColumnas + ")");
		_tituloLabel.setFont(new Font("Tahoma", Font.BOLD, 11));
		add(_tituloLabel);
	}

	@Override
	public void actualizarVista() {
		_cantFilas = _controlador.obtenerCantidadFilas();
		_cantColumnas = _controlador.obtenerCantidadColumnas();
		_tituloLabel.setText("Grilla " + "(" + _cantFilas + "x" + _cantColumnas + ")");
	}

	@Override
	public void pintarCamino() {
		// TODO Auto-generated method stub
		
	}
}
