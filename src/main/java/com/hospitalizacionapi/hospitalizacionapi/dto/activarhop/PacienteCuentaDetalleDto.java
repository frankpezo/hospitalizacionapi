package com.hospitalizacionapi.hospitalizacionapi.dto.activarhop;

public class PacienteCuentaDetalleDto {
    private String idPersonal;
    private String nombreCompleto;
    private String dni;
    private String nroCuenta;
    private String titular;
    private String fechaInicio;
    private String compania;
    private String empresa;
    private String plan;
    private String atencion;
    private String codigoGGSS;
    private String limite;
    private String consumoActual;

    public String getIdPersonal() {
        return idPersonal;
    }

    public void setIdPersonal(String idPersonal) {
        this.idPersonal = idPersonal;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNroCuenta() {
        return nroCuenta;
    }

    public void setNroCuenta(String nroCuenta) {
        this.nroCuenta = nroCuenta;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(String fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public String getCompania() {
        return compania;
    }

    public void setCompania(String compania) {
        this.compania = compania;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    public String getPlan() {
        return plan;
    }

    public void setPlan(String plan) {
        this.plan = plan;
    }

    public String getAtencion() {
        return atencion;
    }

    public void setAtencion(String atencion) {
        this.atencion = atencion;
    }

    public String getCodigoGGSS() {
        return codigoGGSS;
    }

    public void setCodigoGGSS(String codigoGGSS) {
        this.codigoGGSS = codigoGGSS;
    }

    public String getLimite() {
        return limite;
    }

    public void setLimite(String limite) {
        this.limite = limite;
    }

    public String getConsumoActual() {
        return consumoActual;
    }

    public void setConsumoActual(String consumoActual) {
        this.consumoActual = consumoActual;
    }
}
