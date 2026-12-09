package view;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import constantes.Estados;
import constantes.Largos;
import dao.RecordatorioDao;
import dao.ReparacionDao;
import dao.VehiculoDao;
import model.Recordatorio;
import model.Reparacion;
import model.Vehiculo;
import util.Mensajes;
import view.dialog.RecordatorioDialog;
import view.dialog.ReparacionDialog;
import view.dialog.VehiculoDialog;

public class VehiculosView extends JFrame{
	
	//---panel de arriba
	private JPanel panel_superior = new JPanel();
	private JButton boton_buscar = new JButton("Buscar");
	private JTextField tf_buscar = new JTextField();
	private JLabel titulo = new JLabel("Vehiculos");
	private JLabel etiqueta_buscar = new JLabel("Buscar Patente: ");
	//------------------
	//panel del centro
	private JPanel panel_centro = new JPanel();
	private JButton boton_editar = new JButton("Editar");
	private JLabel etiqueta_datos = new JLabel("Sin datos de vehiculo para mostrar");
	
	//--- panel de abajo
	private JPanel panel_abajo = new JPanel();
	private JButton boton_add_reparacion = new JButton("Agregar Reparacion");
	private JButton boton_add_recordatorio = new JButton("Agregar Recordatorio");
	private JButton boton_nuevo_vehiculo = new JButton("Nuevo Vehiculo");
	private JButton boton_ver_todos = new JButton("Ver Todos los Vehiculos");
	private JButton boton_volver = new JButton("Volver");
	private JButton boton_eliminar = new JButton("Eliminar");
	//------------------

	private VehiculoDao vdao = new VehiculoDao();
	private Vehiculo vehiculo_seleccionado;
	
	//aca vienen las tablas
	private DefaultTableModel modelo_reparaciones = new DefaultTableModel();
	private JTable tabla_reparaciones = new JTable(modelo_reparaciones);
	private JScrollPane scroll_reparaciones = new JScrollPane(tabla_reparaciones);
	
	
	private DefaultTableModel modelo_recordatorios = new DefaultTableModel();
	private JTable tabla_recordatorios = new JTable(modelo_recordatorios);
	private JScrollPane scroll_recordatorios = new JScrollPane(tabla_recordatorios);
	
	//dao
	private ReparacionDao rdao = new ReparacionDao();
	private RecordatorioDao recordao = new RecordatorioDao();
	
	public VehiculosView() {
		iniciarTablas();
		iniciarPanel();
		iniciarEventos();
		iniciar();
	}
	
	public VehiculosView(Vehiculo vehiculo) {
		
		this.vehiculo_seleccionado = vehiculo;
		
		iniciarTablas();
		iniciarPanel();
		iniciarEventos();
		
		tf_buscar.setText(vehiculo.getPatente());
		etiqueta_datos.setText("PATENTE: " + vehiculo.getPatente()
		+ " COLOR: " + vehiculo.getColor()
		+ " EMPRESA: " + vehiculo.getNombreEmpresa()
		+ " MARCA: " + vehiculo.getMarca()
		+ " MODELO: " + vehiculo.getModelo());
		cargarTablaReparacion(vehiculo);
		cargarTablaRecordatorios(vehiculo);
		
		iniciar();
	}
	
	public void cargarTablaReparacion(Vehiculo vehiculo) {
		if(vehiculo == null) return;
		modelo_reparaciones.setRowCount(0);
		for(Reparacion reparacion : rdao.obtenerTodoDeVehiculo(vehiculo.getIdVehiculo())) {
			modelo_reparaciones.addRow(new Object[] {reparacion.getIdReparacion(),reparacion.getFechaReparacion(),reparacion.getDescripcion()} );
		}
	}
	public void cargarTablaRecordatorios(Vehiculo vehiculo) {
		if(vehiculo == null) return;
		modelo_recordatorios.setRowCount(0);
		
		for(Recordatorio recordatorio : recordao.obtenerTodoDeVehiculo(vehiculo.getIdVehiculo())) {
			modelo_recordatorios.addRow(new Object[] {recordatorio.getIdRecordatorio(), recordatorio.getFechaRecordar(),recordatorio.getDescripcion()} );
		}
		
	}
	
	private void iniciarTablas() {
		modelo_reparaciones.addColumn("ID");
		modelo_reparaciones.addColumn("Fecha Reparacion");
		modelo_reparaciones.addColumn("Reparacion");
		
		modelo_recordatorios.addColumn("ID");
		modelo_recordatorios.addColumn("Fecha a Recordar");
		modelo_recordatorios.addColumn("Recordatorio");
		
		tabla_reparaciones.getColumnModel().getColumn(0).setMinWidth(0);
		tabla_reparaciones.getColumnModel().getColumn(0).setMaxWidth(0);
		tabla_reparaciones.getColumnModel().getColumn(0).setWidth(0);
		
		tabla_recordatorios.getColumnModel().getColumn(0).setMinWidth(0);
		tabla_recordatorios.getColumnModel().getColumn(0).setMaxWidth(0);
		tabla_recordatorios.getColumnModel().getColumn(0).setWidth(0);
		
	}
	
	public void cargarVehiculo(Vehiculo vehiculo) {
		
		if(vehiculo == null) {
		  Mensajes.error("No se encontro la patente");
		  return;
		}
		  
		  tf_buscar.setText("");
		  etiqueta_datos.setText("PATENTE: " + vehiculo.getPatente()
					+ " COLOR: " + vehiculo.getColor()
					+ " EMPRESA: " + vehiculo.getNombreEmpresa()
					+ " MARCA: " + vehiculo.getMarca()
					+ " MODELO: " + vehiculo.getModelo());
		  this.vehiculo_seleccionado = vehiculo;
	}
	
	private void iniciarEventos() {
		boton_buscar.addActionListener(e -> {
	        buscarVehiculo();
		});
		boton_editar.addActionListener(e -> {
			if(vehiculo_seleccionado == null || vehiculo_seleccionado.getIdEstado() == Estados.INACTIVO) return;
			System.out.println("EMPRESA: " + vehiculo_seleccionado.getNombreEmpresa());
			new VehiculoDialog(this,vehiculo_seleccionado);
		});
		
		
		boton_add_reparacion.addActionListener(e -> {
			if(vehiculo_seleccionado == null) {
				Mensajes.error("No hay vehiculo seleccionado");
				return;
			}
			new ReparacionDialog(this, vehiculo_seleccionado);
		});
		boton_add_recordatorio.addActionListener(e -> {
			if(vehiculo_seleccionado == null) {
				Mensajes.error("No hay vehiculo seleccionado");
				return;
			}
			new RecordatorioDialog(this, vehiculo_seleccionado);
		});
		
		boton_nuevo_vehiculo.addActionListener(e -> {
			new VehiculoDialog(this);
		});
		boton_eliminar.addActionListener(e -> {
			eliminarVehiculo();
		});
		boton_volver.addActionListener(e -> {
			new MenuPrincipal();
			this.dispose();
		});
		boton_ver_todos.addActionListener(e -> {
			new VerTodosVehiculosView();
			this.dispose();
		});
		
		tabla_reparaciones.addMouseListener(new MouseAdapter() {

		    @Override
		    public void mouseClicked(MouseEvent e) {

		        if(e.getClickCount() == 2) {

		        	
		        	int fila = tabla_reparaciones.getSelectedRow();

		        	int idReparacion = (int) tabla_reparaciones.getValueAt( fila, 0 );

		        	Reparacion reparacion = rdao.obtenerPorId(idReparacion);

		        	new ReparacionDialog(obtenerView(), reparacion);
		        }
		    }
		});
		tabla_recordatorios.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mouseClicked(MouseEvent e) {
				
				if(e.getClickCount() == 2) {
					int fila = tabla_recordatorios.getSelectedRow();
					
					int idRecordatorio = (int) tabla_recordatorios.getValueAt( fila, 0 );
					Recordatorio recordatorio = recordao.obtenerPorId(idRecordatorio);
					
					new RecordatorioDialog(obtenerView(), recordatorio);
				}
			}
		});
	}
	private VehiculosView obtenerView() {
		return this;
	}
	
	private void eliminarVehiculo() {
		if(vehiculo_seleccionado == null) {
			Mensajes.error("No hay vehiculo seleccionado");
			return;
		}
		if(vehiculo_seleccionado.getIdEstado() == Estados.INACTIVO) {
			Mensajes.error("Vehiculo :" + vehiculo_seleccionado.getPatente() + " ya fue eliminado");
			return;
		}
		if(Mensajes.confirmar("Desea eliminar " + vehiculo_seleccionado.getPatente() + " ?") == false) {
			return;
		}
		vdao.darDeBaja(vehiculo_seleccionado.getIdVehiculo());
		tf_buscar.setText("");
		Mensajes.informacion("El vehiculo " + vehiculo_seleccionado.getPatente() + " fue eliminado");
		vehiculo_seleccionado = null;
		etiqueta_datos.setText("Sin datos de vehiculo para mostrar");
		limpiarTablas();
	}
	
	private void buscarVehiculo() {
		if(tf_buscar.getText().trim().length() > Largos.LARGO_PATENTE) {
			limpiarTablas();
			Mensajes.error("Excede los caracteres de busqueda");
			return;
		}
	    vehiculo_seleccionado = vdao.buscarPorPatente(tf_buscar.getText());
		if(vehiculo_seleccionado == null) {
			limpiarTablas();
			Mensajes.error("No se encontro la patente");
			etiqueta_datos.setText("Sin datos de vehiculo para mostrar");
			return;
		}
		if(vehiculo_seleccionado.getIdEstado() == Estados.INACTIVO) {
			limpiarTablas();
			Mensajes.error("Esta patente fue borrada anteriormente");
			etiqueta_datos.setText("Sin datos de vehiculo para mostrar");
			return;
		}
		etiqueta_datos.setText("PATENTE: " + vehiculo_seleccionado.getPatente()
		+ " COLOR: " + vehiculo_seleccionado.getColor()
		+ " EMPRESA: " + vehiculo_seleccionado.getNombreEmpresa()
		+ " MARCA: " + vehiculo_seleccionado.getMarca()
		+ " MODELO: " + vehiculo_seleccionado.getModelo());
		cargarTablaReparacion(vehiculo_seleccionado);
		cargarTablaRecordatorios(vehiculo_seleccionado);
	}
	
	private void iniciarPanel() {
		this.setLayout(new BorderLayout());
		panel_superior.setLayout(new GridLayout(2, 3, 10, 10));
		panel_superior.add(titulo);
		panel_superior.add(etiqueta_buscar);
		panel_superior.add(tf_buscar);
		panel_superior.add(boton_buscar);
		
		
		panel_centro.setLayout(new GridLayout(4, 1, 10, 10));
		panel_centro.add(etiqueta_datos);
		tabla_reparaciones.setDefaultEditor(Object.class, null);
		tabla_reparaciones.getTableHeader().setReorderingAllowed(false);
		tabla_recordatorios.setDefaultEditor(Object.class, null);
		tabla_recordatorios.getTableHeader().setReorderingAllowed(false);
		panel_centro.add(scroll_reparaciones);
		panel_centro.add(scroll_recordatorios);
		panel_centro.add(boton_editar);
		
		panel_abajo.setLayout(new GridLayout(2,3,10,10));
		
		panel_abajo.add(boton_add_recordatorio);
		panel_abajo.add(boton_add_reparacion);
		panel_abajo.add(boton_eliminar);
		
		panel_abajo.add(boton_ver_todos);
		panel_abajo.add(boton_volver);
		panel_abajo.add(boton_nuevo_vehiculo);
		
		this.add(panel_superior, BorderLayout.NORTH);
		this.add(panel_centro, BorderLayout.CENTER);
		this.add(panel_abajo,BorderLayout.SOUTH);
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
	
	private void limpiarTablas() {
		modelo_reparaciones.setRowCount(0);
		modelo_recordatorios.setRowCount(0);
	}
	
}
