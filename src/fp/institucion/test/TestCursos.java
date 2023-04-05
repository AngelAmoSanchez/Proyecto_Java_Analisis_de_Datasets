package fp.institucion.test;

import java.util.List;
import java.util.Map;

import fp.institucion.CursoImpl;
import fp.institucion.Cursos;
import fp.institucion.FactoriaCursos;

public class TestCursos {

	public static void main(String[] args) {
		System.out.println("\n---------------- ENTREGA 2 ----------------"); 
		
		Cursos cursos = FactoriaCursos.leerCursos("data/courses.csv");

		System.out.println("Hay " + cursos.getNumCursos() + " cursos.");
		
		System.out.println("\ntestExisteCursoPython");
		System.out.println("================================");
		System.out.println("¿Existe un curso sobre Python con más de 50k participantes?: " + cursos.existeCursoPython("Python", 50000));

		System.out.println("\ntestSumaTotalParticipantes");
		System.out.println("=======================================");
		System.out.println("La cantidad total de participantes es: " + cursos.sumaTotalParticipantes());

		System.out.println("\ntestGetCursosPagoMujeres");
		System.out.println("======================================");
		System.out.println("Los cursos de pago con más mujeres que hombres son: " + cursos.getCursosPagoMujeres());
		
		System.out.println("\ntestGetCursosPorAnyo");
		System.out.println("===========================");
		System.out.println("Los cursos creados en cada año fueron:");
		imprimirMapas(cursos.getCursosPorAnyo());
		
        
		System.out.println("\ntestGetNumeroCursosInstructores");
		System.out.println("==========================");
		System.out.println("Cada instructor ha realizado la siguiente cantidad de cursos:");
		imprimirMapas2(cursos.getNumeroCursosInstructores());
		
		
	}
		public static void imprimirMapas2(Map<String, Long> map) {
			map.forEach((k, v) -> System.out.println((k + " : " + v )));
		}
	
		public static void imprimirMapas(Map<Integer, List<CursoImpl>> map) {
		    map.forEach((k, v) -> System.out.println((k + ":" + v)));
		}
}