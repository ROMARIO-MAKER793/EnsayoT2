package com.repaso.interfaces;

import java.util.List;

import com.repaso.modelo.ClassAlumno;

public interface IAlumno {
	
	void registrarAlumno(ClassAlumno classalumno);
	void actualizarAlumno(ClassAlumno classalumno);
	void eliminarAlumno(ClassAlumno classalumno);
	List<ClassAlumno> listaAlumnos();
	ClassAlumno buscarAlumno(ClassAlumno classalumno);

}
