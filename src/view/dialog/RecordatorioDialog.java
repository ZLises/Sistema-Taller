package view.dialog;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.time.LocalDate;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import constantes.Estados;
import constantes.Largos;
import dao.RecordatorioDao;
import dao.ReparacionDao;
import dao.VehiculoDao;
import model.Recordatorio;
import model.Vehiculo;
import util.Mensajes;
import view.RecordatoriosView;
import view.VehiculosView;

public class RecordatorioDialog extends JDialog{
	
	private Vehiculo vehiculo;

	private VehiculosView parent = null;
	private RecordatorioDao rdao = new RecordatorioDao();
	private VehiculoDao vdao = new VehiculoDao();
	
	
	private JLabel et_desc_vehiculo = new JLabel();
	private JLabel et_fecha_actual = new JLabel();

	private JLabel et_descripcion = new JLabel("Descripcion:");
	private JTextArea ta_descripcion = new JTextArea();
	private JScrollPane scroll =new JScrollPane(ta_descripcion);

	private JRadioButton rb_automatica = new JRadioButton("Automatica");
	private JRadioButton rb_manual = new JRadioButton("Fecha especifica");

	private JComboBox<String> cb_periodo = new JComboBox<>();
	private JComboBox<Integer> cb_dia = new JComboBox<>();
	private JComboBox<Integer> cb_mes = new JComboBox<>();
	private JComboBox<Integer> cb_anio = new JComboBox<>();

	private JButton bt_guardar = new JButton("Guardar");
	private JButton bt_cancelar = new JButton("Cancelar");
	private JButton bt_eliminar = new JButton("Eliminar");
	
	private JPanel panel_descripcion = new JPanel();
	private JPanel panel_fecha = new JPanel();
	private JPanel panel_botones = new JPanel();
	
	private Recordatorio recordatorio = new Recordatorio();
	
	public RecordatorioDialog(VehiculosView parent, Vehiculo vehiculo) {
		super(parent,true);
		this.vehiculo = vehiculo;
		this.parent = parent;
		
		iniciarComponentes();
		bt_eliminar.setVisible(false);
		iniciarEventos();
		iniciarPaneles();
		
        
        setTitle("Agregar Recordatorio");
        setSize(Largos.WIDHT_DIALOG,Largos.HEIGHT_DIALOG);
        setLocationRelativeTo(parent);
        setVisible(true);
	}
	
	public RecordatorioDialog(VehiculosView parent, Recordatorio recordatorio) {
		super(parent,true);
		this.recordatorio = recordatorio;
		this.parent = parent;
		this.vehiculo = vdao.buscarPorPatente(recordatorio.getPatente());
		
		iniciarComponentes();
		setearComponentes();
		iniciarEventosEditar();
		iniciarPaneles();
		
		
		setTitle("Editar Recordatorio");
		setSize(Largos.WIDHT_DIALOG,Largos.HEIGHT_DIALOG);
		setLocationRelativeTo(parent);
		setVisible(true);
	}
	
	private void setearComponentes() {
		if(recordatorio == null) return;
		ta_descripcion.setText(recordatorio.getDescripcion());
		
		LocalDate fecha_recordar = recordatorio.getFechaRecordar();
		
		cb_dia.setSelectedItem(fecha_recordar.getDayOfMonth());
		cb_mes.setSelectedItem(fecha_recordar.getMonthValue());
		cb_anio.setSelectedItem(fecha_recordar.getYear());
		
		cb_dia.setEnabled(true);
		cb_mes.setEnabled(true);
		cb_anio.setEnabled(true);
		
		cb_periodo.setEnabled(false);
		
		rb_manual.setSelected(true);
		rb_automatica.setSelected(false);
	}
	
	private void iniciarPaneles() {
		this.setLayout(new BorderLayout());
		
		panel_descripcion.setLayout(new BorderLayout());

		panel_descripcion.add(et_desc_vehiculo,BorderLayout.NORTH);
		panel_descripcion.add(et_descripcion,BorderLayout.CENTER);
		panel_descripcion.add(scroll,BorderLayout.SOUTH);
		
		
		panel_fecha.setLayout(new GridLayout(10,2,15,5));
		
		panel_fecha.add(et_fecha_actual);
		panel_fecha.add(new JLabel());
		panel_fecha.add(new JLabel("Seleccionar fecha a recordar: "));
		panel_fecha.add(new JLabel());
		
		panel_fecha.add(rb_automatica);
		panel_fecha.add(cb_periodo);

		panel_fecha.add(rb_manual);
		panel_fecha.add(new JLabel());

		panel_fecha.add(new JLabel("Dia:"));
		panel_fecha.add(cb_dia);

		panel_fecha.add(new JLabel("Mes:"));
		panel_fecha.add(cb_mes);

		panel_fecha.add(new JLabel("Año:"));
		panel_fecha.add(cb_anio);
		
		panel_botones.add(bt_guardar);
		panel_botones.add(bt_cancelar);
		panel_botones.add(bt_eliminar);
		
		add(panel_descripcion,BorderLayout.NORTH);

		add(panel_fecha, BorderLayout.CENTER);

		add(panel_botones,BorderLayout.SOUTH);
	}
	
	private void iniciarComponentes() {
		cb_periodo.addItem("1 dia");
		cb_periodo.addItem("1 semana");
		cb_periodo.addItem("15 dias");
		cb_periodo.addItem("1 mes");
		cb_periodo.addItem("3 meses");
		cb_periodo.addItem("6 meses");
		cb_periodo.addItem("12 meses");
		
		cb_dia.setEnabled(false);
		cb_mes.setEnabled(false);
		cb_anio.setEnabled(false);
		
		ButtonGroup grupo = new ButtonGroup();
		grupo.add(rb_automatica);
		grupo.add(rb_manual);

		rb_automatica.setSelected(true);
		
		for(int i = 1; i <= 31; i++) {
			cb_dia.addItem(i);
		}
		    

		for(int i = 1; i <= 12; i++) {
			cb_mes.addItem(i);
		}
		    

		for(int i = 2026; i <= 2035; i++) {
			cb_anio.addItem(i);
		}
		   
		
		ta_descripcion.setRows(4);
		ta_descripcion.setLineWrap(true);
		ta_descripcion.setWrapStyleWord(true);
		
		et_fecha_actual.setText("Fecha Actual: " + LocalDate.now().toString());	
		et_desc_vehiculo.setText("PATENTE: ASD");
	}

	private void iniciarEventos() {
		rb_automatica.addActionListener(e -> {
			
			cb_periodo.setEnabled(true);

			cb_dia.setEnabled(false);
			cb_mes.setEnabled(false);
			cb_anio.setEnabled(false);

		});
		
		rb_manual.addActionListener(e -> {
			
			cb_periodo.setEnabled(false);

			cb_dia.setEnabled(true);
			cb_mes.setEnabled(true);
			cb_anio.setEnabled(true);

		});
		
		bt_guardar.addActionListener(e -> {

		    if(rb_automatica.isSelected()) {
		         if(guardarRecordatorio(obtenerFechaAutomatica())) {
		        	 this.dispose();
		         }
		    }else{
		    	if(guardarRecordatorio(obtenerFechaManual())) {
		    		this.dispose();
		    	}
		    }

		});
		
		bt_cancelar.addActionListener(e -> {
			this.dispose();
		});
		
	}
	private void iniciarEventosEditar() {
		rb_automatica.addActionListener(e -> {
			
			cb_periodo.setEnabled(true);
			
			cb_dia.setEnabled(false);
			cb_mes.setEnabled(false);
			cb_anio.setEnabled(false);
			
		});
		
		rb_manual.addActionListener(e -> {
			
			cb_periodo.setEnabled(false);
			
			cb_dia.setEnabled(true);
			cb_mes.setEnabled(true);
			cb_anio.setEnabled(true);
			
		});
		
		bt_guardar.addActionListener(e -> {
			
			if(rb_automatica.isSelected()) {
				if(guardarRecordatorioEditar(obtenerFechaAutomatica())) {
					this.dispose();
				}
			}else{
				if(guardarRecordatorioEditar(obtenerFechaManual())) {
					this.dispose();
				}
			}
			
		});
		
		bt_cancelar.addActionListener(e -> {
			this.dispose();
		});
		
		bt_eliminar.addActionListener(e -> {
			if(eliminarRecordatorio()) {
				this.dispose();
			}
		});
		
	}
	private boolean eliminarRecordatorio() {
		if(recordatorio == null || vehiculo == null) return false;
		
		if(Mensajes.confirmar("Seguro que desea eliminar el recordatorio?") == false) {
			return false;
		}
		
		recordatorio.setIdEstado(Estados.INACTIVO);
		
		rdao.actualizar(recordatorio);
		
		Mensajes.informacion("El recordatorio fue eliminado");
		
		parent.cargarTablaRecordatorios(vehiculo);
		
		return true;
	}

	private LocalDate obtenerFechaManual() {

	    try {LocalDate fecha = LocalDate.of(
	                (Integer) cb_anio.getSelectedItem(),
	                (Integer) cb_mes.getSelectedItem(),
	                (Integer) cb_dia.getSelectedItem()
	        );

	        if(fecha.isBefore(LocalDate.now())) {
	            Mensajes.error("La fecha no puede ser anterior a hoy");
	            return null;
	        }
	        return fecha;

	    } catch(Exception e) {
	        Mensajes.error("La fecha seleccionada no es válida");
	        return null;
	    }
	}
	
	private boolean guardarRecordatorio(LocalDate fecha) {
		Recordatorio recordatorio = new Recordatorio();
		
		if(fecha == null) return false;
		
		if(ta_descripcion.getText().isEmpty()) {
			Mensajes.error("Debe ingresar una descripcion");
			return false;
		}
		if(ta_descripcion.getText().length()>Largos.LARGO_DESCRIPCION_RECORDATORIOS) {
			Mensajes.error("Debe ingresar una descripcion");
			return false;
		}
		
		recordatorio.setDescripcion(ta_descripcion.getText());
		recordatorio.setFechaRecordar(fecha);
		recordatorio.setFechaRegistro(LocalDate.now());
		recordatorio.setIdVehiculo(vehiculo.getIdVehiculo());
		recordatorio.setIdEstado(Estados.ACTIVO);
		recordatorio.setPatente(vehiculo.getPatente());

		if(Mensajes.confirmar("Seguro que desea crear recordatorio para " + fecha.toString() + " ?") == false) {
			return false;
		}
		
		Mensajes.informacion("Se edito el recordatorio para " + recordatorio.getPatente());
		rdao.insertar(recordatorio);
		parent.cargarTablaRecordatorios(vehiculo);
		return true;
	}
	private boolean guardarRecordatorioEditar(LocalDate fecha) {
		if(fecha == null) return false;
		
		if(ta_descripcion.getText().isEmpty()) {
			Mensajes.error("Debe ingresar una descripcion");
			return false;
		}
		if(ta_descripcion.getText().length()>Largos.LARGO_DESCRIPCION_RECORDATORIOS) {
			Mensajes.error("Debe ingresar una descripcion");
			return false;
		}
		
		recordatorio.setDescripcion(ta_descripcion.getText());
		recordatorio.setFechaRecordar(fecha);
		recordatorio.setFechaRegistro(LocalDate.now());
		recordatorio.setIdVehiculo(vehiculo.getIdVehiculo());
		recordatorio.setIdEstado(Estados.ACTIVO);
		recordatorio.setPatente(vehiculo.getPatente());
		
		if(Mensajes.confirmar("Seguro que desea editar recordatorio para " + fecha.toString() + " ?") == false) {
			return false;
		}
		
		Mensajes.informacion("Se creo el recordatorio para " + recordatorio.getPatente());
		rdao.actualizar(recordatorio);
		parent.cargarTablaRecordatorios(vehiculo);
		return true;
	}

	private LocalDate obtenerFechaAutomatica() {
		LocalDate fecha = null;

		switch((String)cb_periodo.getSelectedItem()) {

		    case "1 dia":
		        fecha = LocalDate.now().plusDays(1);
		        break;

		    case "1 semana":
		        fecha = LocalDate.now().plusWeeks(1);
		        break;

		    case "15 dias":
		        fecha = LocalDate.now().plusDays(15);
		        break;

		    case "1 mes":
		        fecha = LocalDate.now().plusMonths(1);
		        break;

		    case "3 meses":
		        fecha = LocalDate.now().plusMonths(3);
		        break;

		    case "6 meses":
		        fecha = LocalDate.now().plusMonths(6);
		        break;

		    default:
		        fecha = LocalDate.now().plusYears(1);
		}
		
		return fecha;
	}
}
