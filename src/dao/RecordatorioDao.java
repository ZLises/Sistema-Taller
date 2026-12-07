package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import database.Conexion;
import model.Empresa;
import model.Recordatorio;

public class RecordatorioDao {
  private static final String INSERTAR = "INSERT INTO Recordatorio(idVehiculo,fechaRegistro,fechaRecordar,descripcion,idEstado)VALUES(?,?,?,?,?)";
  private static final String SELECT_VEHICULO = "select * from Recordatorio r inner join Vehiculo v on r.idVehiculo == v.idVehiculo where v.idVehiculo == ? and r.idEstado == 1";
  private static final String ACTUALIZAR = "UPDATE Recordatorio SET descripcion = ?, fechaRecordar = ?, idEstado = ? WHERE idRecordatorio = ? and idEstado == 1";
  private static final String SELECT = "select * from Recordatorio r inner join Vehiculo v on r.idVehiculo == v.idVehiculo inner join Empresa e on e.idEmpresa == v.idEmpresa where r.idEstado == 1 and v.idEstado == 1";
  private static final String SELECT_FECHA = "select * from Recordatorio r inner join Vehiculo v on r.idVehiculo == v.idVehiculo inner join Empresa e on e.idEmpresa == v.idEmpresa where r.idEstado == 1 and v.idEstado == 1 and r.fechaRecordar between ? and ?";
  private static final String SELECT_EMPRESA = "select * from Recordatorio r inner join Vehiculo v on r.idVehiculo == v.idVehiculo inner join Empresa e on e.idEmpresa == v.idEmpresa where r.idEstado == 1 and v.idEstado == 1";
  private static final String SELECT_1 = "select * from Recordatorio r inner join Vehiculo v on r.idVehiculo == v.idVehiculo where r.idRecordatorio == ? and r.idEstado == 1";
  private static final String SELECT_HOY = "select * from Recordatorio r inner join Vehiculo v on r.idVehiculo == v.idVehiculo where r.fechaRecordar == ? and v.idEstado == 1 and r.idEstado == 1";
  
  
  public RecordatorioDao() { }
  
  public List<Recordatorio> obtenerPendientes() {
		List<Recordatorio> recordatorios = new ArrayList<>();
		try(
		        Connection conn = Conexion.conectar();
				PreparedStatement ps = conn.prepareStatement(SELECT_HOY);
		        
		    ){
				ps.setString(1, LocalDate.now().toString());
				
			    ResultSet rs = ps.executeQuery();

		        while(rs.next()) {
		        	
		        	Recordatorio recordatorio = new Recordatorio();

		        	recordatorio.setDescripcion(rs.getString("descripcion"));
		        	recordatorio.setFechaRecordar(LocalDate.parse(rs.getString("fechaRecordar")));
		        	recordatorio.setFechaRegistro(LocalDate.parse(rs.getString("fechaRegistro")));
		        	recordatorio.setIdEstado(rs.getInt("idEstado"));
		        	recordatorio.setIdVehiculo(rs.getInt("idVehiculo"));
		        	recordatorio.setPatente(rs.getString("patente"));
		        	recordatorio.setIdRecordatorio(rs.getInt("idRecordatorio"));
		   
		        	recordatorios.add(recordatorio);
		        }

		    } catch(Exception e) {
		        e.printStackTrace();
		    }
		return recordatorios;
	}
  
  public Recordatorio obtenerPorId(int idRecordatorio) {
	  		try(
		        Connection conn = Conexion.conectar();
				PreparedStatement ps = conn.prepareStatement(SELECT_1);
		        
		    ){
		       Recordatorio recordatorio = new Recordatorio();
		  	   ps.setInt(1, idRecordatorio);
		  	   ResultSet rs = ps.executeQuery();
		  	   if(rs.next()) {
			       recordatorio.setDescripcion(rs.getString("descripcion"));
			       recordatorio.setFechaRecordar(LocalDate.parse(rs.getString("fechaRecordar")));
			       recordatorio.setFechaRegistro(LocalDate.parse(rs.getString("fechaRegistro")));
			       recordatorio.setIdEstado(rs.getInt("idEstado"));
			       recordatorio.setIdVehiculo(rs.getInt("idVehiculo"));
			       recordatorio.setPatente(rs.getString("patente"));
			       recordatorio.setIdRecordatorio(rs.getInt("idRecordatorio"));
			       
			       return recordatorio;
		  	   }

		    } catch(Exception e) {
		        e.printStackTrace();
		    }
	   return null;
  }
  
  public List<Recordatorio> obtenerTodos() {
	  List<Recordatorio> recordatorios = new ArrayList<>();
	  try(
		        Connection conn = Conexion.conectar();
				PreparedStatement ps = conn.prepareStatement(SELECT);
		        
		    ){
			    ResultSet rs = ps.executeQuery();

		        while(rs.next()) {
		        	
		        	Recordatorio recordatorio = new Recordatorio();

		        	recordatorio.setDescripcion(rs.getString("descripcion"));
		        	recordatorio.setFechaRecordar(LocalDate.parse(rs.getString("fechaRecordar")));
		        	recordatorio.setFechaRegistro(LocalDate.parse(rs.getString("fechaRegistro")));
		        	recordatorio.setIdEstado(rs.getInt("idEstado"));
		        	recordatorio.setIdVehiculo(rs.getInt("idVehiculo"));
		        	recordatorio.setPatente(rs.getString("patente"));
		        	recordatorio.setNombreEmpresa(rs.getString("nombre"));
		        	recordatorio.setIdRecordatorio(rs.getInt("idRecordatorio"));
		   
		        	recordatorios.add(recordatorio);
		        }

		    } catch(Exception e) {
		        e.printStackTrace();
		    }
	 return recordatorios;
  }
  public List<Recordatorio> obtenerTodosDentroDeFecha(LocalDate fechaMin, LocalDate fechaMax, Empresa empresa) {
	  List<Recordatorio> recordatorios = new ArrayList<>();
	  String sql = SELECT_FECHA;
	  
	  System.out.println("FECHA MIN: " + fechaMin);
	  System.out.println("FECHA MAX: " + fechaMax);
	  System.out.println("-----------------------");
	  
	  if(empresa != null) {
		  sql += " and e.idEmpresa == ?";
	  }
	  try(
			  Connection conn = Conexion.conectar();
			  PreparedStatement ps = conn.prepareStatement(sql);
			  
			  ){
		  
		  ps.setString(1, fechaMin.toString());
		  ps.setString(2, fechaMax.toString());
		  
		  if(empresa != null) {
			  ps.setInt(3, empresa.getIdEmpresa());
		  }
		  
		  ResultSet rs = ps.executeQuery();
		  
		  while(rs.next()) {
			  
			  Recordatorio recordatorio = new Recordatorio();
			  
			  recordatorio.setDescripcion(rs.getString("descripcion"));
			  recordatorio.setFechaRecordar(LocalDate.parse(rs.getString("fechaRecordar")));
			  recordatorio.setFechaRegistro(LocalDate.parse(rs.getString("fechaRegistro")));
			  recordatorio.setIdEstado(rs.getInt("idEstado"));
			  recordatorio.setIdVehiculo(rs.getInt("idVehiculo"));
			  recordatorio.setPatente(rs.getString("patente"));
			  recordatorio.setNombreEmpresa(rs.getString("nombre"));
			  recordatorio.setIdRecordatorio(rs.getInt("idRecordatorio"));
			  
			  recordatorios.add(recordatorio);
		  }
		  
	  } catch(Exception e) {
		  e.printStackTrace();
	  }
	  return recordatorios;
  }
  public List<Recordatorio> obtenerTodosDeEmpresa(Empresa empresa) {
	  List<Recordatorio> recordatorios = new ArrayList<>();
	  String sql = SELECT_EMPRESA;
	  
	  if(empresa != null) {
		  sql += " and e.idEmpresa == ?";
	  }
	  try(
			  Connection conn = Conexion.conectar();
			  PreparedStatement ps = conn.prepareStatement(sql);
			  
			  ){
		  
		  if(empresa != null) {
			  ps.setInt(1, empresa.getIdEmpresa());
		  }
		  
		  ResultSet rs = ps.executeQuery();
		  
		  while(rs.next()) {
			  
			  Recordatorio recordatorio = new Recordatorio();
			  
			  recordatorio.setDescripcion(rs.getString("descripcion"));
			  recordatorio.setFechaRecordar(LocalDate.parse(rs.getString("fechaRecordar")));
			  recordatorio.setFechaRegistro(LocalDate.parse(rs.getString("fechaRegistro")));
			  recordatorio.setIdEstado(rs.getInt("idEstado"));
			  recordatorio.setIdVehiculo(rs.getInt("idVehiculo"));
			  recordatorio.setPatente(rs.getString("patente"));
			  recordatorio.setNombreEmpresa(rs.getString("nombre"));
			  recordatorio.setIdRecordatorio(rs.getInt("idRecordatorio"));
			  
			  recordatorios.add(recordatorio);
		  }
		  
	  } catch(Exception e) {
		  e.printStackTrace();
	  }
	  return recordatorios;
  }
  
  public void actualizar(Recordatorio recordatorio) {
	  try (
			  Connection conn = Conexion.conectar();
			  PreparedStatement ps = conn.prepareStatement(ACTUALIZAR)
			  ){

			     ps.setString(1,recordatorio.getDescripcion());
			     ps.setString(2,recordatorio.getFechaRecordar().toString());
			     ps.setInt(3, recordatorio.getIdEstado());
			     ps.setInt(4, recordatorio.getIdRecordatorio());
			 
			     ps.executeUpdate();

			 } catch(Exception e) {
			        e.printStackTrace();
	  }
  }
  
  public List<Recordatorio> obtenerTodoDeVehiculo(int idVehiculo) {
		List<Recordatorio> recordatorios = new ArrayList<>();
		try(
		        Connection conn = Conexion.conectar();
				PreparedStatement ps = conn.prepareStatement(SELECT_VEHICULO);
		        
		    ){
				ps.setInt(1, idVehiculo);
				
			    ResultSet rs = ps.executeQuery();

		        while(rs.next()) {
		        	
		        	Recordatorio recordatorio = new Recordatorio();

		        	recordatorio.setDescripcion(rs.getString("descripcion"));
		        	recordatorio.setFechaRecordar(LocalDate.parse(rs.getString("fechaRecordar")));
		        	recordatorio.setFechaRegistro(LocalDate.parse(rs.getString("fechaRegistro")));
		        	recordatorio.setIdEstado(rs.getInt("idEstado"));
		        	recordatorio.setIdVehiculo(rs.getInt("idVehiculo"));
		        	recordatorio.setPatente(rs.getString("patente"));
		        	recordatorio.setIdRecordatorio(rs.getInt("idRecordatorio"));
		   
		        	recordatorios.add(recordatorio);
		        }

		    } catch(Exception e) {
		        e.printStackTrace();
		    }
		return recordatorios;
	}
  

  public void insertar(Recordatorio recordatorio) {
	  try (
				 Connection conn = Conexion.conectar();
		         PreparedStatement ps = conn.prepareStatement(INSERTAR)
			){
				 ps.setInt(1, recordatorio.getIdVehiculo());
				 ps.setString(2, recordatorio.getFechaRegistro().toString());
				 ps.setString(3, recordatorio.getFechaRecordar().toString());
				 ps.setString(4, recordatorio.getDescripcion());
				 ps.setInt(5, recordatorio.getIdEstado());
				 
		         ps.executeUpdate();
		         
			}catch(Exception e) {
				if(e.getMessage().contains("UNIQUE")) {
			        System.out.println(
			            "Ya existe ese id."
			        );
			    }
			    else {
			        e.printStackTrace();
			    }
	 }
  }
  
}
