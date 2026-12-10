package view.dialog;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import constantes.Estados;
import constantes.Largos;
import dao.EmpresaDao;
import dao.VehiculoDao;
import model.Empresa;
import model.Vehiculo;
import util.Estilos;
import util.Mensajes;
import view.VehiculosView;

public class VehiculoDialog extends JDialog{

	private VehiculosView parent;
	private Vehiculo vehiculo = null;
	private List<Empresa> lista_empresas = new ArrayList<>();
	private Empresa empresa_seleccionada;
	//Dao
	private EmpresaDao edao = new EmpresaDao();
	private VehiculoDao vdao = new VehiculoDao();
	//etiquetas
	private JLabel et_patente = new JLabel("Patente: ");
	private JLabel et_color = new JLabel("Color:   ");
	private JLabel et_marca = new JLabel("Marca:   ");
	private JLabel et_modelo = new JLabel("Modelo:  ");
	private JLabel et_empresa = new JLabel("Empresa: ");

	//Textfields
	private JTextField tf_patente = new JTextField();
	private JTextField tf_color = new JTextField();
	private JTextField tf_marca = new JTextField();
	private JTextField tf_modelo = new JTextField();
	private JComboBox<Empresa> cb_empresas = new JComboBox<>();
	
	//botones
	private JButton bt_guardar = new JButton("Guardar");
	private JButton bt_cancelar = new JButton("Cancelar");

	//paneles
	private JPanel panel_formulario = new JPanel();
	private JPanel panel_botones = new JPanel(new FlowLayout(FlowLayout.CENTER,10,0));
	
	private JPanel panel_patente = new JPanel(new FlowLayout(FlowLayout.LEFT,10,0));
	private JPanel panel_marca = new JPanel(new FlowLayout(FlowLayout.LEFT,10,0));
	private JPanel panel_modelo = new JPanel(new FlowLayout(FlowLayout.LEFT,10,0));
	private JPanel panel_color = new JPanel(new FlowLayout(FlowLayout.LEFT,10,0));
	private JPanel panel_empresa = new JPanel(new FlowLayout(FlowLayout.LEFT,10,0));
	
	public VehiculoDialog(VehiculosView parent) {
		
		super(parent, true);
		this.parent = parent;
		
		iniciarComponentes();
		iniciarComboBox();
		iniciarEstilos();
		iniciarEventosNuevo();
		
		setTitle("Nuevo Vehiculo");
        setSize(Largos.WIDHT_DIALOG,Largos.HEIGHT_DIALOG);
        setLocationRelativeTo(parent);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setVisible(true);
	}
	
	public VehiculoDialog(VehiculosView parent, Vehiculo vehiculo) {
		super(parent, true);
		this.parent = parent;
		this.vehiculo = vehiculo;
		
		iniciarComponentes();
		iniciarComboBox();
		setearComponentes();
		iniciarEstilos();
		iniciarEventos();
		
		setTitle("Editar Vehiculo");
        setSize(Largos.WIDHT_DIALOG,Largos.HEIGHT_DIALOG);
        setLocationRelativeTo(parent);
        setVisible(true);
	}
	
	private void iniciarEventos() {
		bt_guardar.addActionListener(e -> {
			if(guardarVehiculo()){
				this.dispose();
			}
	    });
		
		bt_cancelar.addActionListener(e -> {
    		this.dispose();
    	});
	}
	
	private void iniciarEventosNuevo() {
		bt_guardar.addActionListener(e -> {
			if(generarGuardarVehiculo()){
				this.dispose();
			}
		});
		
		bt_cancelar.addActionListener(e -> {
			this.dispose();
		});
	}
	private boolean generarGuardarVehiculo() {
		
		Vehiculo nuevo_vehiculo = new Vehiculo();
		
		if(tf_color.getText().trim().isEmpty() || tf_modelo.getText().trim().isEmpty()
				||tf_marca.getText().trim().isEmpty()||tf_patente.getText().trim().isEmpty()) {
			Mensajes.error("Hay que rellenar todos los campos");
			return false;
		}
		
		if(tf_color.getText().trim().length() > Largos.LARGO_COLOR|| tf_modelo.getText().trim().length() > Largos.LARGO_MODELO
				||tf_marca.getText().trim().length() > Largos.LARGO_MARCA ||tf_patente.getText().trim().length() > Largos.LARGO_PATENTE ) {
			Mensajes.error("Los caracteres exceden el largo permitido");
			return false;
		}
		nuevo_vehiculo.setPatente(tf_patente.getText());
		nuevo_vehiculo.setColor(tf_color.getText());
		nuevo_vehiculo.setMarca(tf_marca.getText());
		nuevo_vehiculo.setModelo(tf_modelo.getText());
		
		empresa_seleccionada = (Empresa)cb_empresas.getSelectedItem();
		if(empresa_seleccionada == null) {
			Mensajes.error("Hay que seleccionar una empresa");
			return false;
		}
		
		nuevo_vehiculo.setIdEmpresa(empresa_seleccionada.getIdEmpresa());
		nuevo_vehiculo.setNombreEmpresa(empresa_seleccionada.getNombre());
		
		if(vdao.insertar(nuevo_vehiculo)==false) {
			Mensajes.error("Ya existe un vehiculo con esa patente");
			vehiculo = null;
			return false;
		}
		parent.cargarVehiculo(vdao.buscarPorPatente(nuevo_vehiculo.getPatente()));
		Mensajes.informacion("El vehiculo " + nuevo_vehiculo.getPatente() + " fue creado exitosamente");
		return true;
	}
	
	private boolean guardarVehiculo() {
		if(tf_color.getText().trim().isEmpty() || tf_modelo.getText().trim().isEmpty()
				||tf_marca.getText().trim().isEmpty()||tf_patente.getText().trim().isEmpty()) {
			Mensajes.error("Hay que rellenar todos los campos");
			return false;
		}
		if(tf_color.getText().trim().length() > Largos.LARGO_COLOR|| tf_modelo.getText().trim().length() > Largos.LARGO_MODELO
				||tf_marca.getText().trim().length() > Largos.LARGO_MARCA ||tf_patente.getText().trim().length() > Largos.LARGO_PATENTE ) {
			Mensajes.error("Los caracteres exceden el largo permitido");
			return false;
		}

		vehiculo.setColor(tf_color.getText());
		vehiculo.setMarca(tf_marca.getText());
		vehiculo.setModelo(tf_modelo.getText());
		
		empresa_seleccionada = (Empresa)cb_empresas.getSelectedItem();
		if(empresa_seleccionada == null) {
			Mensajes.error("Hay que seleccionar una empresa");
			return false;
		}
		
		
		vehiculo.setIdEmpresa(empresa_seleccionada.getIdEmpresa());
		vehiculo.setNombreEmpresa(empresa_seleccionada.getNombre());
		
		if(vdao.actualizar(vehiculo)) {
			parent.cargarVehiculo(vehiculo);
			Mensajes.informacion("El vehiculo " + vehiculo.getPatente() + " fue actualizado correctamente");
			return true;
		}
		Mensajes.error("No se pudo actualizar la base de datos");
		return false;
	}

	private void iniciarComboBox() {
		
		lista_empresas = edao.obtenerTodas();
		for(Empresa empresa : lista_empresas) {
			cb_empresas.addItem(empresa);
		}
		
		if(vehiculo == null)return;
		empresa_seleccionada = edao.obtenerPorId(vehiculo.getIdEmpresa());
		
		if(empresa_seleccionada.getIdEstado() == Estados.INACTIVO) {
			cb_empresas.addItem(empresa_seleccionada);
		}
		
		cb_empresas.setSelectedItem(empresa_seleccionada);
	}
	
	private void setearComponentes() {
		tf_patente.setText(vehiculo.getPatente());
		tf_patente.setEditable(false);
		
		tf_color.setText(vehiculo.getColor());
		tf_marca.setText(vehiculo.getMarca());
		tf_modelo.setText(vehiculo.getModelo());
	}
	
	private void iniciarComponentes() {
		this.setLayout(new BorderLayout());
		
		panel_formulario.setLayout(new GridLayout(6, 1, 5, 5));
		
			tf_patente.setColumns(25);
			panel_patente.add(et_patente);
			panel_patente.add(tf_patente);
	
			tf_marca.setColumns(25);
			panel_marca.add(et_marca);
			panel_marca.add(tf_marca);
	
			tf_modelo.setColumns(25);
			panel_modelo.add(et_modelo);
			panel_modelo.add(tf_modelo);
			
			tf_color.setColumns(25);
			panel_color.add(et_color);
			panel_color.add(tf_color);
			
			panel_empresa.add(et_empresa);
			panel_empresa.add(cb_empresas);
		
			panel_formulario.add(panel_patente);
			panel_formulario.add(panel_marca);
			panel_formulario.add(panel_modelo);
			panel_formulario.add(panel_color);
			panel_formulario.add(panel_empresa);
		
			panel_botones.add(bt_guardar);
			panel_botones.add(bt_cancelar);
			
			panel_formulario.add(panel_botones);
		
		this.add(panel_formulario);
		//this.add(panel_botones,BorderLayout.SOUTH);
	}
	private void iniciarEstilos() {
		panel_botones.setBackground(Estilos.NEGRO);
		panel_formulario.setBackground(Estilos.NEGRO);
		panel_patente.setBackground(Estilos.GRIS);
		panel_marca.setBackground(Estilos.GRIS);
		panel_modelo.setBackground(Estilos.GRIS);
		panel_empresa.setBackground(Estilos.GRIS);
		panel_color.setBackground(Estilos.GRIS);

		panel_formulario.setBorder(BorderFactory.createEmptyBorder(40,5,5,5));
		panel_botones.setBorder(BorderFactory.createEmptyBorder(5,5,40,5));
		
		Estilos.aplicarComboBox(cb_empresas);
		Estilos.aplicarLetra(et_patente);
		Estilos.aplicarLetra(et_marca);
		Estilos.aplicarLetra(et_modelo);
		Estilos.aplicarLetra(et_color);
		Estilos.aplicarLetra(et_empresa);
		
		Estilos.aplicarTextField(tf_patente);
		Estilos.aplicarTextField(tf_marca);
		Estilos.aplicarTextField(tf_modelo);
		Estilos.aplicarTextField(tf_color);

		Estilos.aplicarBoton(bt_cancelar);
		Estilos.aplicarBoton(bt_guardar);
	}
}
