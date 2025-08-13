package view;

import java.awt.FlowLayout;
import java.awt.Font;

import javax.swing.JLabel;
import javax.swing.JPanel;

@SuppressWarnings("serial")
public class PanelCargarGrillaTitulo extends JPanel {
	private JLabel _tituloLabel;

	public PanelCargarGrillaTitulo() {
		FlowLayout flowLayout = (FlowLayout) this.getLayout();
		flowLayout.setAlignment(FlowLayout.LEFT);

		_tituloLabel = new JLabel("Cargar Grilla:");
		_tituloLabel.setFont(new Font("Tahoma", Font.BOLD, 11));
		add(_tituloLabel);
	}
}
