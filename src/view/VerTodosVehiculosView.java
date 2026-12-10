package view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

import constantes.Largos;
import constantes.Titulos;
import dao.EmpresaDao;
import dao.VehiculoDao;
import model.Empresa;
import model.Vehiculo;
import util.Estilos;

public class VerTodosVehiculosView extends JFrame{
	
	private VehiculoDao vdao = new VehiculoDao();
	private EmpresaDao edao = new EmpresaDao();
	
	private JLabel titulo = new JLabel("VEHICULOS");
	private JLabel et_empresa = new JLabel("Empresa: ");
	
	private JPanel panelGeneral = new JPanel();
	private JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER,20,10));
	private JPanel panelSuperior = new JPanel(new BorderLayout());	
	private JPanel panelFiltro = new JPanel(new FlowLayout(FlowLayout.CENTER,15,10));
	private JPanel panelTabla = new JPanel(new BorderLayout());
	
	private DefaultTableModel modelo_vehiculos = new DefaultTableModel();
	private JTable tabla_vehiculos = new JTable(modelo_vehiculos);
	private JScrollPane scroll = new JScrollPane(tabla_vehiculos);
	
	private JComboBox<Empresa> cb_empresas = new JComboBox<>();
	
	private JButton bt_buscar = new JButton("BUSCAR");
	private JButton bt_salir = new JButton("SALIR");
	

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

		panelGeneral.setLayout(new BorderLayout(15,15));

	    // ==================
	    // SUPERIOR
	    // ==================

	   
	    titulo.setHorizontalAlignment(
	            SwingConstants.CENTER
	    );

	    

	    panelFiltro.add(
	    		et_empresa
	    );

	    panelFiltro.add(cb_empresas);

	    panelFiltro.add(bt_buscar);

	    panelSuperior.add(
	            titulo,
	            BorderLayout.NORTH
	    );

	    panelSuperior.add(
	            panelFiltro,
	            BorderLayout.CENTER
	    );

	    // ==================
	    // TABLA
	    // ==================

	    tabla_vehiculos.setDefaultEditor(
	            Object.class,
	            null
	    );

	    tabla_vehiculos.getTableHeader()
	            .setReorderingAllowed(false);


	    panelTabla.add(
	            scroll,
	            BorderLayout.CENTER
	    );

	    // ==================
	    // BOTONES
	    // ==================

	    

	    bt_salir.setPreferredSize(
	            new Dimension(
	                    180,
	                    45
	            )
	    );

	    panelBotones.add(
	            bt_salir
	    );

	    // ==================
	    // FRAME
	    // ==================

	    panelGeneral.add(
	            panelSuperior,
	            BorderLayout.NORTH
	    );

	    panelGeneral.add(
	            panelTabla,
	            BorderLayout.CENTER
	    );

	    panelGeneral.add(
	            panelBotones,
	            BorderLayout.SOUTH
	    );
	    this.add(panelGeneral);
	    iniciarEstilos();
	}

	private void iniciarEstilos() {
		panelSuperior.setBackground(Estilos.NEGRO);
		panelBotones.setBackground(Estilos.GRIS);
		panelFiltro.setBackground(Estilos.GRIS);
		panelTabla.setBackground(Estilos.GRIS);
		panelGeneral.setBackground(Estilos.NEGRO);
		
		Estilos.aplicarLetra(titulo);
		Estilos.aplicarLetra(et_empresa);
		
		Estilos.aplicarComboBox(cb_empresas);
		
		Estilos.aplicarTabla(tabla_vehiculos);
		Estilos.aplicarBoton(bt_buscar);
		Estilos.aplicarBoton(bt_salir);
		
		scroll.setBorder(BorderFactory.createLineBorder(Estilos.VERDE,2));
	}
	
	private void iniciar() {
		this.setTitle(Titulos.TITULO);
		this.setSize(Largos.WIDHT,Largos.HEIGHT);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLocationRelativeTo(null);
		this.setResizable(false);
		this.setVisible(true);
	}
}
