package com.hospitalizacionapi.hospitalizacionapi.entity.hosp_int_hab;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "HOSP_INT_HAB")
public class HospIntHabEntity {
	@Id
	@Column(name = "id_int_hab")
	private String idIntHab;

	@Column(name = "id_int")
	private String idInt;

	@Column(name = "id_ctacte")
	private String idCtacte;

	@Column(name = "id_servicio")
	private String idServicio;

	@Column(name = "fecha")
	private LocalDate fecha;

	@Column(name = "hora")
	private LocalTime hora;

	@Column(name = "estado")
	private String estado;

	@Column(name = "cama")
	private String cama;

	public HospIntHabEntity() {
	}

	public HospIntHabEntity(String idIntHab, String idInt, String idCtacte, String idServicio, LocalDate fecha,
			LocalTime hora, String estado, String cama) {
		this.idIntHab = idIntHab;
		this.idInt = idInt;
		this.idCtacte = idCtacte;
		this.idServicio = idServicio;
		this.fecha = fecha;
		this.hora = hora;
		this.estado = estado;
		this.cama = cama;
	}

	// GETTERS AND SETTERS
	public String getIdIntHab() {
		return idIntHab;
	}

	public void setIdIntHab(String idIntHab) {
		this.idIntHab = idIntHab;
	}

	public String getIdInt() {
		return idInt;
	}

	public void setIdInt(String idInt) {
		this.idInt = idInt;
	}

	public String getIdCtacte() {
		return idCtacte;
	}

	public void setIdCtacte(String idCtacte) {
		this.idCtacte = idCtacte;
	}

	public String getIdServicio() {
		return idServicio;
	}

	public void setIdServicio(String idServicio) {
		this.idServicio = idServicio;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	public LocalTime getHora() {
		return hora;
	}

	public void setHora(LocalTime hora) {
		this.hora = hora;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getCama() {
		return cama;
	}

	public void setCama(String cama) {
		this.cama = cama;
	}
}
