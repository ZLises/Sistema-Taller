package util;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.UIManager;

public class Estilos {
	private static final Font FUENTE_LETRA =new Font("Segoe UI",Font.PLAIN,20);
	private static final Font FUENTE_TITULO = new Font("Segoe UI",Font.BOLD,22);
	public static final Color NEGRO = new Color(25,25,25);
	public static final Color GRIS = new Color(40,40,40);
	public static final Color VERDE = new Color(181,230,29);
	public static final Color ROJO_FLUOR = new Color(255,0,102);
	public static final Color BLANCO = new Color(255,255,255);
	
	public static void aplicarTitulo(JLabel label) {

	    label.setForeground(VERDE);

	    label.setFont(FUENTE_TITULO);
	}
	
	public static void aplicarLetra(JLabel label) {
		
		label.setForeground(VERDE);
		
		label.setFont(FUENTE_LETRA);
	}
	public static void aplicarBoton(JButton boton) {
		
		boton.setFocusPainted(false);
		boton.setFocusable(false);

		boton.setContentAreaFilled(false);
		boton.setOpaque(true);

		boton.setBackground(Estilos.NEGRO);
		boton.setForeground(Estilos.VERDE);

		boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
		
		boton.setBorder(BorderFactory.createLineBorder(Estilos.VERDE,2));
	}

	public static void aplicarTabla(JTable tabla) {

	    tabla.setBackground(GRIS);

	    tabla.setForeground(BLANCO);

	    tabla.setSelectionBackground(VERDE);

	    tabla.setSelectionForeground(NEGRO);

	    tabla.setGridColor(NEGRO);

	    tabla.setRowHeight(28);

	    tabla.setShowGrid(false);

	    tabla.setFillsViewportHeight(true);

	    tabla.setFont(FUENTE_LETRA);

	    tabla.getTableHeader().setBackground(NEGRO);

	    tabla.getTableHeader().setForeground(VERDE);

	    tabla.getTableHeader().setFont(FUENTE_LETRA);

	    tabla.getTableHeader().setReorderingAllowed(false);
	    
	    tabla.setShowGrid(false);

	    tabla.setShowVerticalLines(false);
	    
	    tabla.setIntercellSpacing(
	            new Dimension(0,0)
	    );
	    tabla.getTableHeader().setBorder(
	            BorderFactory.createEmptyBorder()
	    );
	    tabla.getTableHeader().setOpaque(false);
	    
	    tabla.getTableHeader().setBackground(NEGRO);

	    tabla.getTableHeader().setBackground(GRIS);
	}
	
	public static void ocultarColumna(
	        JTable tabla,
	        int columna) {

	    tabla.getColumnModel()
	         .getColumn(columna)
	         .setMinWidth(0);

	    tabla.getColumnModel()
	         .getColumn(columna)
	         .setMaxWidth(0);

	    tabla.getColumnModel()
	         .getColumn(columna)
	         .setWidth(0);
	}
	
	public static void aplicarLista(JList<?> lista) {

	    lista.setBackground(GRIS);

	    lista.setForeground(BLANCO);

	    lista.setSelectionBackground(VERDE);

	    lista.setSelectionForeground(NEGRO);

	    lista.setFont(FUENTE_LETRA);

	    lista.setFixedCellHeight(30);
	}
	
	public static void aplicarTextField(JTextField textField) {

	    textField.setBackground(GRIS);

	    textField.setForeground(BLANCO);

	    textField.setCaretColor(VERDE);

	    textField.setFont(FUENTE_LETRA);

	    textField.setBorder(
	            BorderFactory.createLineBorder(
	                    VERDE,
	                    2
	            )
	    );
	}
}
