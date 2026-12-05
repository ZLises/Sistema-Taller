package database;

import java.sql.Connection;
import java.sql.Statement;

public class DataBaseInitializer {
	
	private static final String SQLESTADO = "CREATE TABLE IF NOT EXISTS Estado(\n"+
	        "idEstado INTEGER PRIMARY KEY AUTOINCREMENT,\n" +
	        "descripcion TEXT NOT NULL UNIQUE\n" +
	        ");" ;
	private static final String SQLEMPRESA = "CREATE TABLE IF NOT EXISTS Empresa (\r\n"
			+ "					    idEmpresa INTEGER PRIMARY KEY AUTOINCREMENT,\r\n"
			+ "					    nombre TEXT NOT NULL UNIQUE,\r\n"
			+ "					    idEstado INTEGER NOT NULL,\r\n"
			+ "					\r\n"
			+ "					    FOREIGN KEY (idEstado)\r\n"
			+ "					        REFERENCES Estado(idEstado)\r\n"
			+ "					);";
	
	private static final String SQLVEHICULO = "CREATE TABLE IF NOT EXISTS Vehiculo (\r\n"
			+ "					    idVehiculo INTEGER PRIMARY KEY AUTOINCREMENT,\r\n"
			+ "					    patente TEXT NOT NULL UNIQUE,\r\n"
			+ "					    color TEXT NOT NULL,\r\n"
			+ "					    marca TEXT NOT NULL,\r\n"
			+ "					    modelo TEXT NOT NULL,\r\n"
			+ "					    idEmpresa INTEGER NOT NULL,\r\n"
			+ "					    idEstado INTEGER NOT NULL,\r\n"
			+ "					\r\n"
			+ "					    FOREIGN KEY (idEmpresa)\r\n"
			+ "					        REFERENCES Empresa(idEmpresa),\r\n"
			+ "					\r\n"
			+ "					    FOREIGN KEY (idEstado)\r\n"
			+ "					        REFERENCES Estado(idEstado)\r\n"
			+ "					);\r\n"
			+ "					";
	
	private static final String SQLREPARACION = "CREATE TABLE IF NOT EXISTS Reparacion (\r\n"
			+ "					    idReparacion INTEGER PRIMARY KEY AUTOINCREMENT,\r\n"
			+ "					    idVehiculo INTEGER NOT NULL,\r\n"
			+ "					    fechaReparacion DATE NOT NULL,\r\n"
			+ "					    descripcion TEXT NOT NULL,\r\n"
			+ "					    idEstado INTEGER NOT NULL,\r\n"
			+ "					\r\n"
			+ "					    FOREIGN KEY (idVehiculo)\r\n"
			+ "					        REFERENCES Auto(idVehiculo),\r\n"
			+ "					\r\n"
			+ "					    FOREIGN KEY (idEstado)\r\n"
			+ "					        REFERENCES Estado(idEstado)\r\n"
			+ "					);";
	
	private static final String SQLRECORDATORIO = "CREATE TABLE IF NOT EXISTS Recordatorio (\r\n"
			+ "					    idRecordatorio INTEGER PRIMARY KEY AUTOINCREMENT,\r\n"
			+ "					    idVehiculo INTEGER NOT NULL,\r\n"
			+ "					    fechaRegistro DATE NOT NULL,\r\n"
			+ "					    fechaRecordar DATE NOT NULL,\r\n"
			+ "					    descripcion TEXT NOT NULL,\r\n"
			+ "					    idEstado INTEGER NOT NULL,\r\n"
			+ "					\r\n"
			+ "					    FOREIGN KEY (idVehiculo)\r\n"
			+ "					        REFERENCES Vehiculo(idVehiculo),\r\n"
			+ "					\r\n"
			+ "					    FOREIGN KEY (idEstado)\r\n"
			+ "					        REFERENCES Estado(idEstado)\r\n"
			+ "					);";

	public static void inicializar() {
		
		try (
	            Connection conn = Conexion.conectar();
	            Statement stmt = conn.createStatement()
	        ) {

	            stmt.execute("""
	                PRAGMA foreign_keys = ON;
				""");
	            
	            stmt.execute(SQLESTADO);
	            stmt.execute(SQLEMPRESA);
	            stmt.execute(SQLVEHICULO);
	            stmt.execute(SQLREPARACION);
	            stmt.execute(SQLRECORDATORIO);
	            
	            stmt.execute("""
	            		INSERT OR IGNORE INTO Estado
	            		(idEstado, descripcion)
	            		VALUES
	            		(1,'ACTIVO');
	            """);

	            stmt.execute("""
	            		INSERT OR IGNORE INTO Estado
	            		(idEstado, descripcion)
	            		VALUES
	            		(2,'INACTIVO');
	            """);

	            stmt.execute("""
	            		INSERT OR IGNORE INTO Estado
	            		(idEstado, descripcion)
	            		VALUES
	            		(3,'PENDIENTE');
	            """);

	            stmt.execute("""
	            		INSERT OR IGNORE INTO Estado
	            		(idEstado, descripcion)
	            		VALUES
	            		(4,'REALIZADO');
	            """);	            

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	}
}
