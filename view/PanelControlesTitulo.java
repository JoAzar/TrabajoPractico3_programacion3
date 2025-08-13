package view;

import java.awt.FlowLayout;
import java.awt.Font;

import javax.swing.JLabel;
import javax.swing.JPanel;

@SuppressWarnings("serial")
public class PanelControlesTitulo extends JPanel {
	private JLabel _tituloLabel;

	public PanelControlesTitulo() {
		FlowLayout flowLayout = (FlowLayout) this.getLayout();
		flowLayout.setAlignment(FlowLayout.LEFT);

		_tituloLabel = new JLabel("Controles:");
		_tituloLabel.setFont(new Font("Tahoma", Font.BOLD, 11));
		add(_tituloLabel);
	}
}
