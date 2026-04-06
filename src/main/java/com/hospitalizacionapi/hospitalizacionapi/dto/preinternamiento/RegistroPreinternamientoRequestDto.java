package com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento;

public class RegistroPreinternamientoRequestDto {
    private HospitalizacionInternamientoDto internamiento;
    private HospitalizacionInternoResponsableDto responsable;
    private String idLiqUser;

    public RegistroPreinternamientoRequestDto() {
    }

    public HospitalizacionInternamientoDto getInternamiento() {
        return internamiento;
    }

    public void setInternamiento(HospitalizacionInternamientoDto internamiento) {
        this.internamiento = internamiento;
    }

    public HospitalizacionInternoResponsableDto getResponsable() {
        return responsable;
    }

    public void setResponsable(HospitalizacionInternoResponsableDto responsable) {
        this.responsable = responsable;
    }

    public String getIdLiqUser() {
        return idLiqUser;
    }

    public void setIdLiqUser(String idLiqUser) {
        this.idLiqUser = idLiqUser;
    }
}