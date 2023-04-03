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
		System.out.println("Test de la Factoria: "+ cursos);
	}

}
