package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import constantes.Largos;
import dao.RecordatorioDao;
import model.Recordatorio;
import util.Estilos;

public class MenuPrincipal extends JFrame{

	private static final long serialVersionUID = 1L;
	
	private JPanel panel_botones = new JPanel();
	private JPanel panel_recordatorio = new JPanel();
	private JPanel panel_lateral = new JPanel();
	private JPanel panel_logo = new JPanel();
	
	private JButton boton_empresas = new JButton("EMPRESAS");
	private JButton boton_vehiculos = new JButton("VEHICULOS");
	private JButton boton_recordatorios = new JButton("RECORDATORIOS");
	private JButton boton_config = new JButton("CONFIGURACION");
	private JButton boton_salir = new JButton("SALIR");
	private JLabel titulo = new JLabel("RECORDATORIOS DE HOY: ");
	
	private DefaultListModel<String> modeloLista = new DefaultListModel<>();
	private JList<String> lista = new JList<>(modeloLista);

	private JScrollPane scroll = new JScrollPane(lista);
	
	//------------
	private RecordatorioDao rdao = new RecordatorioDao();
	private ImageIcon icono = new ImageIcon( getClass().getResource("/resources/images/iconoo.png"));
	
	private ImageIcon logoPrincipal = new ImageIcon(getClass().getResource("/resources/images/principal.png"));
	private Image imagen = logoPrincipal.getImage().getScaledInstance(150,150,Image.SCALE_SMOOTH);
	private JLabel lb_logo = new JLabel(new ImageIcon(imagen));
	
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
	    boton_salir.addActionListener(e -> {
	    	this.dispose();
	    });

	}

	private void iniciar() {
		this.setTitle("SISTEMA TALLER");
		this.setSize(Largos.WIDHT,Largos.HEIGHT);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLocationRelativeTo(null);
		this.setResizable(false);
		this.setIconImage(icono.getImage());
		this.setVisible(true);
	}
	
	private void iniciarPanel() {
		this.setLayout(new BorderLayout());
		
		//this.add(lb_logo,BorderLayout.NORTH);
		
		panel_botones.setLayout(new GridLayout(8,1,10,10));
		panel_botones.add(boton_empresas);
		panel_botones.add(boton_vehiculos);
		panel_botones.add(boton_recordatorios);
		panel_botones.add(boton_config);
		panel_botones.add(boton_salir);
		
		panel_recordatorio.setLayout(new BorderLayout());
		
		lista.setVisibleRowCount(5);
		scroll.setPreferredSize(new Dimension(500,100));
		
		panel_recordatorio.add(titulo,BorderLayout.NORTH);
	    panel_recordatorio.add(scroll,BorderLayout.CENTER);

	    panel_logo.add(lb_logo);
	    panel_lateral.setLayout(new BorderLayout());
	    panel_lateral.add(panel_logo,BorderLayout.NORTH);
	    panel_lateral.add(panel_botones,BorderLayout.CENTER);
	    
	    iniciarEstetica();
	    
		this.add(panel_lateral,BorderLayout.WEST);
		this.add(panel_recordatorio,
		         BorderLayout.CENTER);
	}
	
	private void iniciarEstetica() {
		panel_recordatorio.setBackground(Estilos.NEGRO);
		
		panel_botones.setPreferredSize(new Dimension(200,0));
		panel_lateral.setBorder(BorderFactory.createEmptyBorder(45,5,5,5));
		panel_botones.setBorder(BorderFactory.createEmptyBorder(5,5,5,5));
		panel_recordatorio.setBorder( BorderFactory.createEmptyBorder(15,15,15,15));
		panel_lateral.setBackground(Estilos.NEGRO);
		panel_botones.setBackground(Estilos.NEGRO);
		panel_logo.setBackground(Estilos.NEGRO);
		
		
		Estilos.aplicarBoton(boton_empresas);
		Estilos.aplicarBoton(boton_vehiculos);
		Estilos.aplicarBoton(boton_recordatorios);
		Estilos.aplicarBoton(boton_config);
		Estilos.aplicarBoton(boton_salir);
		
		Estilos.aplicarLista(lista);
		Estilos.aplicarTitulo(titulo);
		
		
	   
	}
}
