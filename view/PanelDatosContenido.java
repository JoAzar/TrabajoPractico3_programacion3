package view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import controlador.Controlador;
import controlador.Resultado;

@SuppressWarnings("serial")
public class PanelDatosContenido extends JPanel implements ObserverTabla {
	private JTable tablaDatos;
	private DefaultTableModel _modelResultados;
	private Controlador _controlador;

	public PanelDatosContenido(Controlador controlador) {
		_controlador = controlador;
		setLayout(new BorderLayout(0, 0));
		add(crearTabla(), BorderLayout.CENTER);
	}

	private JScrollPane crearTabla() {
		_modelResultados = new DefaultTableModel();

		agregarColumnasATabla();

		agregarContenidoATabla();

		tablaDatos = new JTable(_modelResultados);
		JScrollPane scrollPane = new JScrollPane(tablaDatos);
		scrollPane.setPreferredSize(new Dimension(100, 100));
		return scrollPane;
	}

	private void agregarColumnasATabla() {
		_modelResultados.addColumn("Tamaño");
		_modelResultados.addColumn("Tiempo Sin Podas (ms)");
		_modelResultados.addColumn("Tiempo Con Podas (ms)");
		_modelResultados.addColumn("Caminos Sin Podas");
		_modelResultados.addColumn("Caminos Con Podas");
	}

	private void agregarContenidoATabla() {
		for (Resultado r : _controlador.obtenerResultados()) {
			_modelResultados.addRow(new String[] { r.getTamanioDeLaGrilla(),
					String.valueOf(r.getTiempoDeEjecucionSinPodas()), String.valueOf(r.getTiempoDeEjecucionConPodas()),
					String.valueOf(r.getCaminosExploradosDeEjecucionSinPodas()),
					String.valueOf(r.getCaminosExploradosDeEjecucionConPodas()) });
		}

	}

	@Override
	public void actualizarTabla() {
		_modelResultados.setRowCount(0);
		for (Resultado r : _controlador.obtenerResultados()) {
			_modelResultados.addRow(new String[] { r.getTamanioDeLaGrilla(),
					String.valueOf(r.getTiempoDeEjecucionSinPodas()), String.valueOf(r.getTiempoDeEjecucionConPodas()),
					String.valueOf(r.getCaminosExploradosDeEjecucionSinPodas()),
					String.valueOf(r.getCaminosExploradosDeEjecucionConPodas()) });
		}
	}
}
