package view;

import java.awt.Color;
import java.awt.GridBagLayout;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Celda extends JPanel {
	private JLabel _carga;

	public Celda(int carga) {
		setBorder(BorderFactory.createLineBorder(Color.BLACK));
		setLayout(new GridBagLayout()); // Para centrar el texto
		asignarColor(carga);
		_carga = new JLabel(String.valueOf(carga));
		add(_carga);
	}

	private void asignarColor(int carga) {
		if (carga == 1) {
			setBackground(Color.GREEN);
		} else {
			setBackground(Color.RED);
		}
	}

	public void pintarCeldaQuePerteneceACamino() {
		setBackground(Color.YELLOW);
	}
}
