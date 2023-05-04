package fp.institucion.test;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;

import fp.institucion.CursoImpl;
import fp.institucion.Cursos;
import fp.institucion.Empresa;
import fp.institucion.FactoriaCursos;

public class TestCursosStream {

	public static void main(String[] args) {
		System.out.println("\n---------------- ENTREGA 3 ----------------"); 

		Cursos cursos = FactoriaCursos.leerCursos("data/courses.csv");

		System.out.println("\n-------- Bloque I --------"); 

		System.out.println("\ntestExisteCursoPythonStream");
		System.out.println("================================");
		testExisteCursoPythonStream(cursos, "Python", 50000);

		System.out.println("\ntestSumaTotalParticipantesStream");
		System.out.println("=======================================");
		testSumaTotalParticipantesStream(cursos);
		
		System.out.println("\ntestGetCursosPagoMujeresStream");
		System.out.println("======================================");
		testGetCursosPagoMujeresStream(cursos);
		
		
		System.out.println("\ntestGetCursoMasLargo");
		System.out.println("======================================");
		testGetCursoMasLargo(cursos);
		
		
		System.out.println("\ntestGetCursosGratisOrdenados");
		System.out.println("======================================");
		testGetCursosGratisOrdenados(cursos);
		
		
		System.out.println("\n------- Bloque II ---------"); 

		
		System.out.println("\ntestGetCursosPorAnyoStream");
		System.out.println("======================================");
		testGetCursosPorAnyoStream(cursos);
		
		
		System.out.println("\ntestGetAnyosPorInstitucion");
		System.out.println("======================================");
		testGetNumInstructoresPorInstitucion(cursos);
		
		
		System.out.println("\ntestGetCursoMasLargoPago");
		System.out.println("======================================");		
		testGetCursoMasLargoPago(cursos);
		
		System.out.println("\ntestGetNumInstructoresMayoriaFemenina");
		System.out.println("======================================");		
		testGetNumInstructoresMayoriaFemenina(cursos, 2);
		

		System.out.println("\ntestGetFechaMasComunHarvard");
		System.out.println("======================================");	
		testGetFechaMasComunHarvard(cursos);
	
	}
	
	// Bloque I.
	
		public static void testExisteCursoPythonStream(Cursos cursos, String palabra, Integer partic){
			System.out.println("¿Existe un curso sobre Python con más de 50k participantes?: "+ cursos.existeCursoPythonStream(palabra, partic));
		}
		
		public static void testSumaTotalParticipantesStream(Cursos cursos){
			System.out.println("La cantidad total de participantes es: " + cursos.sumaTotalParticipantes());
		}
		
		public static void testGetCursosPagoMujeresStream(Cursos cursos){
			System.out.println("Los cursos de pago con más mujeres que hombres son: " + cursos.getCursosPagoMujeres());
		}

		public static void testGetCursoMasLargo(Cursos cursos) {
			System.out.println("El curso con la duración media más larga es: " + cursos.getCursoMasLargo());
		}
		
		public static void testGetCursosGratisOrdenados(Cursos cursos) {
			System.out.println("Los cursos gratis ordenados por fecha de comienzo son: " + cursos.getCursosGratisOrdenados());
		}
		
		
	// Bloque II.
		
		public static void testGetCursosPorAnyoStream(Cursos cursos) {
			Map<Integer, List<CursoImpl>> mapa = cursos.getCursosPorAnyo();
			System.out.println("Los cursos creados en cada año fueron: ");
			mapa.entrySet().stream().forEach(m->System.out.println(m.getKey() + "-->" + m.getValue()));
		}
		
		public static void testGetNumInstructoresPorInstitucion(Cursos cursos) {
			Map<Empresa, Set<Integer>> mapa2= cursos.getNumInstructoresPorInstitucion();
			System.out.println("La cantidad de instructores en cursos realizados en cada plataforma son: ");
			mapa2.entrySet().stream().forEach(m->System.out.println(m.getKey() + "-->" + m.getValue()));
		}

		public static void testGetCursoMasLargoPago(Cursos cursos) {
			Map<Boolean, CursoImpl> mapa3= cursos.getCursoMasLargoPago();
			System.out.println("El curso más largo si es de pago(true) o es gratis(false) es: ");
			mapa3.entrySet().stream().forEach(m->System.out.println(m.getKey() + "-->" + m.getValue()));
		}
		
		public static void testGetNumInstructoresMayoriaFemenina(Cursos cursos, Integer n) {
			SortedMap<Integer, List<CursoImpl>> mapa4= cursos.getNumInstructoresMayoriaFemenina(n);
			System.out.println("Los cursos con mayoria femenina segun cuantos instructores tiene el curso son: ");
			mapa4.entrySet().stream().forEach(m->System.out.println(m.getKey() + "-->" + m.getValue()));
		}
		
		public static void testGetFechaMasComunHarvard(Cursos cursos) {
			System.out.println("La fecha de comienzo mas común de la plataforma Harvard es: " + cursos.getFechaMasComunHarvard());
		}
}
