package model;

import java.time.LocalDate;

public class Recordatorio {
  private int idRecordatorio;
  private int idVehiculo;
  private int idEstado;
  private LocalDate fechaRegistro;
  private LocalDate fechaRecordar;
  private String descripcion;
  private String patente;
  private String nombreEmpresa;
  
  
  public Recordatorio() {}
  
  public String getNombreEmpresa() {
	return nombreEmpresa;
  }

  public void setNombreEmpresa(String nombreEmpresa) {
	this.nombreEmpresa = nombreEmpresa;
  }

  public String getPatente() {
	return patente;
}

  public void setPatente(String patente) {
	this.patente = patente;
  }


  public int getIdRecordatorio() {
	return idRecordatorio;
  }

  public void setIdRecordatorio(int idRecordatorio) {
	this.idRecordatorio = idRecordatorio;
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

  public LocalDate getFechaRegistro() {
	return fechaRegistro;
  }

  public void setFechaRegistro(LocalDate fechaRegistro) {
	this.fechaRegistro = fechaRegistro;
  }

  public LocalDate getFechaRecordar() {
	return fechaRecordar;
  }

  public void setFechaRecordar(LocalDate fechaRecordar) {
	this.fechaRecordar = fechaRecordar;
  }

  public String getDescripcion() {
	return descripcion;
  }

  public void setDescripcion(String descripcion) {
	this.descripcion = descripcion;
  }
  
  
}
