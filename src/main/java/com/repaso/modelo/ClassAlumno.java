package com.repaso.modelo;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="alumnos")
public class ClassAlumno {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int idAlumno;
	private String nombre;
	private String apellidos;
	private String signo;
	
	
	public ClassAlumno() {
		//super();
	}


	public ClassAlumno(int idAlumno, String nombre, String apellidos, String signo) {
		//super();
		this.idAlumno = idAlumno;
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.signo = signo;
	}


	public int getIdAlumno() {
		return idAlumno;
	}


	public void setIdAlumno(int idAlumno) {
		this.idAlumno = idAlumno;
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public String getApellidos() {
		return apellidos;
	}


	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}


	public String getSigno() {
		return signo;
	}


	public void setSigno(String signo) {
		this.signo = signo;
	}
	
	@Override
	public String toString() {
	    return nombre + " " + apellidos;
	}

	

}
