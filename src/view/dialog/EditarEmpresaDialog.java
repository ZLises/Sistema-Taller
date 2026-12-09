package view.dialog;

import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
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
import view.EmpresasView;

public class EditarEmpresaDialog extends JDialog{
	
	private JTextField tf_nombre =  new JTextField();
    private JButton boton_guardar = new JButton("Guardar");
    private JButton boton_cancelar = new JButton("Cancelar");
    private JButton boton_baja = new JButton("Eliminar");
    private JLabel etq_nombre = new JLabel("Nombre: ");

    private EmpresaDao edao = new EmpresaDao();
    
    private EmpresasView parent;
    private Empresa empresa;
    
    private JPanel panel = new JPanel();

	public EditarEmpresaDialog(EmpresasView parent, Empresa empresa) {
		super(parent, true);
        this.parent = parent;
        this.empresa = empresa;
        
        iniciarComponentes();
        iniciarEstilos();
        iniciarEventos();
        iniciar();
	}
	
	private void iniciar() {
		setTitle("Editar Empresa");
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
		
		panel.setLayout(new GridLayout(3, 2, 10, 10));
		panel.add(etq_nombre);
		tf_nombre.setText(empresa.getNombre());
		panel.add(tf_nombre);
		panel.add(boton_guardar);
		panel.add(boton_baja);
		
		panel.add(boton_cancelar);
		
		this.add(panel);
	}
	private void iniciarEstilos() {
		panel.setBackground(Estilos.GRIS);
		Estilos.aplicarLetra(etq_nombre);
		Estilos.aplicarBoton(boton_baja);
		Estilos.aplicarBoton(boton_guardar);
		Estilos.aplicarBoton(boton_cancelar);
		Estilos.aplicarTextField(tf_nombre);
		
		panel.setBorder(
			    BorderFactory.createEmptyBorder(
			        25, // arriba
			        20, // izquierda
			        20, // abajo
			        20  // derecha
			    )
			);
	}
}
