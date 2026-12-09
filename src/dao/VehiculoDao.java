package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import constantes.Estados;
import database.Conexion;
import model.Vehiculo;

public class VehiculoDao {
	private static final String INSERTAR = " INSERT INTO Vehiculo(patente, color, marca, modelo, idEmpresa, idEstado) VALUES (?,?,?,?,?,?)";
	private static final String SELECT = "SELECT v.patente, v.color,v.modelo,v.marca,v.idEmpresa,v.idEstado,e.nombre, v.idVehiculo FROM Vehiculo v inner join Empresa e on e.idEmpresa == v.idEmpresa where v.idEstado == 1";
	private static final String ACTUALIZAR = "UPDATE Vehiculo SET patente = ?, color = ?, modelo = ?, marca = ?, idEmpresa = ?, idEstado = ? WHERE idVehiculo = ?";
	private static final String BAJA = "Update Vehiculo set idEstado = ? where idVehiculo == ? and idEstado == 1";
	private static final String ALTA = "Update Vehiculo set idEstado = ? where idVehiculo == ?";
	private static final String BUSCAR_PATENTE = "Select * from Vehiculo v inner join Empresa e on v.idEmpresa == e.idEmpresa where v.patente == ?";
	private static final String BUSCAR_POR_EMPRESA = "Select * from Vehiculo v inner join Empresa e on v.idEmpresa == e.idEmpresa where v.idEmpresa == ? and v.idEstado == 1";
	private static final String BUSCAR_ID = "Select * from Vehiculo v inner join Empresa e on v.idEmpresa == e.idEmpresa where v.idVehiculo == ?";
	
	public List<Vehiculo> buscarPorEmpresa(int idEmpresa) {
		
		List <Vehiculo> vehiculos = new ArrayList<>();
		
		try(
		        Connection conn = Conexion.conectar();
				PreparedStatement ps = conn.prepareStatement(BUSCAR_POR_EMPRESA);
		        
		    ){
			
				ps.setInt(1,idEmpresa);
				
			    ResultSet rs = ps.executeQuery();

		        while(rs.next()) {
		        	
		        	Vehiculo vehiculo = new Vehiculo();

		        	vehiculo.setPatente(rs.getString("patente"));
		        	vehiculo.setColor(rs.getString("color"));
		        	vehiculo.setMarca(rs.getString("marca"));
		        	vehiculo.setModelo(rs.getString("modelo"));
		        	vehiculo.setIdEmpresa(rs.getInt("idEmpresa"));
		        	vehiculo.setIdEstado(rs.getInt("idEstado"));
		        	vehiculo.setNombreEmpresa(rs.getString("nombre"));
		        	vehiculo.setIdVehiculo(rs.getInt("idVehiculo"));

		        	vehiculos.add(vehiculo);
		        }

		    } catch(Exception e) {
		        e.printStackTrace();
		    }
		
		return vehiculos;
	}
	
	public Vehiculo buscarPorPatente(String patente) {
		try(
				Connection conn = Conexion.conectar();
				PreparedStatement ps = conn.prepareStatement(BUSCAR_PATENTE);
		   ){
				
			    ps.setString(1, patente);
			    
				ResultSet rs = ps.executeQuery();
				
				if(rs.next()) {
					Vehiculo vehiculo = new Vehiculo();
					
					vehiculo.setPatente(rs.getString("patente"));
					vehiculo.setColor(rs.getString("color"));
					vehiculo.setModelo(rs.getString("modelo"));
					vehiculo.setMarca(rs.getString("marca"));
					vehiculo.setIdEstado(rs.getInt("idEstado"));
					vehiculo.setIdEmpresa(rs.getInt("idEmpresa"));
					vehiculo.setIdVehiculo(rs.getInt("idVehiculo"));
					vehiculo.setNombreEmpresa(rs.getString("nombre"));
					
					return vehiculo;
				}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return null;
	}
	
	public void darDeBaja(int idVehiculo) {
		try (
	            Connection conn = Conexion.conectar();
				PreparedStatement ps = conn.prepareStatement(BAJA)
	        ){
			ps.setInt(1, Estados.INACTIVO);
			ps.setInt(2, idVehiculo);
			
			ps.executeUpdate();
		}catch(Exception e) {
	        	e.printStackTrace();
	    }
	}
	public void darDeAlta(int idVehiculo) {
		try (
	            Connection conn = Conexion.conectar();
				PreparedStatement ps = conn.prepareStatement(ALTA)
	        ){
			ps.setInt(1, Estados.ACTIVO);
			ps.setInt(2, idVehiculo);
			
			ps.executeUpdate();
		}catch(Exception e) {
	        	e.printStackTrace();
	    }
	}
	public boolean actualizar(Vehiculo vehiculo) {
		 try (
			  Connection conn = Conexion.conectar();
			  PreparedStatement ps = conn.prepareStatement(ACTUALIZAR)
			  ){

			     ps.setString(1,vehiculo.getPatente());
			     ps.setString(2,vehiculo.getColor());
			     ps.setString(3,vehiculo.getModelo());
			     ps.setString(4,vehiculo.getMarca());
			     ps.setInt(5, vehiculo.getIdEmpresa());
			     ps.setInt(6, vehiculo.getIdEstado());		
			     
			     ps.setInt(7, vehiculo.getIdVehiculo());
			     
			     //ps.executeUpdate();

			     int filas = ps.executeUpdate();

			     System.out.println(
			         "Filas actualizadas: " + filas
			     );
			     return true;
			 } catch(Exception e) {
			        e.printStackTrace();
			        return false;
			 }
	}
	
	public List<Vehiculo> obtenerTodos() {
		List<Vehiculo> vehiculos = new ArrayList<>();
		
		try(
		        Connection conn = Conexion.conectar();
		        Statement stmt = conn.createStatement();
		        ResultSet rs = stmt.executeQuery(SELECT)
		    ){

		        while(rs.next()) {
		        	
		        	Vehiculo vehiculo = new Vehiculo();

		        	vehiculo.setPatente(rs.getString("patente"));
		        	vehiculo.setColor(rs.getString("color"));
		        	vehiculo.setMarca(rs.getString("marca"));
		        	vehiculo.setModelo(rs.getString("modelo"));
		        	vehiculo.setIdEmpresa(rs.getInt("idEmpresa"));
		        	vehiculo.setIdEstado(rs.getInt("idEstado"));
		        	vehiculo.setNombreEmpresa(rs.getString("nombre"));
		        	vehiculo.setIdVehiculo(rs.getInt("idVehiculo"));

		        	vehiculos.add(vehiculo);
		        }

		    } catch(Exception e) {
		        e.printStackTrace();
		    }
		return vehiculos;
	}
	
	public boolean insertar(Vehiculo vehiculo) {
		try (
			 Connection conn = Conexion.conectar();
	         PreparedStatement ps = conn.prepareStatement(INSERTAR)
		){
			 ps.setString(1, vehiculo.getPatente());
			 ps.setString(2, vehiculo.getColor());
			 ps.setString(3, vehiculo.getMarca());
			 ps.setString(4, vehiculo.getModelo());
			 ps.setInt(5, vehiculo.getIdEmpresa());
			 ps.setInt(6, Estados.ACTIVO);

	         ps.executeUpdate();
	         
		}catch(Exception e) {
			if(e.getMessage().contains("UNIQUE")) {
		        return false;
		    }
		    else {
		        e.printStackTrace();
		        return false;
		    }
		}
		return true;
	}

	public Vehiculo buscarPorId(int idVehiculo) {
		try(
				Connection conn = Conexion.conectar();
				PreparedStatement ps = conn.prepareStatement(BUSCAR_ID);
		   ){
				
			    ps.setInt(1, idVehiculo);
			    
				ResultSet rs = ps.executeQuery();
				
				if(rs.next()) {
					Vehiculo vehiculo = new Vehiculo();
					
					vehiculo.setPatente(rs.getString("patente"));
					vehiculo.setColor(rs.getString("color"));
					vehiculo.setModelo(rs.getString("modelo"));
					vehiculo.setMarca(rs.getString("marca"));
					vehiculo.setIdEstado(rs.getInt("idEstado"));
					vehiculo.setIdEmpresa(rs.getInt("idEmpresa"));
					vehiculo.setIdVehiculo(rs.getInt("idVehiculo"));
					vehiculo.setNombreEmpresa(rs.getString("nombre"));
					
					return vehiculo;
				}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return null;
	}
}
