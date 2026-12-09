package view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import constantes.Largos;
import dao.RecordatorioDao;
import model.Recordatorio;

public class MenuPrincipal extends JFrame{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private JPanel panel_botones = new JPanel();
	private JPanel panel_recordatorio = new JPanel();
	
	private JButton boton_empresas = new JButton("EMPRESAS");
	private JButton boton_vehiculos = new JButton("VEHICULOS");
	private JButton boton_recordatorios = new JButton("RECORDATORIOS");
	private JLabel titulo = new JLabel("RECORDATORIOS DE HOY: ");
	
	private DefaultListModel<String> modeloLista = new DefaultListModel<>();
	private JList<String> lista = new JList<>(modeloLista);

	private JScrollPane scroll = new JScrollPane(lista);
	
	//------------
	private RecordatorioDao rdao = new RecordatorioDao();
	
	public MenuPrincipal() {
		cargarRecordatorios();
		iniciarPanel();
		iniciarEventos();
		iniciar();
	}
	
	private void cargarRecordatorios() {
		List<Recordatorio> listaRecordatorio = new ArrayList<>();
		listaRecordatorio = rdao.obtenerPendientes();

		for(Recordatorio recordatorio : listaRecordatorio) {
			
			modeloLista.addElement("[" + recordatorio.getPatente() + "]" + " :  " + recordatorio.getDescripcion());
		}
	}
	
	private void iniciarEventos() {
	    boton_empresas.addActionListener(e -> {
	        new EmpresasView();
	        this.dispose();

	    });

	    boton_vehiculos.addActionListener(e -> {

	        new VehiculosView();
	        this.dispose();
	    });

	    boton_recordatorios.addActionListener(e -> {
	    	new RecordatoriosView();
	        this.dispose();
	    });

	}

	private void iniciar() {
		this.setTitle("SISTEMA TALLER");
		this.setSize(Largos.WIDHT,Largos.HEIGHT);
		//this.setExtendedState(JFrame.MAXIMIZED_BOTH);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLocationRelativeTo(null);
		this.setResizable(false);
		this.setVisible(true);
	}
	
	private void iniciarPanel() {
		this.setLayout(new BorderLayout());
		
		panel_botones.setLayout(new GridLayout(3, 1, 10, 10));
		panel_botones.add(boton_empresas);
		panel_botones.add(boton_vehiculos);
		panel_botones.add(boton_recordatorios);
		
		panel_recordatorio.setLayout(new BorderLayout());
		
		lista.setVisibleRowCount(5);
		scroll.setPreferredSize(new Dimension(500,100));
		
		panel_recordatorio.add(titulo,BorderLayout.NORTH);
	    panel_recordatorio.add(scroll,BorderLayout.CENTER);
	    
	    
		this.add(panel_botones,BorderLayout.NORTH);
		this.add(panel_recordatorio,BorderLayout.CENTER);
	}
}
