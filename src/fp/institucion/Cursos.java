package fp.institucion;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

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
	
	
}
