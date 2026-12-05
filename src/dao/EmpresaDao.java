package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import constantes.Estados;
import database.Conexion;
import model.Empresa;

public class EmpresaDao {

	private static final String INSERTAR = " INSERT INTO Empresa(nombre, idEstado) VALUES (?,?)";
	private static final String SELECT = "SELECT * FROM Empresa where idEstado == 1";
	private static final String SELECT_1 = "SELECT * FROM Empresa where idEmpresa == ?";
	private static final String ACTUALIZAR = "UPDATE Empresa SET nombre = ?, idEstado = ? WHERE idEmpresa = ? and idEstado == 1";
	private static final String BAJA = "Update Empresa set idEstado = ? where idEmpresa == ? and idEstado == 1";
	public EmpresaDao() {};
	
	public Empresa obtenerPorId(int idEmpresa) {
		    try(
		        Connection conn = Conexion.conectar();
		    	PreparedStatement ps = conn.prepareStatement(SELECT_1)
		    ){
		    	Empresa empresa = new Empresa();
		    	ps.setInt(1, idEmpresa);
		    	ResultSet rs = ps.executeQuery();

		        if(rs.next()) {

		            empresa.setIdEmpresa(rs.getInt("idEmpresa"));

		            empresa.setNombre(rs.getString("nombre"));

		            empresa.setIdEstado(rs.getInt("idEstado"));

		            return empresa;
		        }

		    } catch(Exception e) {
		        e.printStackTrace();
		    }
		
		return null;
	}
	
	public boolean insertar(Empresa empresa) {
		try (
			 Connection conn = Conexion.conectar();
	         PreparedStatement ps = conn.prepareStatement(INSERTAR)
		){
			 ps.setString(1, empresa.getNombre());
	         ps.setInt(2, empresa.getIdEstado());

	         System.out.println("INSERTO");
	         ps.executeUpdate();
	         
	         return true;
		}catch(Exception e) {
			if(e.getMessage().contains("UNIQUE")) {
		        return false;
		    }
		    else {
		        e.printStackTrace();
		        return false;
		    }
		}
	}
	
	public List<Empresa> obtenerTodas(){
		List<Empresa> empresas =
	            new ArrayList<>();

	    try(
	        Connection conn = Conexion.conectar();
	        Statement stmt = conn.createStatement();
	        ResultSet rs = stmt.executeQuery(SELECT)
	    ){

	        while(rs.next()) {

	            Empresa empresa = new Empresa();

	            empresa.setIdEmpresa(rs.getInt("idEmpresa"));

	            empresa.setNombre(rs.getString("nombre"));

	            empresa.setIdEstado(rs.getInt("idEstado"));

	            empresas.add(empresa);
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return empresas;
	}
	
	
	public void actualizar(Empresa empresa) {
	    try (
	        Connection conn = Conexion.conectar();
	        PreparedStatement ps = conn.prepareStatement(ACTUALIZAR)
	     ){

	        ps.setString(1,empresa.getNombre());

	        ps.setInt(2,empresa.getIdEstado());

	        ps.setInt(3,empresa.getIdEmpresa());

	        ps.executeUpdate();

	    } catch(Exception e) {
	        e.printStackTrace();
	    }
	}
	
	public void darDeBaja(Empresa empresa) {
		
		
		try (
	            Connection conn = Conexion.conectar();
				PreparedStatement ps = conn.prepareStatement(BAJA)
	        ){
			ps.setInt(1, Estados.INACTIVO);
			ps.setInt(2, empresa.getIdEmpresa());
			
			ps.executeUpdate();
		}catch(Exception e) {
	        	e.printStackTrace();
	    }
	}
}
