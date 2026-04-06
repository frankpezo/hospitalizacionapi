package com.hospitalizacionapi.hospitalizacionapi.service.preinternamiento;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento.HospitalizacionInternoResponsableDto;
import com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento.RegistroPreinternamientoRequestDto;
import com.hospitalizacionapi.hospitalizacionapi.entity.HospitalizacionInternamiento.HospitalizacionInternamientoEntity;

import jakarta.servlet.http.HttpSession;

@Service
public class RegistroPreinternamientoService {

    private final HospitalizacionInternamientoService internamientoService;
    private final HospitalizacionInternoResponsableService responsableService;

    public RegistroPreinternamientoService(
            HospitalizacionInternamientoService internamientoService,
            HospitalizacionInternoResponsableService responsableService) {
        this.internamientoService = internamientoService;
        this.responsableService = responsableService;
    }

    @Transactional
    public String registrarCompleto(RegistroPreinternamientoRequestDto request, HttpSession session) {
        if (request == null || request.getInternamiento() == null || request.getResponsable() == null) {
            throw new IllegalArgumentException("Debe enviar internamiento y responsable");
        }

        HospitalizacionInternamientoEntity internamientoGuardado = internamientoService
                .guardar(request.getInternamiento(), session);

        HospitalizacionInternoResponsableDto responsable = request.getResponsable();
        responsable.setIdInt(internamientoGuardado.getIdInt());
        responsableService.guardar(responsable);

        return internamientoGuardado.getIdInt();
    }
}