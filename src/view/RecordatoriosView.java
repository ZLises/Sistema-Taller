package view;

import java.awt.BorderLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import constantes.Largos;
import dao.EmpresaDao;
import dao.RecordatorioDao;
import model.Empresa;
import model.Recordatorio;
import view.dialog.RecordatoriosEditDialog;

public class RecordatoriosView extends JFrame{
	
	private RecordatorioDao recordao = new RecordatorioDao();
	private EmpresaDao edao = new EmpresaDao();
	
	private JLabel titulo = new JLabel("Recordatorios");
	
	private JPanel panel_busqueda = new JPanel();
	private JPanel panel_detalles = new JPanel();
	
	private DefaultTableModel modelo_recordatorios = new DefaultTableModel();
	private JTable tabla_recordatorios = new JTable(modelo_recordatorios);
	private JScrollPane scroll_recordatorios = new JScrollPane(tabla_recordatorios);
	
	private JComboBox<Empresa> cb_empresas = new JComboBox<>();
	private JComboBox<String> cb_tiempo = new JComboBox<>();
	
	private JButton bt_buscar = new JButton("Buscar");
	private JButton bt_salir = new JButton("Volver");
	

	public RecordatoriosView() {
		iniciarTabla();
		iniciarComboBox();
		cargarRecordatorios(recordao.obtenerTodos());
		iniciarComponentes();
		iniciarEventos();
		iniciar();
	}
	private void iniciarComboBox() {
		cb_tiempo.addItem("Todos");
		cb_tiempo.addItem("Hoy");
		cb_tiempo.addItem("Mañana");
		cb_tiempo.addItem("Dentro de 1 semana");
		cb_tiempo.addItem("Dentro de 1 mes");
		cb_tiempo.addItem("Vencidos");
		
		
		Empresa empresa_nula = new Empresa();
		empresa_nula.setNombre("Ninguna");
		cb_empresas.addItem(empresa_nula);

		for(Empresa empresa : edao.obtenerTodas()) {
			cb_empresas.addItem(empresa);
		}
	}
	
	private void iniciarTabla() {
		modelo_recordatorios.addColumn("ID");
		modelo_recordatorios.addColumn("Patente");
		modelo_recordatorios.addColumn("Empresa");
		modelo_recordatorios.addColumn("Fecha a Recordar");
		modelo_recordatorios.addColumn("Recordatorio");
		
		tabla_recordatorios.getColumnModel().getColumn(0).setMinWidth(0);
		tabla_recordatorios.getColumnModel().getColumn(0).setMaxWidth(0);
		tabla_recordatorios.getColumnModel().getColumn(0).setWidth(0);
	}

	public void limpiarComboBox() {
		cb_tiempo.setSelectedItem("Todos");
		cb_empresas.setSelectedItem("Ninguna");
	}
	public void cargarRecordatorios(List<Recordatorio> lista_recordatorio) {
		limpiarTabla();

		for(Recordatorio recordatorio : lista_recordatorio) {
			modelo_recordatorios.addRow(new Object[] {recordatorio.getIdRecordatorio(),recordatorio.getPatente(),recordatorio.getNombreEmpresa(),recordatorio.getFechaRecordar(),recordatorio.getDescripcion()} );
		}
	}
	
	private void limpiarTabla() {
		modelo_recordatorios.setRowCount(0);
	}
	
	private void iniciarEventos() {
		bt_buscar.addActionListener(e -> {
	        buscarRecordatorios();
		});
		bt_salir.addActionListener(e -> {
			new MenuPrincipal();
			this.dispose();
		});
		tabla_recordatorios.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mouseClicked(MouseEvent e) {
				
				if(e.getClickCount() == 2) {
					int fila = tabla_recordatorios.getSelectedRow();
					
					int idRecordatorio = (int) tabla_recordatorios.getValueAt( fila, 0 );
					Recordatorio recordatorio = recordao.obtenerPorId(idRecordatorio);
					
					new RecordatoriosEditDialog(obtenerView(), recordatorio);
				}
			}
		});
	}
	private RecordatoriosView obtenerView() {
		return this;
	}

	private void buscarRecordatorios() {
		String opcion = (String) cb_tiempo.getSelectedItem();

		Empresa empresaSeleccionada = (Empresa)cb_empresas.getSelectedItem();
		if(empresaSeleccionada.getNombre() == "Ninguna") {
			empresaSeleccionada = null;
		}
		
		switch(opcion){
		case "Hoy":
	        cargarRecordatorios(recordao.obtenerTodosDentroDeFecha(LocalDate.now(),LocalDate.now(),empresaSeleccionada));

	        break;

	    case "Mañana":

	        LocalDate manana = LocalDate.now().plusDays(1);

	        cargarRecordatorios(recordao.obtenerTodosDentroDeFecha(manana,manana,empresaSeleccionada));

	        break;

	    case "Dentro de 1 semana":

	        cargarRecordatorios( recordao.obtenerTodosDentroDeFecha(LocalDate.now(),LocalDate.now().plusDays(7),empresaSeleccionada) );

	        break;

	    case "Dentro de 1 mes":
	        cargarRecordatorios(recordao.obtenerTodosDentroDeFecha(LocalDate.now(),LocalDate.now().plusDays(31),empresaSeleccionada));
	       
	        break;

	    case "Vencidos":

	        cargarRecordatorios(recordao.obtenerTodosDentroDeFecha(LocalDate.of(2000,1,1),LocalDate.now().minusDays(1),empresaSeleccionada));

	        break;

	    case "Todos":
	        cargarRecordatorios(recordao.obtenerTodosDeEmpresa(empresaSeleccionada));
	        break;
		}
	}

	private void iniciarComponentes() {
		this.setLayout(new BorderLayout());
		
		panel_busqueda.add(cb_empresas);
		panel_busqueda.add(cb_tiempo);
		panel_busqueda.add(bt_buscar);

		
		tabla_recordatorios.setDefaultEditor(Object.class, null);
		tabla_recordatorios.getTableHeader().setReorderingAllowed(false);
		
		panel_detalles.setLayout(new BorderLayout());
		panel_detalles.add(scroll_recordatorios, BorderLayout.CENTER);
		panel_detalles.add(bt_salir, BorderLayout.SOUTH);
		
		this.add(panel_busqueda,BorderLayout.NORTH);
		this.add(panel_detalles,BorderLayout.SOUTH);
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
}
