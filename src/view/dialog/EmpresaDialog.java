package view.dialog;

import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import constantes.Estados;
import constantes.Largos;
import dao.EmpresaDao;
import model.Empresa;
import util.Mensajes;
import view.EmpresasView;

public class EmpresaDialog extends JDialog{
	
	private JTextField tf_nombre =  new JTextField();
    private JButton boton_guardar = new JButton("Guardar");
    private JButton boton_cancelar = new JButton("Cancelar");
    private JLabel etq_nombre = new JLabel("Nombre: ");
    private JLabel etq_mensaje = new JLabel("Ingrese un nombre");

    private EmpresaDao edao = new EmpresaDao();
    
    private EmpresasView parent;
    
    public EmpresaDialog(EmpresasView parent) {

        super(parent, true);
        this.parent = parent;
        
        iniciarComponentes();
        iniciarEventos();
        setTitle("Nueva Empresa");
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
    	
    	Empresa empresa = new Empresa();
    	empresa.setNombre(tf_nombre.getText());
    	empresa.setIdEstado(Estados.ACTIVO);
    	
    	if(edao.insertar(empresa) == false) {
    		Mensajes.error("Empresa ya creada anteriormente");
    		return;
    	}
    	
    	parent.cargarEmpresas();
		this.dispose();
		Mensajes.informacion(empresa.getNombre() + " creada");
    }
    
    private void iniciarEventos() {
    	boton_cancelar.addActionListener(e -> {
	        this.dispose();
	    });
    	boton_guardar.addActionListener(e -> {
    		guardarEmpresa();
    	});
    }

	private void iniciarComponentes() {
		this.setLayout(new GridLayout(3, 1, 10, 10));
		this.add(etq_mensaje);
		this.add(etq_nombre);
		this.add(tf_nombre);
		this.add(boton_cancelar);
		this.add(boton_guardar);
	}
    
}
