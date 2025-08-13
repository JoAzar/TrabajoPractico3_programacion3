package view;

import java.awt.BorderLayout;
import java.awt.Color;

import javax.swing.BorderFactory;
import javax.swing.JPanel;

import controlador.Controlador;

@SuppressWarnings("serial")
public class PanelDatos extends JPanel {
	private PanelDatosTitulo _panelDatosTitulo;
	private PanelDatosContenido _panelDatosContenido;

	public PanelDatos(Controlador controlador) {
		setLayout(new BorderLayout(0, 0));
		setBorder(BorderFactory.createLineBorder(Color.BLACK));
		_panelDatosTitulo = new PanelDatosTitulo();
		_panelDatosContenido = new PanelDatosContenido(controlador);

		cargarSubPaneles();
	}

	private void cargarSubPaneles() {
		add(_panelDatosTitulo, BorderLayout.NORTH);
		add(_panelDatosContenido, BorderLayout.CENTER);
	}

	public PanelDatosContenido getPanelDatosContenido() {
		return _panelDatosContenido;
	}
}
