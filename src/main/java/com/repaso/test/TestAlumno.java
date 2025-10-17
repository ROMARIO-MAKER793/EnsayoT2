package com.repaso.test;


import com.repaso.modelo.ClassAlumno;
import com.repaso.dao.AlumnoDao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.List;

public class TestAlumno {

	public static void main(String[] args) {
		
		
		//Registrar Alumno
		
	/*	AlumnoDao crud = new AlumnoDao();
		ClassAlumno emp = new ClassAlumno();
		
		emp.setNombre("Ana");
		emp.setApellidos("Contreras");
		emp.setSigno("Tauro");
		
		crud.registrarAlumno(emp);
		
		System.out.println(" El Alumno " + emp + " Se Registrado Correctamente en la BD**");
    }
	*/
		
		//Actualizar alumno
		
		/*AlumnoDao crud = new AlumnoDao();
		ClassAlumno emp = new ClassAlumno();
		
		emp.setIdAlumno(4);
		emp.setNombre("Ana");
		emp.setApellidos("Rodriguez");
		emp.setSigno("Geminis");
		
		crud.actualizarAlumno(emp);
		
		System.out.println("El alumno se ha modificado exitosamente");
		*/
		
		//Eliminar alumno
		/*
		AlumnoDao crud = new AlumnoDao();
		ClassAlumno emp = new ClassAlumno();
		
		emp.setIdAlumno(4);
		
		crud.eliminarAlumno(emp);
		
		System.out.println("Alumno eliminado exitosamente");*/
		
		
		// Listar Alumno
		
		AlumnoDao crud = new AlumnoDao();
		ClassAlumno emp = new ClassAlumno();
		
		
		List<ClassAlumno> listadoAlumno = crud.listaAlumnos();
		
		for(ClassAlumno lista : listadoAlumno){
			
			System.out.println("IdEmpleado: " + lista.getIdAlumno() + 
			
					"Nombre: " + lista.getNombre() +
					"Apellido: " + lista.getApellidos() +
					"Signo: " + lista.getSigno()
					);
			
		
			
		}
	}
	
	
}
