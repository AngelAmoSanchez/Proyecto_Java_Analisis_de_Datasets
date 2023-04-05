package fp.institucion;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import fp.common.Genero;

public class FactoriaCursos {
	
	public static Cursos leerCursos(String courses){
		Cursos res = null;
		try {
			List<CursoImpl> lineas = Files.lines(Paths.get(courses)).skip(1).map(FactoriaCursos::parsearCurso).collect(Collectors.toList());
				res= new Cursos(lineas);
			
		}
		catch(IOException e) {
			e.printStackTrace();
		}
		return res;
	}
			
			
	private static CursoImpl parsearCurso(String linea) {
		String[] trozos = linea.split(";");
		if (trozos.length != 9) {
			throw new IllegalArgumentException("La cadena no tiene el formato válido");	
		}
	
		// Asignaciones con casting si es necesario
		Empresa institucion = Empresa.valueOf(trozos[0].trim().toUpperCase());
		LocalDate fechaComienzo = LocalDate.parse(trozos[1].trim(), DateTimeFormatter.ofPattern("MM/dd/yyyy"));
		String titulo = trozos[2].trim();
		List<String> instructores = parseaLista(trozos[3].trim());
		Boolean certificadoPago = parseaBool(trozos[4].trim());
		Integer participantes = Integer.valueOf(trozos[5].trim());
		Double duracionMedia = Double.valueOf(trozos[6].trim());
		Double porcentajeHombres = Double.valueOf(trozos[7].trim());
		Double porcentajeMujeres = Double.valueOf(trozos[8].trim());
		Genero porcGenero = new Genero(porcentajeHombres, porcentajeMujeres);
		
		return new CursoImpl(institucion, fechaComienzo, titulo, instructores, certificadoPago, participantes, duracionMedia, porcGenero);
	}
	
	private static List<String> parseaLista(String s) {
		String[] f =s.split(",");
		List<String> res = new ArrayList<>();
		for (int i = 0; i<=f.length -1;i++) {
			res.add(f[i].trim());
		}
		return res;
	}

	private static Boolean parseaBool(String cadena) {
		Boolean res = null;
		cadena = cadena.toUpperCase();
		if (cadena.equals("1")) {
			res = true;
		}else {
			res = false;
		}
		return res;
	}
}
