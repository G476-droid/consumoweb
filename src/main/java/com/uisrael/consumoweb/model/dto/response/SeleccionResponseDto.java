package com.uisrael.consumoweb.model.dto.response;


public class SeleccionResponseDto {
	
	private int idSeleccion;
	private String nombre;
	private String descripcion;
	private Boolean estadoRegistro;
	
	
	// muchoas selecciones pertenecesn a un solo grupo
	private int idGrupo;
	
	
	
	public int getIdSeleccion() {
		return idSeleccion;
	}
	public void setIdSeleccion(int idSeleccion) {
		this.idSeleccion = idSeleccion;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public Boolean getEstadoRegistro() {
		return estadoRegistro;
	}
	public void setEstadoRegistro(Boolean estadoRegistro) {
		this.estadoRegistro = estadoRegistro;
	}
	public int getIdGrupo() {
		return idGrupo;
	}
	public void setIdGrupo(int idGrupo) {
		this.idGrupo = idGrupo;
	}
	
	

}
