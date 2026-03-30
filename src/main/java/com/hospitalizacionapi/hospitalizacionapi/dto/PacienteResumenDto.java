package com.hospitalizacionapi.hospitalizacionapi.dto;

public class PacienteResumenDto {
    private String idPersonal;
    private String nombreCompleto;
    private String apepat;
    private String apemat;
    private String nombres;

    public String getIdPersonal() { return idPersonal; }
    public void setIdPersonal(String idPersonal) { this.idPersonal = idPersonal; }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }

    public String getApepat() { return apepat; }
    public void setApepat(String apepat) { this.apepat = apepat; }

    public String getApemat() { return apemat; }
    public void setApemat(String apemat) { this.apemat = apemat; }

    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }
}