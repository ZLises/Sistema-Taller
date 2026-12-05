package model;

import constantes.Estados;

public class Empresa {
	private int idEmpresa;
	private String nombre;
	private int idEstado;
	
	public Empresa() {}
	
	public int getIdEmpresa() {
		return idEmpresa;
	}
	public void setIdEmpresa(int idEmpresa) {
		this.idEmpresa = idEmpresa;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getIdEstado() {
		return idEstado;
	}
	public void setIdEstado(int idEstado) {
		this.idEstado = idEstado;
	}
	@Override
	public String toString() {
		if(idEstado == Estados.INACTIVO) {
			return nombre + " (INACTIVO)";
		}
	    return nombre;
	}
	@Override
	public boolean equals(Object obj) {

	    if (this == obj)
	        return true;

	    if (obj == null ||
	        getClass() != obj.getClass())
	        return false;

	    Empresa otra = (Empresa) obj;

	    return idEmpresa == otra.idEmpresa;
	}
	@Override
	public int hashCode() {
	    return Integer.hashCode(idEmpresa);
	}
}
