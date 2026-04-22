package com.hospitalizacionapi.hospitalizacionapi.entity.HospitalizacionInternamiento;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="HOSP_INT")
public class HospitalizacionInternamientoEntity {
	@Id
	@Column(name="id_int")
	private String idInt; 
   
    @Column(name="id_ctacte")
    private String idCtacte; 
    
    @Column(name="fecha")
    private LocalDate fecha;
    
    @Column(name="hora")
    private LocalTime hora;
    
    @Column(name="id_medico")
    private String idMedico; 
    
    @Column(name="id_especialidad")
    private String idEspecialidad; 
    
    @Column(name="tipo_int")
    private String tipoInt; 
    
    @Column(name="estado")
    private String estado; 
    
    @Column(name="id_personal_user")
    private String idPersonalUser;
    
    @Column(name="sucursal")
    private String sucursal; 
    
    @Column(name="paquete")
    private String paquete; 
    
    @Column(name="fecha_pre")
    private LocalDateTime fechaPre; 
    
    @Column(name="user_pre")
    private String userPre;
    
    //Para formulario internamiento previo 
    @Column(name="nro_hab")
    private String nroHab;
    
    @Column(name="tipo_hab")
    private String tipoHab;
    
    
    public HospitalizacionInternamientoEntity() {}
    public HospitalizacionInternamientoEntity(
    		String idInt, String idCtacte, LocalDate fecha, LocalTime hora ,String idMedico, String idEspecialidad, String tipoInt, String estado, String idPersonalUser,
    		String sucursal, String paquete, LocalDateTime fechaPre, String userPre, String nroHab, String tipoHab
    		) {
    			this.idInt = idInt;
    			this.idCtacte = idCtacte; 
    			this.fecha = fecha;
    			this.hora = hora; 
    			this.idMedico = idMedico;
    			this.idEspecialidad = idEspecialidad;
    			this.tipoInt = tipoInt; 
    			this.estado = estado; 
    			this.idPersonalUser = idPersonalUser; 
    			this.sucursal = sucursal;
    			this.paquete = paquete;
    			this.fechaPre = fechaPre; 
    			this.userPre = userPre;
    			this.nroHab = nroHab;
    			this.tipoHab = tipoHab;
    }
    
    
	   //Getters and setters
    public String getIdInt() {return idInt; }
    public void setIdInt(String idInt) {this.idInt = idInt; }
    
    public String getIdCtacte() {return idCtacte; }
    public void setIdCtacte(String idCtacte) { this.idCtacte = idCtacte; }
    
    public LocalDate getFecha() {return fecha; }
    public void setFecha(LocalDate fecha) {this.fecha = fecha; }
    
    public LocalTime getHora() {return hora; }
    public void setHora(LocalTime hora) {this.hora = hora; }
    
    public String getIdMedico() {return idMedico; }
    public void setIdMedico(String idMedico) {this.idMedico = idMedico; }
    
    public String getIdEspecialidad() {return idEspecialidad; }
    public void setIdEspecialidad(String idEspecialidad) {this.idEspecialidad = idEspecialidad; }
    
    public String getTipoInt() {return tipoInt; }
    public void setTipoInt(String tipoInt) {this.tipoInt = tipoInt; }

    public String getEstado() {return estado; }
    public void setEstado(String estado) {this.estado = estado; }
    
    public String getIdPersonalUser() {return idPersonalUser; }
    public void setIdPersonalUser(String idPersonalUser) {this.idPersonalUser = idPersonalUser;}
    
    public String getSucursal() {return sucursal; }
    public void setSucursal(String sucursal) {this.sucursal = sucursal; }
    
    public String getPaquete() {return paquete; }
    public void setPaquete(String paquete) {this.paquete = paquete; }
    
    public LocalDateTime getFechaPre() {return fechaPre; }
    public void setFechaPre(LocalDateTime fechaPre) {this.fechaPre = fechaPre; }
    
    public String getUserPre() {return userPre; }
    public void setUserPre(String userPre) {this.userPre = userPre;}
    
    //PARA FORMULARIO INTERNAMIENTO PREVIO
    public String getNroHab() {return nroHab; }
    public void setNroHab(String nroHab) {this.nroHab = nroHab; }
    
    public String getTipoHab() {return tipoHab; }
    public void setTipoHab(String tipoHab) {this.tipoHab = tipoHab; }
    
    
    
    
   
}
