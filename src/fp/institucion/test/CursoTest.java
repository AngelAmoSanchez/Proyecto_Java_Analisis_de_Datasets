package fp.institucion.test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import fp.common.Genero;
import fp.institucion.Curso;
import fp.institucion.CursoImpl;
import fp.institucion.Empresa;

public class CursoTest {

	public static void main(String[] args) {
		//	Entrega 1
		Curso c0= null;
		Curso c1= null;
		Curso c2= null;
		Curso c3= null;
		Curso c4= null;
		try {
			List<String> i0 = new ArrayList<String>();
			i0.add("Khurram Afridi");
			
			List<String> i1 = new ArrayList<String>();
			i1.add("Eric Grimson");
			i1.add("John Guttag");
			i1.add("Chris Terman");
			
			List<String> i2 = new ArrayList<String>();
			i2.add("Khurram Afridi");
			
			List<String> i3 = new ArrayList<String>();
			i3.add("Michael Cima");

			
			 c0= new CursoImpl(Empresa.MITX, LocalDate.of(2012,5,9), "Circuits and Electronics", i0, true, 36105, 418.94, new Genero(8.28,11.72)); 
			 c1= new CursoImpl(Empresa.MITX, LocalDate.of(2012,5,26), "Introduction to Computer Science and Programming", i1, true, 62709, 884.04, new Genero(83.5,16.5));
			 c2= new CursoImpl(Empresa.MITX, LocalDate.of(2012,5,9), "Circuits and Electronics", i2, true, 36105, 418.94, new Genero(8.28,11.72));
			 c3= new CursoImpl(Empresa.HARVARDX, LocalDate.of(2012,9,10), "Introduction to Solid State Chemistry", i3, true, 16663, 227.55, new Genero(70.32,29.68));
			 // Para un error ==> c4 (Primera linea impresa)
			 c4= new CursoImpl(Empresa.MITX, LocalDate.of(2015,9,1), "Introduction to Solid State Chemistry", i3, true, 166463, -27.55, new Genero(90.32,9.68));

			 System.out.println(c4);
			 
		} catch(IllegalArgumentException e) {
			System.out.println("Se ha capturado una excepcion: " + e.getMessage());
		}
		
		System.out.println(c0);
		System.out.println(c1);
		System.out.println(c3);

		
		System.out.println("El titulo del curso c0 es: " + c0.getTitulo());
		System.out.println("La fecha de comienzo del curso c1 es: " + c1.getFechaComienzo());
		System.out.println("La cantidad de participantes del curso c2 es: " + c2.getParticipantes());
		System.out.println("Las horas que se tardan de media en finalizar el curso c3 son: " + c3.getDuracionMedia() + " horas");
		
		
		Boolean b0 = c0.equals(c1);
		System.out.println("¿c0 es igual a c1?: " + b0);
		
		Boolean b1 = c0.equals(c2);
		System.out.println("¿c0 es igual a c2?: " + b1);
		
		
		
		Boolean b2 = (c0 == c2);
		System.out.println("¿c0 es el mismo curso que c2?: " + b2);	
		
		System.out.println("El hashcode de c0 es: " + c0.hashCode());

		
		int r = c0.compareTo(c1);
		System.out.println("La comparacion entre c0 y c1 es: " +r);
		
		int r1 = c0.compareTo(c2);
		System.out.println("La comparacion entre c0 y c2 es: " + r1);
		
		System.out.println("La cantidad de instructores en c1 es: " + c1.getNumInstructores());
		
		System.out.println("La cantidad de alumnas en c3 es: " + c3.getAlumnas());
		System.out.println("La cantidad de alumnos en c3 es: " + c3.getAlumnos());
		System.out.println("La suma de alumnos y alumnas es la misma cantidad de participantes totales: " + (c3.getAlumnas() + c3.getAlumnos() == c3.getParticipantes()));
		probarConstructor();
		
	}

	private static void probarConstructor(){
		List<String> i0 = new ArrayList<String>();
		i0.add("Khurram Afridi");
		CursoImpl c0= new CursoImpl(Empresa.MITX, LocalDate.of(2012,5,9), "Circuits and Electronics", i0, true, 36105, 418.94, new Genero(8.28,11.72)); 
		System.out.println(c0);
	}
	
		
	
}
