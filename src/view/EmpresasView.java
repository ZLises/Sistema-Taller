package view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import constantes.Estados;
import constantes.Largos;
import dao.EmpresaDao;
import model.Empresa;
import model.Reparacion;
import view.dialog.EditarEmpresaDialog;
import view.dialog.EmpresaDialog;
import view.dialog.ReparacionDialog;

public class EmpresasView extends JFrame{

	private JLabel titulo = new JLabel("EMPRESAS");
	private JButton boton_nueva_empresa = new JButton("Nueva Empresa");
	private JButton boton_editar_empresa = new JButton("Editar Empresa");
	private JButton boton_ver_vehi = new JButton("Ver Vehiculos");
	private JButton boton_volver = new JButton("Volver");
	
	private DefaultTableModel modeloLista = new DefaultTableModel(0,0);
	private JTable tabla = new JTable(modeloLista);
	private JScrollPane scroll = new JScrollPane(tabla);
	
	private JPanel panel_table = new JPanel();
	
	private JPanel panel_botones = new JPanel();
	
	private EmpresaDao edao = new EmpresaDao();
	
	public EmpresasView() {
		iniciarTabla();
		cargarEmpresas();
		iniciarPanel();
		iniciarEventos();
		iniciar();
	}
	private void iniciarTabla() {
		modeloLista.addColumn("ID");
		modeloLista.addColumn("NOMBRE");
		modeloLista.addColumn("ESTADO");
		
		tabla.getColumnModel().getColumn(0).setMinWidth(0);
		tabla.getColumnModel().getColumn(0).setMaxWidth(0);
		tabla.getColumnModel().getColumn(0).setWidth(0);
	}
	private void iniciarEventos() {
		boton_nueva_empresa.addActionListener(e -> {
		        new EmpresaDialog(this);
		});
		
		boton_ver_vehi.addActionListener(e -> {
			System.out.println("VER VEHI");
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
		tabla.setDefaultEditor(Object.class, null);
		tabla.getTableHeader().setReorderingAllowed(false);
		scroll.setPreferredSize(new Dimension(300,100));
		panel_table.add(scroll,BorderLayout.CENTER);
		panel_botones.setLayout(new GridLayout(3, 1, 10, 10));
		panel_botones.add(boton_nueva_empresa);
		panel_botones.add(boton_volver);
		
		this.add(panel_table, BorderLayout.NORTH);
		this.add(panel_botones, BorderLayout.CENTER);
		
	}
	private void iniciar() {
		this.setTitle("SISTEMA TALLER");
		//this.setExtendedState(JFrame.MAXIMIZED_BOTH);
		this.setSize(Largos.WIDHT,Largos.HEIGHT);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLocationRelativeTo(null);
		this.setResizable(false);
		this.setVisible(true);
	}
}
