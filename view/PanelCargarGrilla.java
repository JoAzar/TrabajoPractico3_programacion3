package view;

import java.awt.BorderLayout;
import java.awt.Color;

import javax.swing.BorderFactory;
import javax.swing.JPanel;

import controlador.Controlador;

@SuppressWarnings("serial")
public class PanelCargarGrilla extends JPanel {
	private PanelCargarGrillaTitulo _panelCargarGrillaTitulo;
	private PanelCargarGrillaContenido _panelCargarGrillaContenido;

	public PanelCargarGrilla(Controlador controlador) {
		setLayout(new BorderLayout(0, 0));
		setBorder(BorderFactory.createLineBorder(Color.BLACK));
		_panelCargarGrillaTitulo = new PanelCargarGrillaTitulo();
		_panelCargarGrillaContenido = new PanelCargarGrillaContenido(controlador);
		cargarSubPaneles();
	}

	private void cargarSubPaneles() {
		add(_panelCargarGrillaTitulo, BorderLayout.NORTH);
		add(_panelCargarGrillaContenido, BorderLayout.CENTER);
	}

	public PanelCargarGrillaContenido getPanelCargarGrillaContenido() {
		return _panelCargarGrillaContenido;
	}
}
