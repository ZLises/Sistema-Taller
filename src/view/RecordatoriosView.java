package view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

import constantes.Largos;
import constantes.Titulos;
import dao.EmpresaDao;
import dao.RecordatorioDao;
import model.Empresa;
import model.Recordatorio;
import util.Estilos;
import util.Recursos;
import view.dialog.RecordatoriosEditDialog;

public class RecordatoriosView extends JFrame{
	
	private RecordatorioDao recordao = new RecordatorioDao();
	private EmpresaDao edao = new EmpresaDao();
	
	private JLabel titulo = new JLabel("Recordatorios");
	private JLabel et_empresas = new JLabel("Empresas: ");
	private JLabel et_periodo = new JLabel("Periodo: ");
	
	private DefaultTableModel modelo_recordatorios = new DefaultTableModel();
	private JTable tabla_recordatorios = new JTable(modelo_recordatorios);
	private JScrollPane scroll_recordatorios = new JScrollPane(tabla_recordatorios);
	
	private JComboBox<Empresa> cb_empresas = new JComboBox<>();
	private JComboBox<String> cb_tiempo = new JComboBox<>();
	
	private JButton bt_buscar = new JButton("BUSCAR");
	private JButton bt_salir = new JButton("SALIR");
	

	private JPanel panelSuperior;
	private JPanel panelFiltros;
	private JPanel panelTabla;
	private JPanel panelBotones;
	private JPanel panelGeneral = new JPanel();
	
	
	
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
		empresa_nula.setNombre("Todos");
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
		
		tabla_recordatorios.setDefaultEditor(Object.class, null);
		tabla_recordatorios.getTableHeader().setReorderingAllowed(false);
	}

	public void limpiarComboBox() {
		cb_tiempo.setSelectedItem("Todos");
		cb_empresas.setSelectedItem("Todos");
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
		if(empresaSeleccionada.getNombre() == "Todos") {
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

		panelGeneral.setLayout(new BorderLayout(15,15));

	    // ==================
	    // FILTROS
	    // ==================

	     panelSuperior =
	            new JPanel(
	                    new BorderLayout()
	            );

	    titulo.setHorizontalAlignment(
	            SwingConstants.CENTER
	    );

	     panelFiltros =
	            new JPanel(
	                    new FlowLayout(
	                            FlowLayout.CENTER,
	                            15,
	                            10
	                    )
	            );

	    panelFiltros.add(
	    		et_empresas
	    );

	    panelFiltros.add(
	            cb_empresas
	    );

	    panelFiltros.add(
	    		et_periodo
	    );

	    panelFiltros.add(
	            cb_tiempo
	    );

	    panelFiltros.add(
	            bt_buscar
	    );

	    panelSuperior.add(
	            titulo,
	            BorderLayout.NORTH
	    );

	    panelSuperior.add(
	            panelFiltros,
	            BorderLayout.CENTER
	    );

	    // ==================
	    // TABLA
	    // ==================

	    tabla_recordatorios.setDefaultEditor(
	            Object.class,
	            null
	    );

	    tabla_recordatorios
	            .getTableHeader()
	            .setReorderingAllowed(false);

	     panelTabla =
	            new JPanel(
	                    new BorderLayout()
	            );

	    panelTabla.add(
	            scroll_recordatorios,
	            BorderLayout.CENTER
	    );

	    // ==================
	    // BOTONES
	    // ==================

	     panelBotones =
	            new JPanel(
	                    new FlowLayout(
	                            FlowLayout.CENTER,
	                            20,
	                            10
	                    )
	            );

	    bt_salir.setPreferredSize(
	            new Dimension(
	                    180,
	                    45
	            )
	    );

	    panelBotones.add(
	            bt_salir
	    );

	    // ==================
	    // FRAME
	    // ==================

	    panelGeneral.add(
	            panelSuperior,
	            BorderLayout.NORTH
	    );

	    panelGeneral.add(
	            panelTabla,
	            BorderLayout.CENTER
	    );

	    panelGeneral.add(
	            panelBotones,
	            BorderLayout.SOUTH
	    );
	    this.add(panelGeneral);
	    iniciarEstilos();
	}
	
	private void iniciarEstilos() {
		panelBotones.setBackground(Estilos.GRIS);
		panelGeneral.setBackground(Estilos.NEGRO);
		panelFiltros.setBackground(Estilos.GRIS);
		panelTabla.setBackground(Estilos.GRIS);
		panelSuperior.setBackground(Estilos.NEGRO);
		
		Estilos.aplicarLetra(titulo);
		Estilos.aplicarLetra(et_empresas);
		Estilos.aplicarLetra(et_periodo);
		
		Estilos.aplicarComboBox(cb_empresas);
		Estilos.aplicarComboBox(cb_tiempo);
		Estilos.aplicarTabla(tabla_recordatorios);
		Estilos.aplicarBoton(bt_buscar);
		Estilos.aplicarBoton(bt_salir);
		
		scroll_recordatorios.setBorder(BorderFactory.createLineBorder(Estilos.VERDE,2));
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
}
