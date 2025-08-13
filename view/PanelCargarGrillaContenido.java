package view;
import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import controlador.Controlador;

@SuppressWarnings("serial")
public class PanelCargarGrillaContenido extends JPanel {
	protected JButton _cargarArchivoButton;
	protected JFileChooser _selectorDeArchivo;
	protected JTextField _cargarArchivoTextField;
	private JButton _generarGrillaAleatoriaButton;
	private JButton _mostrarGrafoButton;
	private Controlador _controlador;
	private List<ObserverGrilla> _observers;

	public PanelCargarGrillaContenido(Controlador controlador) {
		_controlador = controlador;
		_cargarArchivoTextField = new JTextField();
		_observers = new ArrayList<>();

		setLayout(new BorderLayout(5, 5));
		setBorder(new EmptyBorder(0, 5, 5, 5));
		
		cargarGrillaDesdeArchivo();
		mostrarGrillaCargadaDesdeArchivo();
		crearGrillaAleatoria();
	}
	
	private void cargarGrillaDesdeArchivo() {
		crearBotonJson();
		_cargarArchivoButton.addActionListener(e -> {
			_selectorDeArchivo = new JFileChooser();
			int resultado = _selectorDeArchivo.showOpenDialog(null);
			if(resultado == JFileChooser.APPROVE_OPTION) {
				File archivoCargado = _selectorDeArchivo.getSelectedFile();
				
				if(archivoCargado != null) {
					String rutaAlArchivo = archivoCargado.getAbsolutePath();
					if(rutaAlArchivo.endsWith(".json")) {
						_cargarArchivoTextField.setText(rutaAlArchivo);
					}
						try{
							_controlador.cargarArchivo(rutaAlArchivo);
							JOptionPane.showMessageDialog(this, "Archivo cargado correctamente");
						}catch (Exception ex) {
							JOptionPane.showMessageDialog(this, "Error al cargar el archivo");
						}
				}else{
					JOptionPane.showMessageDialog(this, "Seleccione un archivo con el formato adecuado (.JSON)", "Error", JOptionPane.ERROR_MESSAGE);
				}
			} else {
				JOptionPane.showMessageDialog(this, "No se seleccionó ningún archivo", "Error", JOptionPane.ERROR_MESSAGE);
			}
		});
		add(_cargarArchivoButton, BorderLayout.WEST);
	}
	
	private void crearBotonJson() {
		_cargarArchivoButton = new JButton("Cargar archivo JSON");
	}

	//Agregar un botón para mostrar el grafo cargado
	private void mostrarGrillaCargadaDesdeArchivo() {
		crearBotonMostrarGrafo();
		_mostrarGrafoButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if(!_cargarArchivoTextField.getText().isEmpty() || !_cargarArchivoTextField.getText().isBlank()) {
					notificarEventoAObservers();
				}else {
					JOptionPane.showMessageDialog(null, "Primero tiene que cargar el archivo.", "Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		add(_mostrarGrafoButton, BorderLayout.EAST);
	}
	
	private void crearBotonMostrarGrafo() {
		_mostrarGrafoButton = new JButton("Mostrar Grafo Cargado");
	}

	private void crearGrillaAleatoria() {
		crearBotonGrillaAleatoria();
		_generarGrillaAleatoriaButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// Crear Grilla Aleatoria
				_controlador.crearGrillaAleatoriaConCargas();
				
				// Dibujar Grilla: Modificar titulo de panelGrilla y la grilla
				notificarEventoAObservers();
			}
		});
		add(_generarGrillaAleatoriaButton, BorderLayout.SOUTH);
	}
	
	private void crearBotonGrillaAleatoria() {
		_generarGrillaAleatoriaButton = new JButton("Generar grilla aleatoria");
	}

	public void agregarObserver(ObserverGrilla observer) {
		_observers.add(observer);
	}

	public void eliminarObserver(ObserverGrilla observer) {
		_observers.remove(observer);
	}

	private void notificarEventoAObservers() {
		for (ObserverGrilla observer : _observers) {
			observer.actualizarVista();
		}
	}

}
