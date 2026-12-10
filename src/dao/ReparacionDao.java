package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import constantes.Estados;
import database.Conexion;
import model.Reparacion;

public class ReparacionDao {

	private static final String INSERTAR = "INSERT INTO Reparacion(idVehiculo,fechaReparacion,descripcion,idEstado) VALUES (?,?,?,?)";
	private static final String SELECT = "Select * from Reparacion r inner join Vehiculo v on r.idVehiculo == v.idVehiculo where v.idVehiculo == ? and r.idEstado == 1 order by r.idReparacion desc";
	private static final String SELECT_TODAS = "Select * from Reparacion r inner join Vehiculo v on r.idVehiculo == v.idVehiculo where r.idEstado == 1";
	private static final String BAJA = "Update Reparacion set idEstado = ? where idReparacion == ?";
	private static final String SELECT_1 = "Select * from Reparacion r inner join Vehiculo v on r.idVehiculo == v.idVehiculo where r.idReparacion == ? and r.idEstado == 1";
	private static final String ACTUALIZAR = "UPDATE Reparacion SET descripcion = ? WHERE idReparacion = ?";
	
	public void actualizarDescripcion(Reparacion reparacion) {
		try (
				  Connection conn = Conexion.conectar();
				  PreparedStatement ps = conn.prepareStatement(ACTUALIZAR)
				  ){

				     ps.setString(1,reparacion.getDescripcion());
				     ps.setInt(2,reparacion.getIdReparacion());
				     
				     ps.executeUpdate();

				 } catch(Exception e) {
				        e.printStackTrace();
		}
	}
	
	public void darDeBaja(int idReparacion) {
		try (
	            Connection conn = Conexion.conectar();
				PreparedStatement ps = conn.prepareStatement(BAJA)
	        ){
			ps.setInt(1, Estados.INACTIVO);
			ps.setInt(2, idReparacion);
			
			ps.executeUpdate();
		}catch(Exception e) {
	        	e.printStackTrace();
	    }
	}
	
	public List<Reparacion> obtenerTodoDeVehiculo(int idVehiculo) {
		List<Reparacion> reparaciones = new ArrayList<>();
		try(
		        Connection conn = Conexion.conectar();
				PreparedStatement ps = conn.prepareStatement(SELECT);
		        
		    ){
				ps.setInt(1, idVehiculo);
				
			    ResultSet rs = ps.executeQuery();

		        while(rs.next()) {
		        	
		        	Reparacion reparacion = new Reparacion();

		        	reparacion.setFechaReparacion(LocalDate.parse(rs.getString("fechaReparacion")));
		        	reparacion.setDescripcion(rs.getString("descripcion"));
		        	reparacion.setIdVehiculo(rs.getInt("idVehiculo"));
		        	reparacion.setIdEstado(rs.getInt("idEstado"));
		        	reparacion.setPatente(rs.getString("patente"));
		        	reparacion.setIdReparacion(rs.getInt("idReparacion"));
		        	reparacion.setPatente(rs.getString("patente"));
		        	
		        	reparaciones.add(reparacion);
		        }

		    } catch(Exception e) {
		        e.printStackTrace();
		    }
		return reparaciones;
	}
	public List<Reparacion> obtenerTodas() {
		List<Reparacion> reparaciones = new ArrayList<>();
		try(
				Connection conn = Conexion.conectar();
				PreparedStatement ps = conn.prepareStatement(SELECT_TODAS);
				
				){
			
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				
				Reparacion reparacion = new Reparacion();
				
				reparacion.setFechaReparacion(LocalDate.parse(rs.getString("fechaReparacion")));
				reparacion.setDescripcion(rs.getString("descripcion"));
				reparacion.setIdVehiculo(rs.getInt("idVehiculo"));
				reparacion.setIdEstado(rs.getInt("idEstado"));
				reparacion.setPatente(rs.getString("patente"));
				reparacion.setIdReparacion(rs.getInt("idReparacion"));
				reparacion.setPatente(rs.getString("patente"));
				
				reparaciones.add(reparacion);
			}
			
		} catch(Exception e) {
			e.printStackTrace();
		}
		return reparaciones;
	}
	
	
	public void insertar(Reparacion reparacion) {
		try (
				 Connection conn = Conexion.conectar();
		         PreparedStatement ps = conn.prepareStatement(INSERTAR)
		){
				 ps.setInt(1, reparacion.getIdVehiculo());
				 ps.setString(2, reparacion.getFechaReparacion().toString());
				 ps.setString(3,reparacion.getDescripcion());
				 ps.setInt(4, reparacion.getIdEstado());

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

	public Reparacion obtenerPorId(int idReparacion) {
			try (
	            Connection conn = Conexion.conectar();
				PreparedStatement ps = conn.prepareStatement(SELECT_1)
	        ){
			ps.setInt(1, idReparacion);
			
			ResultSet rs = ps.executeQuery();
			Reparacion reparacion = new Reparacion();
			reparacion.setDescripcion(rs.getString("descripcion"));
			reparacion.setFechaReparacion(LocalDate.parse(rs.getString("fechaReparacion")));
			reparacion.setIdEstado(rs.getInt("idEstado"));
			reparacion.setIdReparacion(rs.getInt("idReparacion"));
			reparacion.setIdVehiculo(rs.getInt("idVehiculo"));
			reparacion.setPatente(rs.getString("patente"));
			
			return reparacion;
		}catch(Exception e) {
	        	e.printStackTrace();
	    }
		return null;
	}
	
}
