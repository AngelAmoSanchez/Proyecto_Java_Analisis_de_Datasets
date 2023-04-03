package fp.institucion;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import fp.common.Genero;
import fp.utiles.Checkers;

public class CursoImpl implements Curso {

	private Empresa institucion;
	private LocalDate fechaComienzo;
	private String titulo;
	private List<String> instructores;
	private Boolean certificadoPago;
	private Integer participantes;
	private Double duracionMedia;
	private Genero porcGenero;

	// Constructores.
	public CursoImpl(Empresa institucion, LocalDate fechaComienzo, String titulo, List<String> instructores,
			Boolean certificadoPago, Integer participantes, Double duracionMedia, Genero porcGenero) {
		// Restricciones con Checkers 
		Checkers.check("La duracion media debe ser mayor o igual que 0", duracionMedia >=0);
		Checkers.check("La cantidad de participantes en el curso debe ser mayor o igual que cero", participantes >=0);
		Checkers.check("El nombre del curso no puede ser una cadena vacia", !titulo.equals(""));
		this.institucion = institucion;
		this.fechaComienzo = fechaComienzo;
		this.titulo = titulo;
		this.instructores = instructores;
		this.certificadoPago = certificadoPago;
		this.participantes = participantes;
		this.duracionMedia = duracionMedia;
		this.porcGenero = porcGenero;
	}

	public CursoImpl(Empresa institucion, String titulo, Boolean certificadoPago, Double duracionMedia,
			Genero porcGenero) {
		// Restricciones con Checkers 
		Checkers.check("La duracion media debe ser mayor o igual que 0", duracionMedia >=0);
		Checkers.check("El nombre del curso no puede ser una cadena vacia", !titulo.equals(""));
		this.institucion = institucion;
		this.fechaComienzo = null;
		this.titulo = titulo;
		this.instructores = new ArrayList<>();
		this.certificadoPago = certificadoPago;
		this.participantes = 0;
		this.duracionMedia = duracionMedia;
		this.porcGenero = porcGenero;
	}

	// Getters y setters

	public Empresa getInstitucion() {
		return institucion;
	}

	public void setInstitucion(Empresa institucion) {
		this.institucion = institucion;
	}

	public LocalDate getFechaComienzo() {
		return fechaComienzo;
	}

	public void setFechaComienzo(LocalDate fechaComienzo) {
		this.fechaComienzo = fechaComienzo;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		Checkers.check("El nombre del curso no puede ser una cadena vacia", !titulo.equals(""));
		this.titulo = titulo;
	}

	public List<String> getInstructores() {
		return new ArrayList<String>(instructores);
	}

	public void setInstructores(List<String> instructores) {
		this.instructores = instructores;
	}

	public Boolean getCertificadoPago() {
		return certificadoPago;
	}

	public void setCertificadoPago(Boolean certificadoPago) {
		this.certificadoPago = certificadoPago;
	}

	public Integer getParticipantes() {
		return participantes;
	}

	public void setParticipantes(Integer participantes) {
		Checkers.check("La cantidad de participantes en el curso debe ser mayor o igual que cero", participantes >=0);
		this.participantes = participantes;
	}

	public Double getDuracionMedia() {
		return duracionMedia;
	}

	public void setDuracionMedia(Double duracionMedia) {
		// Restriccion con Checkers 
		Checkers.check("La duracion media debe ser mayor o igual que 0", duracionMedia >=0);
		this.duracionMedia = duracionMedia;	
	}

	public Genero getPorcGenero() {
		return porcGenero;
	}

	public void setPorcGenero(Genero porcGenero) {
		this.porcGenero = porcGenero;
	}

	// Propiedades derivadas
	/**
	 * @return Cantidad de instructores por curso.
	 */
	public Integer getNumInstructores() {
		return instructores.size();
	}

	/**
	 * @return Cantidad de alumnos.
	 */
	public Long getAlumnos() {
		Double a0 = (participantes * porcGenero.porcentajeHombres()) / 100;
		return Math.round(a0);
	}

	/**
	 * @return Cantidad de alumnas.
	 */
	public Long getAlumnas() {
		Double a1 = (participantes * porcGenero.porcentajeMujeres()) / 100;
		return Math.round(a1);
	}

	// ToString
	public String toString() {
		return "CursoImpl [institucion=" + institucion + ", fechaComienzo=" + fechaComienzo + ", titulo=" + titulo
				+ ", instructores=" + instructores + ", certificadoPago=" + certificadoPago + ", participantes="
				+ participantes + ", duracionMedia=" + duracionMedia + " horas" + ", porcGenero=" + porcGenero + "]";
	}
	
	// Equals y HashCode
	public int hashCode() {
		return Objects.hash(certificadoPago, duracionMedia, fechaComienzo, institucion, instructores, participantes,
				porcGenero, titulo);
	}

	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		CursoImpl other = (CursoImpl) obj;
		return Objects.equals(certificadoPago, other.certificadoPago)
				&& Objects.equals(duracionMedia, other.duracionMedia)
				&& Objects.equals(fechaComienzo, other.fechaComienzo) && institucion == other.institucion
				&& Objects.equals(instructores, other.instructores)
				&& Objects.equals(participantes, other.participantes) && Objects.equals(porcGenero, other.porcGenero)
				&& Objects.equals(titulo, other.titulo);
	}

	
	/** Orden natural.
	 * Los cursos se ordenan por fecha de comienzo y por número de participantes.
	 */
	public int compareTo(Curso c) {
		int f;
		f = fechaComienzo.compareTo(c.getFechaComienzo());
		if (f == 0) {
			f = participantes.compareTo(c.getParticipantes());
		}
		return f;
	}

}
