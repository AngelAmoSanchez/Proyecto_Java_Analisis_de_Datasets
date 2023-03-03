package fp.institucion;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import fp.common.Genero;

public interface Curso extends Comparable<Curso>{

	public Empresa getInstitucion();
	public void setInstitucion(Empresa i);
	
	public LocalDate getFechaComienzo();
	public void setFechaComienzo(LocalDate f);
	
	public String getTitulo();
	public void setTitulo(String t);
	
	public List<String> getInstructores();
	public void setInstructores(List<String> l);
	
	public Boolean getCertificadoPago();
	public void setCertificadoPago(Boolean c);
	
	public Integer getParticipantes();
	public void setParticipantes(Integer p);

	public Double getDuracionMedia();
	public void setDuracionMedia(Double d);

	public Genero getPorcGenero();
	public void setPorcGenero(Genero g);

	public Integer getNumInstructores();
	public Long getAlumnos();
	public Long getAlumnas();
	
	
}
