package com.uisrael.consumoweb.model.dto.response;

import java.time.LocalDate;

public class JugadorResponseDto {
	
	private int idJugador;
	private String nombre;
	private String apellido;
	private int numero;
	private String ci;
	private LocalDate fechaNacimiento;
	private boolean estadoRegistro;
	
	
	// Muchos jugadores tienes una sola seleccion
	private int idSeleccion;
	
	
	
	public int getIdSeleccion() {
		return idSeleccion;
	}
	public void setIdSeleccion(int idSeleccion) {
		this.idSeleccion = idSeleccion;
	}
	public int getIdJugador() {
		return idJugador;
	}
	public void setIdJugador(int idJugador) {
		this.idJugador = idJugador;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getApellido() {
		return apellido;
	}
	public void setApellido(String apellido) {
		this.apellido = apellido;
	}
	public int getNumero() {
		return numero;
	}
	public void setNumero(int numero) {
		this.numero = numero;
	}
	public String getCi() {
		return ci;
	}
	public void setCi(String ci) {
		this.ci = ci;
	}
	public LocalDate getFechaNacimiento() {
		return fechaNacimiento;
	}
	public void setFechaNacimiento(LocalDate fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}
	public boolean isEstadoRegistro() {
		return estadoRegistro;
	}
	public void setEstadoRegistro(boolean estadoRegistro) {
		this.estadoRegistro = estadoRegistro;
	}
	
	

}
