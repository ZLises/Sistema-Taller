package view.dialog;

import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import constantes.Estados;
import constantes.Largos;
import dao.EmpresaDao;
import model.Empresa;
import util.Estilos;
import util.Mensajes;
import util.Recursos;
import view.EmpresasView;

public class EmpresaDialog extends JDialog{
	
	private JTextField tf_nombre =  new JTextField();
    private JButton boton_guardar = new JButton("GUARDAR");
    private JButton boton_cancelar = new JButton("CANCELAR");
    private JLabel etq_nombre = new JLabel("Nombre: ");
    private JLabel etq_mensaje = new JLabel("Ingrese un nombre");

    private EmpresaDao edao = new EmpresaDao();
    
    private EmpresasView parent;
    
    private JPanel panel = new JPanel();
    
    public EmpresaDialog(EmpresasView parent) {

        super(parent, true);
        this.parent = parent;
        
        iniciarComponentes();
        iniciarEstilos();
        iniciarEventos();
        iniciar();
    }
    private void iniciar() {
		setTitle("Nueva Empresa");
        setSize(Largos.WIDHT_DIALOG_2,Largos.HEIGHT_DIALOG_2);
        setResizable(false);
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
		panel.setLayout(new GridLayout(3, 2, 10, 10));
		panel.add(etq_mensaje);
		panel.add(new JLabel());
		panel.add(etq_nombre);
		panel.add(tf_nombre);
		panel.add(boton_guardar);
		panel.add(boton_cancelar);
		
		
		
		this.add(panel);
	}
	
	private void iniciarEstilos() {
		panel.setBackground(Estilos.GRIS);
		Estilos.aplicarLetra(etq_mensaje);
		Estilos.aplicarLetra(etq_nombre);
		Estilos.aplicarBoton(boton_cancelar);
		Estilos.aplicarBoton(boton_guardar);
		Estilos.aplicarTextField(tf_nombre);
		panel.setBorder(
			    BorderFactory.createEmptyBorder(
			        15, // arriba
			        20, // izquierda
			        20, // abajo
			        20  // derecha
			    )
			);
	}
    
}
