package view;

import java.awt.BorderLayout;

import javax.swing.JFrame;

import controlador.Controlador;

public class VistaPrincipal {

	public JFrame _frame;
	private PanelCargarGrilla _panelCargarGrilla;
	private PanelGrilla _panelGrilla;
	private PanelControles _panelControles;
	private PanelDatos _panelDatos;
	private Controlador _controlador;

	public VistaPrincipal(Controlador controlador) {
		_controlador = controlador;
		_frame = new JFrame();

		_panelCargarGrilla = new PanelCargarGrilla(_controlador);
		_panelGrilla = new PanelGrilla(_controlador);
		_panelControles = new PanelControles(_controlador);
		_panelDatos = new PanelDatos(_controlador);

		agregarObserversPanelCargarGrilla();
		agregarObserversPanelControles();

		inicializarVistaPrincipal();
	}

	private void agregarObserversPanelCargarGrilla() {
		_panelCargarGrilla.getPanelCargarGrillaContenido().agregarObserver(_panelGrilla.getPanelGrillaTitulo());
		_panelCargarGrilla.getPanelCargarGrillaContenido().agregarObserver(_panelGrilla.getPanelGrillaContenido());
	}

	private void agregarObserversPanelControles() {
		_panelControles.getPanelControlesContenido().agregarObserverTabla(_panelDatos.getPanelDatosContenido());
		_panelControles.getPanelControlesContenido().agregarObserverGrilla(_panelGrilla.getPanelGrillaContenido());
	}

	private void inicializarVistaPrincipal() {
		configurarVentanaPrincipal();
		cargarPaneles();
	}

	private void configurarVentanaPrincipal() {
		_frame.setBounds(100, 100, 450, 300);
		_frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		_frame.setTitle("Trabajo Práctico N°3");
		_frame.setSize(800, 600);
		_frame.getContentPane().setLayout(new BorderLayout(10, 10));
		_frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
	}

	private void cargarPaneles() {
		_frame.getContentPane().add(_panelCargarGrilla, BorderLayout.NORTH);
		_frame.getContentPane().add(_panelGrilla, BorderLayout.CENTER);
		_frame.getContentPane().add(_panelControles, BorderLayout.EAST);
		_frame.getContentPane().add(_panelDatos, BorderLayout.SOUTH);

	}
}
