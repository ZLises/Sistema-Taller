package view.dialog;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.time.LocalDate;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import constantes.Estados;
import constantes.Largos;
import dao.ReparacionDao;
import dao.VehiculoDao;
import model.Reparacion;
import model.Vehiculo;
import util.Estilos;
import util.Mensajes;
import view.VehiculosView;

public class ReparacionDialog extends JDialog{

	private Vehiculo vehiculo;
	
	private JLabel et_info_vehiculo = new JLabel();
	private JLabel et_fecha = new JLabel("Fecha Reparacion: ");
	private JLabel et_descripcion = new JLabel("Descripcion: ");
	
	private JTextArea ta_descripcion = new JTextArea();
	private JScrollPane scroll = new JScrollPane();
	
	private JButton bt_guardar = new JButton("Guardar");
	private JButton bt_cancelar = new JButton("Cancelar");
	private JButton bt_eliminar = new JButton("Eliminar");
	
	private JPanel panel_general = new JPanel();
	private JPanel panel_formulario = new JPanel();
	private JPanel panel_botones = new JPanel();
	private JPanel panel_descripciones = new JPanel();
	
	private VehiculosView parent = null;
	private ReparacionDao rdao = new ReparacionDao();
	private VehiculoDao vdao = new VehiculoDao();
	private Reparacion reparacion_editar = new Reparacion();
	
	public ReparacionDialog(VehiculosView parent, Vehiculo vehiculo) {
		super(parent,true);
		this.vehiculo = vehiculo;
		this.parent = parent;
		
		bt_eliminar.setVisible(false);
		iniciarComponentes();
        iniciarEventos();
        setTitle("Agregar Reparacion");
        setSize(Largos.WIDHT_DIALOG,Largos.HEIGHT_DIALOG);
        setLocationRelativeTo(parent);
        setVisible(true);
	}
	
	public ReparacionDialog(VehiculosView parent, Reparacion reparacion) {
		super(parent,true);
		this.parent = parent;
		this.vehiculo = vdao.buscarPorPatente(reparacion.getPatente());
		this.reparacion_editar = reparacion;
		
		ta_descripcion.setText(reparacion.getDescripcion());
		
		iniciarComponentes();
		iniciarEventosEditar();
		setTitle("Editar Reparacion");
		setSize(Largos.WIDHT_DIALOG,Largos.HEIGHT_DIALOG);
		setLocationRelativeTo(parent);
		setVisible(true);
	}
	private void iniciarEventosEditar() {
		// TODO Auto-generated method stub
		bt_cancelar.addActionListener(e -> {
	        this.dispose();
	    });
		bt_guardar.addActionListener(e -> {
			if(editarReparacion()) {
				this.dispose();
			}
		});
		bt_eliminar.addActionListener(e -> {
			if(eliminarReparacion()) {
				this.dispose();
			}
		});
	}
	
	
	private boolean editarReparacion() {
		
		String descripcion = ta_descripcion.getText().trim();
		if(descripcion.isEmpty()) {
			Mensajes.error("Debe ingresar una descripción");
			return false;
		}
		if(descripcion.length()>Largos.LARGO_DESCRIPCION_REPARACION) {
			Mensajes.error("Descripcion demasiado larga");
			return false;
		}
		reparacion_editar.setDescripcion(descripcion);
		
		if(Mensajes.confirmar("Seguro que desea editar?") == false) {
			return false;
		}
		
		rdao.actualizarDescripcion(reparacion_editar);
		
		parent.cargarTablaReparacion(vehiculo);
		Mensajes.informacion("La reparacion fue editada exitosamente");
		return true;
	}

	private void iniciarEventos() {
		// TODO Auto-generated method stub
		bt_cancelar.addActionListener(e -> {
	        this.dispose();
	    });
		bt_guardar.addActionListener(e -> {
			if(guardarReparacion()) {
				this.dispose();
			}
		});
	}
	private boolean eliminarReparacion() {
		// TODO Auto-generated method stub
		if(Mensajes.confirmar("Seguro que desea eliminar la reparacion?") == false) {
			return false;
		}
		
		rdao.darDeBaja(reparacion_editar.getIdReparacion());
		parent.cargarTablaReparacion(vehiculo);
		Mensajes.informacion("Reparacion fue eliminada exitosamente");
		return true;
	}

	private boolean guardarReparacion() {
		String descripcion = ta_descripcion.getText().trim();
		if(descripcion.isEmpty()) {
			Mensajes.error("Debe ingresar una descripción");
			return false;
		}
		if(descripcion.length()>Largos.LARGO_DESCRIPCION_REPARACION) {
			Mensajes.error("Descripcion demasiado larga");
			return false;
		}
		Reparacion reparacion = new Reparacion();
		
		reparacion.setIdVehiculo(vehiculo.getIdVehiculo());
		reparacion.setDescripcion(descripcion);
		reparacion.setPatente(vehiculo.getPatente());
		reparacion.setIdEstado(Estados.ACTIVO);
		reparacion.setFechaReparacion(LocalDate.now());
		
		rdao.insertar(reparacion);
		parent.cargarTablaReparacion(vehiculo);
		Mensajes.informacion("La reparacion fue agregada exitosamente");
		return true;
	}
	private void iniciarComponentes() {
		// TODO Auto-generated method stub
		panel_general.setLayout(new BorderLayout());
		
		et_info_vehiculo.setText("Patente: [" + vehiculo.getPatente() + "] Marca: [" + vehiculo.getMarca() + "]"
		 + " Empesa: [" + vehiculo.getNombreEmpresa() + "]");
		
		panel_descripciones.setLayout(new BorderLayout());
		panel_descripciones.add(et_info_vehiculo, BorderLayout.NORTH);
		et_fecha.setText("Fecha Reparacion: " + LocalDate.now().toString());
		panel_descripciones.add(et_fecha, BorderLayout.CENTER);
		
		
		panel_formulario.setLayout(new BorderLayout(5,5));

	    scroll.setViewportView(ta_descripcion);
	    ta_descripcion.setLineWrap(true);
	    ta_descripcion.setWrapStyleWord(true);
	    scroll.setPreferredSize(new Dimension(400,150));

	    panel_formulario.add( et_descripcion,BorderLayout.NORTH);

	    panel_formulario.add(scroll,BorderLayout.CENTER);

	    panel_botones.add(bt_guardar);
	    panel_botones.add(bt_cancelar);
	    panel_botones.add(bt_eliminar);

	  

	    panel_general.add(panel_formulario,BorderLayout.CENTER);

	    panel_general.add(panel_botones,BorderLayout.SOUTH);
		
	    panel_general.add(panel_descripciones, BorderLayout.NORTH);
	    this.add(panel_general);
	    iniciarEstilos();
	}
	
	private void iniciarEstilos() {
		panel_general.setBackground(Estilos.GRIS);
		panel_descripciones.setBackground(Estilos.GRIS);
		panel_formulario.setBackground(Estilos.GRIS);
		panel_botones.setBackground(Estilos.GRIS);
		
		Estilos.aplicarLetra(et_descripcion);
		Estilos.aplicarLetra(et_fecha);
		Estilos.aplicarLetraBlanco(et_info_vehiculo);

		Estilos.aplicarTextArea(ta_descripcion);
		Estilos.aplicarBoton(bt_cancelar);
		Estilos.aplicarBoton(bt_guardar);
		Estilos.aplicarBoton(bt_eliminar);
	}
}
