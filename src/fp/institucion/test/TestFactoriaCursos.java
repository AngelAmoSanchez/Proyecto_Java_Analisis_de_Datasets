package fp.institucion.test;

import fp.institucion.Cursos;
import fp.institucion.FactoriaCursos;

public class TestFactoriaCursos {

	public static void main(String[] args) {
		testLeerCursos("data/courses.csv");
	}

	private static void testLeerCursos(String fichero) {
		System.out.println("\n ---------------- TestLeerCursos ----------------");
		Cursos cursos = FactoriaCursos.leerCursos(fichero);
		System.out.println(" Test de la Factoria: "+ cursos);
		
		System.out.println("\n Primeros tres elementos: " + cursos.getCursos().subList(0, 3));
		System.out.println("\n Último elemento: " + cursos.getCursos().get(cursos.getNumCursos() - 1));

	}

}
