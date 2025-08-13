package view;

import java.awt.BorderLayout;
import java.awt.Color;

import javax.swing.BorderFactory;
import javax.swing.JPanel;

import controlador.Controlador;
import graph.GrafoDirigido;

@SuppressWarnings("serial")
public class PanelGrilla extends JPanel {
	private PanelGrillaTitulo _panelGrillaTitulo;
	private PanelGrillaContenido _panelGrillaContenido;

	public PanelGrilla(Controlador controlador) {
		setLayout(new BorderLayout(0, 0));
		setBorder(BorderFactory.createLineBorder(Color.BLACK));
		_panelGrillaTitulo = new PanelGrillaTitulo(controlador);
		_panelGrillaContenido = new PanelGrillaContenido(controlador);

		cargarSubPaneles();
	}

	private void cargarSubPaneles() {
		add(_panelGrillaTitulo, BorderLayout.NORTH);
		add(_panelGrillaContenido, BorderLayout.CENTER);
	}

	public PanelGrillaTitulo getPanelGrillaTitulo() {
		return _panelGrillaTitulo;
	}

	public PanelGrillaContenido getPanelGrillaContenido() {
		return _panelGrillaContenido;
	}
}
