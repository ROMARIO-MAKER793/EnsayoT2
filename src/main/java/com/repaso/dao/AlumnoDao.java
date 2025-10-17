package com.repaso.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;


import com.repaso.interfaces.IAlumno;
import com.repaso.modelo.ClassAlumno;

public class AlumnoDao implements IAlumno{

	@Override
	public void registrarAlumno(ClassAlumno classalumno) {
		
		EntityManagerFactory  conex = Persistence.createEntityManagerFactory("RepasoExamenT2"); 
		
		EntityManager em = conex.createEntityManager();
		
		em.getTransaction().begin();
		
		em.persist(classalumno);
		
		em.getTransaction().commit();
		
		em.close();
		
		System.out.println("Se agrego correctamente a la BD****");
	}

	@Override
	public void actualizarAlumno(ClassAlumno classalumno) {
		
		EntityManagerFactory  conex = Persistence.createEntityManagerFactory("RepasoExamenT2"); 
		
		EntityManager em = conex.createEntityManager();
		
		em.getTransaction().begin();
		
		em.merge(classalumno);
		
		em.getTransaction().commit();
		
		em.close();
		
		System.out.println("Se actualizo correctamente en la BD***");
		
	}

	@Override
	public void eliminarAlumno(ClassAlumno classalumno) {
		
		EntityManagerFactory  conex = Persistence.createEntityManagerFactory("RepasoExamenT2"); 
		
		EntityManager em = conex.createEntityManager();
		
		em.getTransaction().begin();
		
		ClassAlumno elim = em.merge(classalumno);
		
		em.remove(elim);
		
		em.getTransaction().commit();
		
		em.close();
		
		
	}

	@Override
	public List<ClassAlumno> listaAlumnos() {
		
		// Establecemos conexion con la unidad de persistencia
		
				EntityManagerFactory conex = Persistence.createEntityManagerFactory("RepasoExamenT2");
				
				// Manejador de Entidades
				
				EntityManager em = conex.createEntityManager();
				
				// Realizamos el proceso
					// Iniciar la transaccion
				
				em.getTransaction().begin();
				
				// Aplicamos JPQL se basa en entidades
				
				List<ClassAlumno> listado = em.createQuery("select e from ClassAlumno e", ClassAlumno.class).getResultList();
				
				// Confirmamos
				
				em.getTransaction().commit();
				
				// Cerramos
				
				em.close();
				
				
				return listado;
	}

	@Override
	public ClassAlumno buscarAlumno(ClassAlumno classalumno) {

	EntityManagerFactory conex = Persistence.createEntityManagerFactory("RepasoExamenT2");
		
		// Manejador de Entidades segun la unidad de persistencia
		
		EntityManager em = conex.createEntityManager();
		
		// Realizamos el proceso
		
		// Iniciar la transaccion
		
		em.getTransaction().begin();
		
		ClassAlumno buscar =  em.find(ClassAlumno.class  , classalumno.getIdAlumno());
		
		em.getTransaction().commit();
		
		em.close();
		
		
		return buscar;
	}
	
	

}
