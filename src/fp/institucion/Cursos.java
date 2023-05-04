package fp.institucion;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.stream.Stream;


public class Cursos {

	private List<CursoImpl> cursos;
	
	public Cursos() {
		this.cursos = new ArrayList<CursoImpl>();
	}
	
	public Cursos(List<CursoImpl> cursos) {
		this.cursos = cursos;
	}
	
	public List<CursoImpl> getCursos(){
		return new ArrayList<CursoImpl>(this.cursos);
	}
	
	public Cursos(Stream<CursoImpl> cursos) {
		this.cursos = cursos.collect(Collectors.toList());
	}
	
	
	// Propiedades derivadas
	
	/**
	 * @return Cantidad de cursos totales.
	 */
	public Integer getNumCursos() {
		return cursos.size();
	}
	
	/**
	 * @return Añadir un curso al total de cursos.
	 */	
	public void anadirCurso(CursoImpl c) {
		cursos.add(c);
	}
	
	/**
	 * @return Añadir una colección de cursos.
	 */
	public void anadirColecCurso(List<CursoImpl> l) {
		cursos.addAll(l);
	}
	
	
	/**
	 * @return Elimina un curso del total de cursos.
	 */
	public void eliminaCurso(CursoImpl c) {
		cursos.remove(c);
	}
	
	
	public int hashCode() {
		return Objects.hash(cursos);
	}

	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Cursos other = (Cursos) obj;
		return Objects.equals(cursos, other.cursos);
	}

	public String toString() {
		return "Cursos [cursos=" + cursos + "]";
	}

	
	//TRATAMIENTOS SECUENCIALES	
	
	/*1) public Boolean existeCursoPython:
	     Tipo Existe. */
	
	public Boolean existeCursoPython(String palabra, Integer partic) {
		Boolean res = false;
		for(CursoImpl c:cursos) {
			if(c.getTitulo().contains(palabra) && c.getParticipantes() > partic) {
				res =true;
				break;
			}
		}
		return res;
	}
	
	
	/*2) public Integer sumaTotalParticipantes:
	     Tipo suma para calcular la cantidad total de participantes en todos los cursos. */
	
	public Integer sumaTotalParticipantes() {
		Integer res= 0;
		for(CursoImpl c:cursos) {
			Integer p=  c.getParticipantes();
			res += p;
		}
		return res;
	}

	
	/*3) public Set<CursoImpl> getCursosPagoMujeres:
		 Selección filtrada por cursos con certificado y con más participantes mujeres que hombres. */
	
	public Set<CursoImpl> getCursosPagoMujeres(){
		Set<CursoImpl> res= new HashSet<>();
		for(CursoImpl c:cursos) {
			if (c.getCertificadoPago() && c.getAlumnas() > c.getAlumnos()) {
				res.add(c);
			}
		}
		return res;
	}

	
	/*4) public Map<Integer, List<CursoImpl>> getCursosPorAnyo:
		 Devuelve un Map en el que las claves son el año en el que empezó el curso 
		 y los valores son una colección de tipo lista con los cursos de cada año. */
	

	public Map<Integer, List<CursoImpl>> getCursosPorAnyo(){
		Map<Integer, List<CursoImpl>> res =  new HashMap<Integer, List<CursoImpl>>();
		for(CursoImpl c:cursos) {
			Integer key = c.getFechaComienzo().getYear();
			if(res.containsKey(key)) {
				List<CursoImpl> value = res.get(key);
				value.add(c);
				res.put(key, value);
			}
			else {
				List<CursoImpl> value = new ArrayList<CursoImpl>();
				value.add(c);
				res.put(key, value);
			}
		}
		return res;
	}
	
	
	/*5)  public Map<String, Long> getNumeroCursosInstructores: 
	      Mapa acumulador que relaciona cada instructor con la cantidad de cursos que imparte */
	
	public Map<String, Long> getNumeroCursosInstructores(){
		Map <String, Long> res = new HashMap<String, Long>();
		for(CursoImpl c:cursos) {
			for (String s: c.getInstructores()) {
	           String key= s;  
		if(res.containsKey(key)) {
			Long value = res.get(key);
			value+=1;
			res.put(key, value);
		}
		else {
			Long value = 1L;
			res.put(key, value);
			 }
			}
		}	
		return res;
	}
	

	
	
	
	
	// MÉTODOS MEDIANTE STREAM. 	    ENTREGA 3
	
	/* Bloque I.

	  1) public Boolean existeCursoPythonStream:
	     Tipo existe por Stream. */
	
	public Boolean existeCursoPythonStream(String palabra, Integer partic) {
		return cursos.stream().anyMatch(c -> c.getTitulo().contains(palabra) && c.getParticipantes() > partic);
	}	
	
	
	/*2) public Integer sumaTotalParticipantesStream: 
	     Tipo suma para calcular la cantidad total de participantes en todos los cursos por Stream. */
	
	public Integer sumaTotalParticipantesStream() {
		return cursos.stream().mapToInt(c -> c.getParticipantes()).sum();
	}

	
	/*3) public Set<CursoImpl> getCursosPagoMujeresStream:
	 	 Selección filtrada por cursos con certificado y con más participantes mujeres que hombres por Stream. */	

	public Set<CursoImpl> getCursosPagoMujeresStream(){
		return cursos.stream().filter(c -> c.getCertificadoPago()==true && c.getAlumnos() < c.getAlumnas())
				              .collect(Collectors.toSet());
	}
	
		
	/*4) public CursoImpl getCursoMasLargo:
	     Curso filtrado por Stream con la duración más larga. */
	
	public CursoImpl getCursoMasLargo() {
		return cursos.stream().max(Comparator.comparing(c -> c.getDuracionMedia())).orElse(null);
	}
		
	
	/*5) public List<CursoImpl> getCursosGratisOrdenados:
	     Selección filtrada por cursos gratuitos y ordenada según la fecha de comienzo por Stream. */
	
	public List<CursoImpl> getCursosGratisOrdenados(){
		return cursos.stream().filter(c -> c.getCertificadoPago()==false)
							  .sorted(Comparator.comparing(CursoImpl::getFechaComienzo)).collect(Collectors.toList());
	}
	
	
	

	/* Bloque II.

	  6) public Map<Integer, List<CursoImpl>> getCursosPorAnyoStream:
		 Devuelve un Map en el que las claves son el año en el que empezó el curso 
		 y los valores son una colección de tipo lista con los cursos de cada año.*/
	
	public Map<Integer, List<CursoImpl>> getCursosPorAnyoStream(){
		return cursos.stream().collect(Collectors.groupingBy(p->p.getFechaComienzo().getYear(), Collectors.toList()));
	}
	
	
	/*7) public Map<Empresa, Set<Integer>> getNumInstructoresPorInstitucion: 
    	 Devuelve un Map que asocia a cada institucion un conjunto con la cantidad de instructores en los cursos impartidos. */
	
	public Map<Empresa, Set<Integer>> getNumInstructoresPorInstitucion(){
		return cursos.stream().collect(Collectors.groupingBy(CursoImpl::getInstitucion, 
				Collectors.mapping(c -> c.getNumInstructores(), Collectors.toSet())));
	}
	
	
	/*8) public Map<Boolean, CursoImpl> getCursoMasLargoPago:
    	 Devuelve un Map que asocia el valor true o false si el curso es de pago o no, con el curso más largo de cada tipo. */
	
	public Map<Boolean, CursoImpl> getCursoMasLargoPago(){
		return cursos.stream().collect(Collectors.partitioningBy(CursoImpl::getCertificadoPago,
				Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparing(c -> c.getDuracionMedia())), p->p.get())));
	}
	

	/*9) public SortedMap<Integer, List<CursoImpl>> getNumInstructoresMayoriaFemenina:
	     Devuelve un SortedMap que tiene como clave el número de instructores de cada clase y de valor los n cursos 
	     ordenados por el porcentaje más alto de alumnas. */

	public SortedMap<Integer, List<CursoImpl>> getNumInstructoresMayoriaFemenina (Integer n){
		return cursos.stream().collect(Collectors.groupingBy(CursoImpl::getNumInstructores, TreeMap::new, 
				Collectors.collectingAndThen(Collectors.toList(), c-> listaFiltrada(c, n) )));
	}
	
	private static List<CursoImpl> listaFiltrada(List<CursoImpl> c, Integer n){
		return c.stream().sorted(Comparator.comparing(CursoImpl::getAlumnas).reversed()).limit(n).collect(Collectors.toList());
	}
	

   /*10) public LocalDate getFechaMasComunHarvard:
    	 Devuelve la fecha del curso más común de la plataforma Harvard.
	     Un método que calcule un Map y devuelva la clave con el valor asociado (mayor o menor) de todo el Map. */

	public LocalDate getFechaMasComunHarvard() {
		Map<LocalDate, Long> mapa= cursos.stream().filter(c -> c.getInstitucion().equals(Empresa.HARVARDX))
				.collect(Collectors.groupingBy(CursoImpl::getFechaComienzo, Collectors.counting()));
		return mapa.entrySet().stream().max(Comparator.comparing(entry -> entry.getValue())).get().getKey();
	}
	
	
	
	
}
