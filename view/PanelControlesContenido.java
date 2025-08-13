package view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;

import controlador.Controlador;

@SuppressWarnings("serial")
public class PanelControlesContenido extends JPanel {
	private JPanel _panelBotones;
	private JPanel _panelResultados;
	private JPanel _panelPanelResultadoTitulo;
	private JPanel _panelTextArea;
	private JButton _btnBuscarCaminoSinPodas;
	private JButton _btnBuscarCaminoConPodas;
	private JButton _btnBuscarCaminoConPodasStar;
	private JLabel _lblResultados;
	private JTextArea _textArea;
	private Controlador _controlador;
	private List<ObserverTabla> _observersTabla;
	private List<ObserverGrilla> _observersGrilla;
	private Simulacion _simulacion;
	private JProgressBar _barraDeProgreso;

	public PanelControlesContenido(Controlador controlador) {
		setLayout(new BorderLayout(5, 5));
		_controlador = controlador;
		_observersTabla = new ArrayList<>();
		_observersGrilla = new ArrayList<>();

		cargarPanelBotonesBuscarCamino();
		cargarPanelResultados();
	}

	private void cargarPanelBotonesBuscarCamino() {
		_panelBotones = new JPanel();
		add(_panelBotones, BorderLayout.NORTH);
		_panelBotones.setLayout(new GridLayout(3, 1, 0, 5));
		_panelBotones.setBorder(new EmptyBorder(0, 5, 0, 5));
		_btnBuscarCaminoSinPodas = new JButton("Buscar camino sin podas");
		_panelBotones.add(_btnBuscarCaminoSinPodas);

		JPanel panel = this;
		_btnBuscarCaminoSinPodas.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if (_controlador.obtenerTamanioGrafo() != 1) {
					_simulacion = new Simulacion(_controlador, _barraDeProgreso, _textArea,
							(PanelControlesContenido) panel);
					_simulacion.execute();

				} else {
					JOptionPane.showMessageDialog(null,
							"No se puede buscar el camino, ya que no se ha cargado una grilla.", "Error",
							JOptionPane.ERROR_MESSAGE);
				}

			}
		});

		_btnBuscarCaminoConPodas = new JButton("Buscar camino con podas");
		_panelBotones.add(_btnBuscarCaminoConPodas);

		_btnBuscarCaminoConPodas.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if (_controlador.obtenerTamanioGrafo() != 1) {
					// Ejecuto Algoritmo sin poda
					_controlador.buscarCaminoConPodas();
					// Obtengo el mensaje del resultado
					_textArea.setText(_controlador.mensajeResultadoBuscarCamino());
					// Dibujar resultado en grilla
					notificarEventoAObserversGrilla();
					// Mostrar datos en Tabla de datos
					notificarEventoAObserversTabla();
				} else {
					JOptionPane.showMessageDialog(null,
							"No se puede buscar el camino, ya que no se ha cargado una grilla.", "Error",
							JOptionPane.ERROR_MESSAGE);
				}

			}
		});
		
		_btnBuscarCaminoConPodasStar = new JButton("Buscar camino con podas");
		_panelBotones.add(_btnBuscarCaminoConPodasStar);

		_btnBuscarCaminoConPodasStar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if (_controlador.obtenerTamanioGrafo() != 1) {
					_controlador.buscarCaminoConPodas();
					_textArea.setText(_controlador.mensajeResultadoBuscarCamino());
					notificarEventoAObserversGrilla();
					notificarEventoAObserversTabla();
				} else {
					JOptionPane.showMessageDialog(null,
							"No se puede buscar el camino, ya que no se ha cargado una grilla.", "Error",
							JOptionPane.ERROR_MESSAGE);
				}

			}
		});

		_barraDeProgreso = new JProgressBar();
		_panelBotones.add(_barraDeProgreso);

	}

	private void cargarPanelResultados() {
		_panelResultados = new JPanel();
		add(_panelResultados, BorderLayout.CENTER);
		_panelResultados.setLayout(new BorderLayout(5, 5));

		cargarPanelResultadosTitulo();
		cargarPanelResultadosTextArea();
	}

	private void cargarPanelResultadosTitulo() {
		_panelPanelResultadoTitulo = new JPanel();
		FlowLayout flowLayout_1 = (FlowLayout) _panelPanelResultadoTitulo.getLayout();
		flowLayout_1.setAlignment(FlowLayout.LEFT);
		_panelResultados.add(_panelPanelResultadoTitulo, BorderLayout.NORTH);

		_lblResultados = new JLabel("Resultados:");
		_lblResultados.setFont(new Font("Tahoma", Font.BOLD, 11));
		_panelPanelResultadoTitulo.add(_lblResultados);
	}

	private void cargarPanelResultadosTextArea() {
		_panelTextArea = new JPanel();
		_panelResultados.add(_panelTextArea, BorderLayout.CENTER);
		_panelTextArea.setLayout(new GridLayout(0, 1, 0, 0));
		_panelTextArea.setBorder(new EmptyBorder(0, 5, 0, 5));

		_textArea = new JTextArea();
		_textArea.setText(_controlador.mensajeResultadoBuscarCamino());
		_panelTextArea.add(_textArea);
	}

	public void agregarObserverTabla(ObserverTabla observer) {
		_observersTabla.add(observer);
	}

	public void eliminarObserverTabla(ObserverTabla observer) {
		_observersTabla.remove(observer);
	}

	private void notificarEventoAObserversTabla() {
		for (ObserverTabla observer : _observersTabla) {
			observer.actualizarTabla();
		}
	}

	public void agregarObserverGrilla(ObserverGrilla observer) {
		_observersGrilla.add(observer);
	}

	public void eliminarObserverGrilla(ObserverGrilla observer) {
		_observersGrilla.remove(observer);
	}

	void notificarEventoAObserversGrilla() {
		for (ObserverGrilla observer : _observersGrilla) {
			observer.pintarCamino();
		}
	}
}
