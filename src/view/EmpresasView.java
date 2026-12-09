package view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

import constantes.Estados;
import constantes.Largos;
import dao.EmpresaDao;
import model.Empresa;
import model.Reparacion;
import util.Estilos;
import view.dialog.EditarEmpresaDialog;
import view.dialog.EmpresaDialog;
import view.dialog.ReparacionDialog;

public class EmpresasView extends JFrame{

	private JLabel titulo = new JLabel("EMPRESAS");
	private JButton boton_nueva_empresa = new JButton("NUEVA EMPRESA");
	private JButton boton_volver = new JButton("VOLVER");
	
	private DefaultTableModel modeloLista = new DefaultTableModel(0,0);
	private JTable tabla = new JTable(modeloLista);
	private JScrollPane scroll = new JScrollPane(tabla);
	
	private JPanel panel_table = new JPanel();
	private JPanel panel_botones = new JPanel();
	
	private EmpresaDao edao = new EmpresaDao();
	
	private ImageIcon icono = new ImageIcon( getClass().getResource("/resources/images/iconoo.png"));
	
	public EmpresasView() {
		iniciarTabla();
		cargarEmpresas();
		iniciarPanel();
		iniciarEstilos();
		iniciarEventos();
		iniciar();
	}
	private void iniciarEstilos() {
		Estilos.aplicarTabla(tabla);
		Estilos.aplicarBoton(boton_nueva_empresa);
		Estilos.aplicarBoton(boton_volver);
		Estilos.aplicarTitulo(titulo);
		
		
		panel_table.setBackground(Estilos.GRIS);
		panel_botones.setBackground(Estilos.GRIS);
		
		scroll.setBorder(BorderFactory.createLineBorder(Estilos.VERDE,2));
		
		
		boton_nueva_empresa.setPreferredSize(new Dimension(180, 45));

		boton_volver.setPreferredSize(new Dimension(180, 45));
		
		scroll.setPreferredSize(new Dimension(0, 350));
		
		panel_table.setBorder(BorderFactory.createEmptyBorder(20,100,20,100));
		
		Estilos.ocultarColumna(tabla, 0);
	}
	private void iniciarTabla() {
		modeloLista.addColumn("ID");
		modeloLista.addColumn("NOMBRE EMPRESA");
		modeloLista.addColumn("ESTADO");
		
		tabla.setDefaultEditor(Object.class,null);
	}
	private void iniciarEventos() {
		boton_nueva_empresa.addActionListener(e -> {
		        new EmpresaDialog(this);
		});
		
		boton_volver.addActionListener(e -> {
			new MenuPrincipal();
			this.dispose();
		});
		
		tabla.addMouseListener(new MouseAdapter() {

		    @Override
		    public void mouseClicked(MouseEvent e) {

		        if(e.getClickCount() == 2) {

		        	
		        	int fila = tabla.getSelectedRow();

		        	int idEmpresa = (int) tabla.getValueAt( fila, 0 );

		        	Empresa empresa = edao.obtenerPorId(idEmpresa);

		        	new EditarEmpresaDialog(obtenerView(), empresa);
		        }
		    }

		});
	}
	
	private EmpresasView obtenerView() {
		return this;
	}
	public void cargarEmpresas() {
		List<Empresa> lista_empresas = edao.obtenerTodas();
		
		modeloLista.setRowCount(0);
		
		for(Empresa empresa : lista_empresas) {
			modeloLista.addRow(new Object[] {empresa.getIdEmpresa(),empresa.getNombre(),Estados.getEstado(empresa.getIdEstado())});
		}
	}
	private void iniciarPanel() {
		this.setLayout(new BorderLayout());

	    panel_table.setLayout(new BorderLayout());

	    panel_table.add(titulo,BorderLayout.NORTH);

	    panel_table.add(scroll,BorderLayout.CENTER);

	    panel_botones.setLayout(new FlowLayout(FlowLayout.CENTER,15,20));

	    panel_botones.add(boton_nueva_empresa);

	    panel_botones.add(boton_volver);
	    
	    titulo.setHorizontalAlignment(SwingConstants.CENTER);
	    
	    this.add( panel_table,BorderLayout.CENTER);

	    this.add(panel_botones,BorderLayout.SOUTH);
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
	
}
