package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;

import javax.swing.BorderFactory;
import javax.swing.JPanel;

import controlador.Controlador;

@SuppressWarnings("serial")
public class PanelControles extends JPanel {
	private PanelControlesTitulo _panelControlesTitulo;
	private PanelControlesContenido _panelControlesContenido;

	public PanelControles(Controlador controlador) {
		setPreferredSize(new Dimension(300, 0));
		setLayout(new BorderLayout(0, 0));
		setBorder(BorderFactory.createLineBorder(Color.BLACK));
		_panelControlesTitulo = new PanelControlesTitulo();
		_panelControlesContenido = new PanelControlesContenido(controlador);

		cargarSubPaneles();
	}

	private void cargarSubPaneles() {
		add(_panelControlesTitulo, BorderLayout.NORTH);
		add(_panelControlesContenido, BorderLayout.CENTER);
	}

	public PanelControlesContenido getPanelControlesContenido() {
		return _panelControlesContenido;
	}
}
