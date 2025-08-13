package main;

import java.awt.EventQueue;

import javax.swing.JOptionPane;
import javax.swing.UIManager;

import controlador.Controlador;
import graph.GrafoDirigido;
import view.VistaPrincipal;

public class Main {

	public static void main(String[] args) {
		aplicarLookAndFeel();
		lanzarVista();
	}

	private static void aplicarLookAndFeel() {
		try {
			UIManager.setLookAndFeel("com.jtattoo.plaf.graphite.GraphiteLookAndFeel");
		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null,
					"No se pudo cargar el estilo visual personalizado.\nSe usará el predeterminado.",
					"Error de apariencia", JOptionPane.WARNING_MESSAGE);
		}
	}

	private static void lanzarVista() {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Controlador controlador = new Controlador();
					VistaPrincipal vista = new VistaPrincipal(controlador);

					vista._frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

}
