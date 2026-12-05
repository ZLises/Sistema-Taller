package view.dialog;

import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import constantes.Estados;
import constantes.Largos;
import dao.EmpresaDao;
import model.Empresa;
import util.Mensajes;
import view.EmpresasView;

public class EditarEmpresaDialog extends JDialog{
	
	private JTextField tf_nombre =  new JTextField();
    private JButton boton_guardar = new JButton("Guardar");
    private JButton boton_cancelar = new JButton("Cancelar");
    private JButton boton_baja = new JButton("Eliminar");
    private JLabel etq_nombre = new JLabel("Nombre: ");
    private JLabel etq_mensaje = new JLabel("Editar Nombre");

    private EmpresaDao edao = new EmpresaDao();
    
    private EmpresasView parent;
    private Empresa empresa;

	public EditarEmpresaDialog(EmpresasView parent, Empresa empresa) {
		super(parent, true);
        this.parent = parent;
        this.empresa = empresa;
        
        iniciarComponentes();
        iniciarEventos();
        setTitle("Editar Empresa");
        setSize(300,150);
        setLocationRelativeTo(parent);
        setVisible(true);
	}
	private void guardarEmpresa() {
		
		if(tf_nombre.getText().length() > Largos.LARGO_NOMBRE) {
			Mensajes.error("Nombre demasiado largo");
			return;
		}
		
		if(tf_nombre.getText().trim().isEmpty()) {
			Mensajes.error("Debe ingresar un nombre");
			return;
		}
		
		empresa.setNombre(tf_nombre.getText());
	    edao.actualizar(empresa);
	    	
	    parent.cargarEmpresas();
    	this.dispose();
    	
    	Mensajes.informacion(empresa.getNombre() + " editada");
    }
    
    private void iniciarEventos() {
    	boton_cancelar.addActionListener(e -> {
	        this.dispose();
	    });
    	boton_guardar.addActionListener(e -> {
    		guardarEmpresa();
    	});
    	boton_baja.addActionListener(e -> {
    		darBaja();
    	});
    }

	private void darBaja() {
		if(Mensajes.confirmar("Desea eliminar " + empresa.getNombre() + " ?") == false) {
			return;
		}
		empresa.setIdEstado(Estados.INACTIVO);
		edao.darDeBaja(empresa);
		
		parent.cargarEmpresas();
		this.dispose();
	}
	
	private void iniciarComponentes() {
		this.setLayout(new GridLayout(3, 1, 10, 10));
		this.add(etq_mensaje);
		this.add(etq_nombre);
		tf_nombre.setText(empresa.getNombre());
		this.add(tf_nombre);
		this.add(boton_cancelar);
		this.add(boton_guardar);
		this.add(boton_baja);
	}
}
