package model;

import java.time.LocalDate;

public class Reparacion {
	private int idReparacion;
	private int idVehiculo;
	private int idEstado;
	private LocalDate fechaReparacion;
	private String descripcion;
	private String patente;
	

	public Reparacion() {}


	public String getPatente() {
		return patente;
	}

	public void setPatente(String patente) {
		this.patente = patente;
	}


	public int getIdReparacion() {
		return idReparacion;
	}


	public void setIdReparacion(int idReparacion) {
		this.idReparacion = idReparacion;
	}


	public int getIdVehiculo() {
		return idVehiculo;
	}


	public void setIdVehiculo(int idVehiculo) {
		this.idVehiculo = idVehiculo;
	}


	public int getIdEstado() {
		return idEstado;
	}


	public void setIdEstado(int idEstado) {
		this.idEstado = idEstado;
	}


	public LocalDate getFechaReparacion() {
		return fechaReparacion;
	}


	public void setFechaReparacion(LocalDate localDate) {
		this.fechaReparacion = localDate;
	}


	public String getDescripcion() {
		return descripcion;
	}


	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	
	
}
