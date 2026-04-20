package com.hospitalizacionapi.hospitalizacionapi.service.preinternamiento;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento.HospitalizacionInternoResponsableDto;
import com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento.RegistroPreinternamientoRequestDto;
import com.hospitalizacionapi.hospitalizacionapi.entity.HospitalizacionInternamiento.HospitalizacionInternamientoEntity;
import com.hospitalizacionapi.hospitalizacionapi.entity.cred_ctacte.CuentaEntity;
import com.hospitalizacionapi.hospitalizacionapi.repository.preinternamiento.CuentaRepository;

import jakarta.servlet.http.HttpSession;

@Service
public class RegistroPreinternamientoService {

    private final HospitalizacionInternamientoService internamientoService;
    private final HospitalizacionInternoResponsableService responsableService;
    private final CuentaRepository cuentaRepository;

    public RegistroPreinternamientoService(
            HospitalizacionInternamientoService internamientoService,
            HospitalizacionInternoResponsableService responsableService,
            CuentaRepository cuentaRepository) {
        this.internamientoService = internamientoService;
        this.responsableService = responsableService;
        this.cuentaRepository = cuentaRepository;
    }

    @Transactional
    public String registrarCompleto(RegistroPreinternamientoRequestDto request, HttpSession session) {
        if (request == null || request.getInternamiento() == null || request.getResponsable() == null) {
            throw new IllegalArgumentException("Debe enviar internamiento y responsable");
        }

        String idCtacte = request.getInternamiento().getIdCtacte();
        if (idCtacte == null || idCtacte.isBlank()) {
            throw new IllegalArgumentException("Debe enviar idCtacte");
        }

        if (request.getIdLiqUser() == null || request.getIdLiqUser().isBlank()) {
            throw new IllegalArgumentException("Debe enviar idLiqUser");
        }

        CuentaEntity cuenta = cuentaRepository.findById(idCtacte)
                .orElseThrow(() -> new IllegalArgumentException("No existe la cuenta con id_ctacte: " + idCtacte));

        // Replica el flujo legado: actualizar cred_ctacte antes del registro de
        // internamiento
        cuenta.setTitular(request.getResponsable().getNombre());
        cuenta.setPaquete(request.getInternamiento().getPaquete());
        cuenta.setIdLiqUser(request.getIdLiqUser());
        cuentaRepository.save(cuenta);

        HospitalizacionInternamientoEntity internamientoGuardado = internamientoService
                .guardar(request.getInternamiento(), session);

        HospitalizacionInternoResponsableDto responsable = request.getResponsable();
        responsable.setIdInt(internamientoGuardado.getIdInt());
        responsableService.guardar(responsable);

        return internamientoGuardado.getIdInt();
    }

    @Transactional
    public void actualizarCompleto(RegistroPreinternamientoRequestDto request) {
        // Actualizar internamiento
        if (request.getInternamiento() != null && request.getInternamiento().getIdInt() != null) {
            internamientoService.actualizarParcial(request.getInternamiento());
        }
        // Actualizar responsable
        if (request.getResponsable() != null && request.getResponsable().getIdInt() != null) {
            responsableService.actualizarParcial(request.getResponsable());
        }
        // Actualizar idLiqUser en cuenta
        if (request.getIdLiqUser() != null && request.getInternamiento() != null
                && request.getInternamiento().getIdCtacte() != null) {
            CuentaEntity cuenta = cuentaRepository.findById(request.getInternamiento().getIdCtacte())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "No existe la cuenta con id_ctacte: " + request.getInternamiento().getIdCtacte()));
            cuenta.setIdLiqUser(request.getIdLiqUser());
            cuenta.setTitular(request.getResponsable().getNombre()); 
            cuentaRepository.save(cuenta);
        }
    }
}