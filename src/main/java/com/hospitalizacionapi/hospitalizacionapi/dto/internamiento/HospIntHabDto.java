package com.hospitalizacionapi.hospitalizacionapi.dto.internamiento;

import java.time.LocalDate;
import java.time.LocalTime;

public class HospIntHabDto {
	private String idIntHab;
	private String idInt;
	private String idCtacte;
	private String idServicio;
	private LocalDate fecha;
	private LocalTime hora;
	private String estado;
	private String cama; 
	
	
	//Getters and setters
		public String getIdIntHab() { return idIntHab; }
	    public void setIdIntHab(String idIntHab) { this.idIntHab = idIntHab; }

	    public String getIdInt() { return idInt; }
	    public void setIdInt(String idInt) { this.idInt = idInt; }

	    public String getIdCtacte() { return idCtacte; }
	    public void setIdCtacte(String idCtacte) { this.idCtacte = idCtacte; }

	    public String getIdServicio() { return idServicio; }
	    public void setIdServicio(String idServicio) { this.idServicio = idServicio; }

	    public LocalDate getFecha() { return fecha; }
	    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

		public LocalTime getHora() { return hora; }
		public void setHora(LocalTime hora) { this.hora = hora; }

	    public String getEstado() { return estado; }
	    public void setEstado(String estado) { this.estado = estado; }

	    public String getCama() { return cama; }
	    public void setCama(String cama) { this.cama = cama; }
}
