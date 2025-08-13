package view;

import javax.swing.JProgressBar;
import javax.swing.JTextArea;
import javax.swing.SwingWorker;

import controlador.Controlador;

public class Simulacion extends SwingWorker<Boolean, Object> {
	private JProgressBar _barraDeProgreso;
	private Controlador _controlador;
	private JTextArea _textArea;
	private PanelControlesContenido _panel;

	Simulacion(Controlador controlador, JProgressBar barraDeProgreso, JTextArea textArea,
			PanelControlesContenido panel) {
		_barraDeProgreso = barraDeProgreso;
		_controlador = controlador;
		_textArea = textArea;
		_panel = panel;
	}

	@Override
	public Boolean doInBackground() {
		_barraDeProgreso.setIndeterminate(true);

		// Proceso Costoso
		_controlador.buscarCaminoSinPodas();

		return true;
	}

	@Override
	public void done() {
//		try {
//			if (this.isCancelled() == false) {
//				//
//				_barraDeProgreso.setIndeterminate(false);
//			}
//		} catch (InterruptedException e) {
//			// Interrrumpido mientras se esperaban resultados
//		} catch (ExecutionException e) {
//			// Error mientras se hacía el calculo
//		}
		_textArea.setText(_controlador.mensajeResultadoBuscarCamino());
		_panel.notificarEventoAObserversGrilla();
		_barraDeProgreso.setIndeterminate(false);
	}

}