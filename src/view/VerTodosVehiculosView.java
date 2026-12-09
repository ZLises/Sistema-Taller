package view;

import java.awt.BorderLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import constantes.Largos;
import dao.EmpresaDao;
import dao.VehiculoDao;
import model.Empresa;
import model.Vehiculo;

public class VerTodosVehiculosView extends JFrame{
	
	private VehiculoDao vdao = new VehiculoDao();
	private EmpresaDao edao = new EmpresaDao();
	
	private JLabel titulo = new JLabel("Todos los vehiculos");
	
	private JPanel panel_busqueda = new JPanel();
	private JPanel panel_detalles = new JPanel();
	
	private DefaultTableModel modelo_vehiculos = new DefaultTableModel();
	private JTable tabla_vehiculos = new JTable(modelo_vehiculos);
	private JScrollPane scroll = new JScrollPane(tabla_vehiculos);
	
	private JComboBox<Empresa> cb_empresas = new JComboBox<>();
	
	private JButton bt_buscar = new JButton("Buscar");
	private JButton bt_salir = new JButton("Volver");
	

	public VerTodosVehiculosView() {
		iniciarTabla();
		iniciarComboBox();
		cargarVehiculos(vdao.obtenerTodos());
		iniciarComponentes();
		iniciarEventos();
		iniciar();
	}
	private void iniciarComboBox() {
		Empresa empresa_nula = new Empresa();
		empresa_nula.setNombre("Todos");
		cb_empresas.addItem(empresa_nula);

		for(Empresa empresa : edao.obtenerTodas()) {
			cb_empresas.addItem(empresa);
		}
	}
	
	private void iniciarTabla() {
		modelo_vehiculos.addColumn("ID");
		modelo_vehiculos.addColumn("Patente");
		modelo_vehiculos.addColumn("Empresa");
		modelo_vehiculos.addColumn("Marca");
		modelo_vehiculos.addColumn("Modelo");
		modelo_vehiculos.addColumn("Color");
		
		tabla_vehiculos.getColumnModel().getColumn(0).setMinWidth(0);
		tabla_vehiculos.getColumnModel().getColumn(0).setMaxWidth(0);
		tabla_vehiculos.getColumnModel().getColumn(0).setWidth(0);
	}

	public void limpiarComboBox() {
		cb_empresas.setSelectedItem("Todos");
	}
	public void cargarVehiculos(List<Vehiculo> lista_vehiculos) {
		limpiarTabla();

		for(Vehiculo vehiculo : lista_vehiculos) {
			modelo_vehiculos.addRow(new Object[] {vehiculo.getIdVehiculo(),
													vehiculo.getPatente(),
													vehiculo.getNombreEmpresa(),
													vehiculo.getMarca(),
													vehiculo.getModelo(),
													vehiculo.getColor()} );
		}
	}
	
	private void limpiarTabla() {
		modelo_vehiculos.setRowCount(0);
	}
	
	private void iniciarEventos() {
		bt_buscar.addActionListener(e -> {
			buscarVehiculo();
		});
		bt_salir.addActionListener(e -> {
			new MenuPrincipal();
			this.dispose();
		});
		
		tabla_vehiculos.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mouseClicked(MouseEvent e) {
				
				if(e.getClickCount() == 2) {
					int fila = tabla_vehiculos.getSelectedRow();
					
					int idVehiculo = (int) tabla_vehiculos.getValueAt( fila, 0 );
					Vehiculo vehiculo = vdao.buscarPorId(idVehiculo);
					
					new VehiculosView(vehiculo);
					obtenerView().dispose();
				}
			}
		});
		
	}
	private VerTodosVehiculosView obtenerView() {
		return this;
	}
	
	private void buscarVehiculo() {
		Empresa empresaSeleccionada = (Empresa)cb_empresas.getSelectedItem();
		if(empresaSeleccionada.getNombre() == "Todos") {
			cargarVehiculos(vdao.obtenerTodos());
		}else {
			cargarVehiculos(vdao.buscarPorEmpresa(empresaSeleccionada.getIdEmpresa()));
		}
		
		
	}

	private void iniciarComponentes() {
		this.setLayout(new BorderLayout());
		
		panel_busqueda.add(titulo);
		panel_busqueda.add(cb_empresas);
		panel_busqueda.add(bt_buscar);

		
		tabla_vehiculos.setDefaultEditor(Object.class, null);
		tabla_vehiculos.getTableHeader().setReorderingAllowed(false);
		
		panel_detalles.setLayout(new BorderLayout());
		panel_detalles.add(scroll, BorderLayout.CENTER);
		panel_detalles.add(bt_salir, BorderLayout.SOUTH);
		
		this.add(panel_busqueda,BorderLayout.NORTH);
		this.add(panel_detalles,BorderLayout.SOUTH);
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
