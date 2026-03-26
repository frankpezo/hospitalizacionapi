package com.hospitalizacionapi.hospitalizacionapi.dto.activarhop;

public class CuentaDetalleDto {
    private String nroCuenta;
    private String fechaInicio;
    private String paciente;
    private String titular;
    private String compania;
    private String empresa;
    private String plan;
    private String atencion;
    private String codigoGgss;
    private String limite;
    private String consumoActual;

    public CuentaDetalleDto(String nroCuenta, String fechaInicio, String paciente, String titular, String compania,
            String empresa, String plan, String atencion, String codigoGgss, String limite, String consumoActual) {
        this.nroCuenta = nroCuenta;
        this.fechaInicio = fechaInicio;
        this.paciente = paciente;
        this.titular = titular;
        this.compania = compania;
        this.empresa = empresa;
        this.plan = plan;
        this.atencion = atencion;
        this.codigoGgss = codigoGgss;
        this.limite = limite;
        this.consumoActual = consumoActual;
    }

    // Getters y setters
    public String getNroCuenta() {
        return nroCuenta;
    }

    public void setNroCuenta(String nroCuenta) {
        this.nroCuenta = nroCuenta;
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(String fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public String getPaciente() {
        return paciente;
    }

    public void setPaciente(String paciente) {
        this.paciente = paciente;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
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

    public String getCodigoGgss() {
        return codigoGgss;
    }

    public void setCodigoGgss(String codigoGgss) {
        this.codigoGgss = codigoGgss;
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