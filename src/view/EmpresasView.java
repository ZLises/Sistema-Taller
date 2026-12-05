package view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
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
import view.dialog.EditarEmpresaDialog;
import view.dialog.EmpresaDialog;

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
		modeloLista.addColumn("NOMBRE");
		modeloLista.addColumn("ESTADO");
		modeloLista.addColumn("ID");
		
	}
	private void iniciarEventos() {
		// TODO Auto-generated method stub
		boton_nueva_empresa.addActionListener(e -> {
		        new EmpresaDialog(this);
		});
		
		boton_editar_empresa.addActionListener(e -> {
			int filaSeleccionada = tabla.getSelectedRow();
			if(filaSeleccionada == -1) {
				return;
			}
			
			int idEmpresa = (int) tabla.getValueAt(filaSeleccionada, 2);
			Empresa empresa = edao.obtenerPorId(idEmpresa);

			new EditarEmpresaDialog(this, empresa);
			
		});
		
		
		boton_ver_vehi.addActionListener(e -> {
			System.out.println("VER VEHI");
		});
		
		boton_volver.addActionListener(e -> {
			new MenuPrincipal();
			this.dispose();
		});
	}
	public void cargarEmpresas() {
		List<Empresa> lista_empresas = edao.obtenerTodas();
		
		modeloLista.setRowCount(0);
		
		for(Empresa empresa : lista_empresas) {
			modeloLista.addRow(new Object[] {empresa.getNombre(),Estados.getEstado(empresa.getIdEstado()), empresa.getIdEmpresa()});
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
		panel_botones.add(boton_editar_empresa);
		panel_botones.add(boton_nueva_empresa);
		panel_botones.add(boton_ver_vehi);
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
