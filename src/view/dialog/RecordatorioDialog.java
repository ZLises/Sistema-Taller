package view.dialog;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.time.LocalDate;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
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
import util.Estilos;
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
	private JLabel et_seleccionar = new JLabel("Seleccionar fecha a recordar: ");
	private JLabel et_fecha_hoy = new JLabel("Fecha Hoy: " + LocalDate.now().toString());
	private JLabel et_dia = new JLabel("Dia: ");
	private JLabel et_mes = new JLabel("Mes: ");
	private JLabel et_anio = new JLabel("Anio: ");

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
	
	private JPanel panel_general = new JPanel();
	private JPanel panel_descripcion = new JPanel();
	private JPanel panel_fecha = new JPanel();
	private JPanel panel_botones = new JPanel();
	private JPanel panel_automatico = new JPanel();
	private JPanel panel_manual = new JPanel();
	private JPanel panel_centro = new JPanel();
	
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
		panel_general.setLayout(new BorderLayout());
		
			panel_descripcion.setLayout(new BorderLayout());
			
			panel_descripcion.add(et_desc_vehiculo,BorderLayout.NORTH);
			panel_descripcion.add(et_descripcion,BorderLayout.CENTER);
			scroll.setPreferredSize(new Dimension(0,100));
			panel_descripcion.add(scroll,BorderLayout.SOUTH);
			
			panel_centro.setLayout(new BorderLayout());
			
				panel_fecha.setLayout(new GridLayout(2,1,15,0));
				
				panel_fecha.add(et_fecha_actual); //fecha actual
				panel_fecha.add(et_seleccionar); //titulo seleccionar fecha

		
				panel_manual.setLayout(new GridLayout(6,2,2,2));
				
				panel_manual.add(et_seleccionar);
				panel_manual.add(et_fecha_hoy);
				
				panel_manual.add(rb_automatica);
				panel_manual.add(cb_periodo);
				
				panel_manual.add(rb_manual);
				panel_manual.add(new JLabel());
		
				panel_manual.add(et_dia);
				panel_manual.add(cb_dia);
		
				panel_manual.add(et_mes);
				panel_manual.add(cb_mes);
		
				panel_manual.add(et_anio);
				panel_manual.add(cb_anio);
				
			//panel_centro.add(panel_fecha, BorderLayout.NORTH);
			//panel_centro.add(panel_automatico, BorderLayout.CENTER);
			panel_centro.add(panel_manual, BorderLayout.SOUTH);
			
			panel_botones.add(bt_guardar);
			panel_botones.add(bt_cancelar);
			panel_botones.add(bt_eliminar);
		
		panel_general.add(panel_descripcion,BorderLayout.NORTH);

		panel_general.add(panel_centro, BorderLayout.CENTER);

		panel_general.add(panel_botones,BorderLayout.SOUTH);
		
		this.add(panel_general);
		iniciarEstilos();
	}
	
	
	private void iniciarEstilos() {
		panel_general.setBackground(Estilos.GRIS);
		panel_descripcion.setBackground(Estilos.GRIS);
		panel_fecha.setBackground(Estilos.GRIS);
		panel_botones.setBackground(Estilos.GRIS);
		panel_centro.setBackground(Estilos.GRIS);
		panel_manual.setBackground(Estilos.GRIS);
		
		Estilos.aplicarLetraBlanco(et_desc_vehiculo);
		Estilos.aplicarLetra(et_descripcion);
		Estilos.aplicarLetra(et_fecha_actual);
		Estilos.aplicarLetra(et_seleccionar);
		Estilos.aplicarLetra(et_fecha_hoy);
		Estilos.aplicarLetra(et_dia);
		Estilos.aplicarLetra(et_mes);
		Estilos.aplicarLetra(et_anio);
		
		Estilos.aplicarRadioButton(rb_automatica);
		Estilos.aplicarRadioButton(rb_manual);
		
		Estilos.aplicarComboBox(cb_dia);
		Estilos.aplicarComboBox(cb_mes);
		Estilos.aplicarComboBox(cb_anio);
		Estilos.aplicarComboBox(cb_periodo);
		
		Estilos.aplicarTextArea(ta_descripcion);
		Estilos.aplicarBoton(bt_cancelar);
		Estilos.aplicarBoton(bt_guardar);
		Estilos.aplicarBoton(bt_eliminar);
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
		
		et_desc_vehiculo.setText("Patente: [" + vehiculo.getPatente() + "] Marca: [" + vehiculo.getMarca() + "]"
			    + " Empesa: [" + vehiculo.getNombreEmpresa() + "]");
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
