package view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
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
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

import constantes.Estados;
import constantes.Largos;
import constantes.Titulos;
import dao.RecordatorioDao;
import dao.ReparacionDao;
import dao.VehiculoDao;
import model.Recordatorio;
import model.Reparacion;
import model.Vehiculo;
import util.Estilos;
import util.Mensajes;
import util.Recursos;
import view.dialog.RecordatorioDialog;
import view.dialog.ReparacionDialog;
import view.dialog.VehiculoDialog;

public class VehiculosView extends JFrame{
	
	//---panel de arriba
	private JPanel panel_superior = new JPanel();
	private JPanel panel_busqueda = new JPanel();
	private JButton boton_buscar = new JButton("BUSCAR");
	private JTextField tf_buscar = new JTextField();
	private JLabel etiqueta_buscar = new JLabel("Buscar Patente: ");
	
	//------------------
	//panel del centro
	private JPanel panel_centro = new JPanel();
	private JPanel panel_historial = new JPanel(new GridLayout(1,1,10,10));
	private JButton boton_editar = new JButton("EDITAR VEHICULO");
	
	//--- panel de abajo
	private JPanel panel_abajo = new JPanel();
	private JPanel panel_util = new JPanel();
	private JPanel panel_view = new JPanel();
	
	private JPanel panel_recordatorios = new JPanel(new BorderLayout());
	private JPanel panel_reparaciones =new JPanel(new BorderLayout());
	
	private JButton boton_add_reparacion = new JButton("AGREGAR REPARACION");
	private JButton boton_add_recordatorio = new JButton("AGREGAR RECORDATORIO");
	private JButton boton_nuevo_vehiculo = new JButton("NUEVO VEHICULO");
	private JButton boton_ver_todos = new JButton("VER VEHICULOS");
	private JButton boton_volver = new JButton("SALIR");
	private JButton boton_eliminar = new JButton("ELIMINAR VEHICULO");
	private JLabel lb_rep = new JLabel("HISTORIAL REPARACIONES");
	private JLabel lb_rec = new JLabel("HISTORIAL RECORDATORIOS");
	private JLabel lb_titulo_datos = new JLabel("DATOS VEHICULO: ");
	
	private JPanel panel_boton = new JPanel();
	private JPanel panel_info = new JPanel(new BorderLayout(10,10));
	private JPanel panel_datos = new JPanel();
	private JLabel lb_patente = new JLabel();
	private JLabel lb_marca = new JLabel();
	private JLabel lb_modelo = new JLabel();
	private JLabel lb_color = new JLabel();
	private JLabel lb_empresa = new JLabel();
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
		cargaLabelVacio();
		iniciarEstilos();
		iniciarEventos();
		iniciar();
	}
	
	public VehiculosView(Vehiculo vehiculo) {
		
		this.vehiculo_seleccionado = vehiculo;
		
		iniciarTablas();
		iniciarPanel();
		iniciarEstilos();
		iniciarEventos();
		
		tf_buscar.setText(vehiculo.getPatente());
		cargarLabelVehiculo(vehiculo);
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
		
		tabla_reparaciones.getColumnModel().getColumn(1).setPreferredWidth(220);
		tabla_reparaciones.getColumnModel().getColumn(2).setPreferredWidth(600);
		
		tabla_recordatorios.getColumnModel().getColumn(1).setPreferredWidth(220);
		tabla_recordatorios.getColumnModel().getColumn(2).setPreferredWidth(600);
		
		tabla_recordatorios.setDefaultEditor(Object.class,null);
		tabla_reparaciones.setDefaultEditor(Object.class,null);
		
	}
	
	private void cargarLabelVehiculo(Vehiculo vehiculo) {
		 lb_patente.setText("Patente: " + "[" +  vehiculo.getPatente() + "]");
		 lb_marca.setText("Marca: " + vehiculo.getMarca());
		 lb_modelo.setText("Modelo: " + vehiculo.getModelo());
		 lb_color.setText("Color: " + vehiculo.getColor());
		 lb_empresa.setText("Empresa: " + vehiculo.getNombreEmpresa());
	}
	private void cargaLabelVacio() {
		lb_patente.setText("Patente: [---]");
		lb_marca.setText("Marca: ---");
		lb_modelo.setText("Modelo: ---");
		lb_color.setText("Color: ---" );
		lb_empresa.setText("Empresa: ---");
	}
	
	public void cargarVehiculo(Vehiculo vehiculo) {
		
		if(vehiculo == null) {
		  Mensajes.error("No se encontro la patente");
		  return;
		}
		  
		  tf_buscar.setText("");
		  cargarLabelVehiculo(vehiculo);
		  this.vehiculo_seleccionado = vehiculo;
	}
	
	private void iniciarEventos() {
		boton_buscar.addActionListener(e -> {
	        buscarVehiculo();
		});
		boton_editar.addActionListener(e -> {
			if(vehiculo_seleccionado == null || vehiculo_seleccionado.getIdEstado() == Estados.INACTIVO) {
				Mensajes.error("No hay vehiculo seleccionado");
				return;
			}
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
		cargaLabelVacio();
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
			cargaLabelVacio();
			return;
		}
		if(vehiculo_seleccionado.getIdEstado() == Estados.INACTIVO) {
			limpiarTablas();
			Mensajes.error("Esta patente fue borrada anteriormente");
			cargaLabelVacio();
			return;
		}
		cargarLabelVehiculo(vehiculo_seleccionado);
		cargarTablaReparacion(vehiculo_seleccionado);
		cargarTablaRecordatorios(vehiculo_seleccionado);
	}

	private void iniciarPanel() {

	    this.setLayout(new BorderLayout());

	    // =======================
	    // SUPERIOR
	    // =======================

	    panel_superior.setLayout(new BorderLayout());

		    panel_busqueda.setLayout(new FlowLayout(FlowLayout.CENTER,10,10));
	
		    tf_buscar.setColumns(25);
	
		    panel_busqueda.add(etiqueta_buscar);
		    panel_busqueda.add(tf_buscar);  
		    panel_busqueda.add(boton_buscar);


	    panel_superior.add(panel_busqueda,BorderLayout.CENTER);

	    // =======================
	    // DATOS VEHICULO
	    // =======================

			    panel_datos.setLayout(new GridLayout(6,1,5,5));
		
			    panel_datos.add(lb_titulo_datos);
			    panel_datos.add(lb_patente);
			    panel_datos.add(lb_marca);
			    panel_datos.add(lb_modelo);
			    panel_datos.add(lb_color);
			    panel_datos.add(lb_empresa);
	
		    panel_info.add(panel_datos,BorderLayout.CENTER);
	
			    panel_boton.setLayout(new FlowLayout(FlowLayout.LEFT,0,15));
			    panel_boton.add(boton_editar);
		    
		    panel_info.add(panel_boton,BorderLayout.SOUTH);

	    // =======================
	    // REPARACIONES
	    // =======================

		    panel_reparaciones.add(lb_rep,BorderLayout.NORTH);
	
		    panel_reparaciones.add(scroll_reparaciones,BorderLayout.CENTER);

	    // =======================
	    // RECORDATORIOS
	    // =======================

		    panel_recordatorios.add(lb_rec,BorderLayout.NORTH);
	
		    panel_recordatorios.add(scroll_recordatorios,BorderLayout.CENTER);

	    // =======================
	    // CENTRO
	    // =======================

	    panel_centro.setLayout(new BorderLayout(10,10));

		    panel_historial.add(panel_reparaciones);
	
		    panel_historial.add(panel_recordatorios);

	    panel_centro.add(panel_info,BorderLayout.NORTH);

	    panel_centro.add(panel_historial,BorderLayout.CENTER);

	    // =======================
	    // BOTONES
	    // =======================

	    panel_abajo.setLayout(new GridLayout(1,2,10,10));
	    
	     
		    panel_util.setLayout(new FlowLayout(FlowLayout.LEFT,5,5));
		    panel_util.add(boton_add_reparacion);
		    panel_util.add(boton_add_recordatorio);
		    panel_util.add(boton_eliminar);
		    
	
		     
		    panel_view.setLayout(new FlowLayout(FlowLayout.RIGHT,5,5));
		    panel_view.add(boton_nuevo_vehiculo);
		    panel_view.add(boton_ver_todos);
		    panel_view.add(boton_volver);

	    panel_abajo.add(panel_util);
	    panel_abajo.add(panel_view);


	    // =======================
	    // FRAME
	    // =======================

	    this.add(panel_superior,BorderLayout.NORTH);

	    this.add(panel_centro,BorderLayout.CENTER);

	    this.add(panel_abajo,BorderLayout.SOUTH);
	}
	private void iniciarEstilos() {
		panel_superior.setBackground(Estilos.NEGRO);
		panel_centro.setBackground(Estilos.NEGRO);
		panel_abajo.setBackground(Estilos.NEGRO);
		panel_util.setBackground(Estilos.NEGRO);
		panel_view.setBackground(Estilos.NEGRO);
		panel_historial.setBackground(Estilos.NEGRO);
		panel_recordatorios.setBackground(Estilos.NEGRO);
		panel_reparaciones.setBackground(Estilos.NEGRO);
		panel_datos.setBackground(Estilos.GRIS);
		panel_info.setBackground(Estilos.GRIS);
		panel_busqueda.setBackground(Estilos.NEGRO);
		panel_boton.setBackground(Estilos.GRIS);
		
		Estilos.aplicarBoton(boton_add_recordatorio);
		Estilos.aplicarBoton(boton_add_reparacion);
		Estilos.aplicarBoton(boton_nuevo_vehiculo);
		Estilos.aplicarBoton(boton_ver_todos);
		Estilos.aplicarBoton(boton_volver);
		Estilos.aplicarBoton(boton_eliminar);
		Estilos.aplicarBoton(boton_editar);
		Estilos.aplicarBoton(boton_buscar);
		
		Estilos.aplicarLetra(etiqueta_buscar);
		Estilos.aplicarLetra(lb_titulo_datos);
		Estilos.aplicarLetraBlanco(lb_patente);
		Estilos.aplicarLetraBlanco(lb_marca);
		Estilos.aplicarLetraBlanco(lb_modelo);
		Estilos.aplicarLetraBlanco(lb_color);
		Estilos.aplicarLetraBlanco(lb_empresa);
		Estilos.aplicarLetra(lb_rep);
		Estilos.aplicarLetra(lb_rec);
		
		
		Estilos.aplicarTabla(tabla_recordatorios);
		Estilos.aplicarTabla(tabla_reparaciones);
		
		Estilos.aplicarTextField(tf_buscar);
	}
	
	
	private void iniciar() {
		this.setTitle(Titulos.TITULO);
		this.setSize(Largos.WIDHT,Largos.HEIGHT);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLocationRelativeTo(null);
		this.setResizable(false);
		Recursos.aplicarIconoVentana(this, Recursos.getRutaIcono());
		this.setVisible(true);
	}
	
	private void limpiarTablas() {
		modelo_reparaciones.setRowCount(0);
		modelo_recordatorios.setRowCount(0);
	}
	
	
}
