package com.hospitalizacionapi.hospitalizacionapi.service.preinternamiento;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento.VerPreinternamientoDiagnosticoProjection;
import com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento.preinternamientoDiagnosticoDto;
import com.hospitalizacionapi.hospitalizacionapi.entity.preinternamientodiagnostico.PreinternamientoDiagnosticoEntity;
import com.hospitalizacionapi.hospitalizacionapi.repository.preinternamiento.CuentaRepository;
import com.hospitalizacionapi.hospitalizacionapi.repository.preinternamiento.HospitalizacionInternamientoRepository;
import com.hospitalizacionapi.hospitalizacionapi.repository.preinternamiento.PreinternamientoDiagnosticoImplement;
import com.hospitalizacionapi.hospitalizacionapi.repository.preinternamiento.PreinternamientoDiagnosticoRepository;

import jakarta.transaction.Transactional;

@Service
public class PreinternamientoDiagnosticoService implements PreinternamientoDiagnosticoImplement {

    private final PreinternamientoDiagnosticoRepository repository;
    private final HospitalizacionInternamientoRepository internamientoRepository;
    private final CuentaRepository cuentaRepository;

    public PreinternamientoDiagnosticoService(
            PreinternamientoDiagnosticoRepository repository,
            HospitalizacionInternamientoRepository internamientoRepository,
            CuentaRepository cuentaRepository) {
        this.repository = repository;
        this.internamientoRepository = internamientoRepository;
        this.cuentaRepository = cuentaRepository;
    }

    // Registro de form diagnóstico
    @Override
    @Transactional
    public PreinternamientoDiagnosticoEntity guardarDiagnostico(preinternamientoDiagnosticoDto dto) {
        PreinternamientoDiagnosticoEntity entity = new PreinternamientoDiagnosticoEntity();

        String idDiag = dto.getIdDiag();
        if (idDiag == null || idDiag.isBlank()) {
            idDiag = String.valueOf(System.currentTimeMillis());
        }

        entity.setIdDiag(idDiag);
        entity.setIdInt(dto.getIdInt());
        entity.setIdCtacte(dto.getIdCtacte());
        entity.setFecha(dto.getFecha());
        entity.setIdMedico(dto.getIdMedico());
        entity.setCie10(dto.getCie10());
        entity.setTipo(dto.getTipo());
        entity.setEstado("T");
        entity.setObs(dto.getObs());
        entity.setIdPersonalUser(dto.getIdPersonalUser());
        entity.setIdEspecialidad(dto.getIdEspecialidad());
        entity.setPunto(dto.getPunto());

        return repository.save(entity);
    }

    // Visualización de diagnósticos registrados
    @Override
    public List<VerPreinternamientoDiagnosticoProjection> verPreinternamientoDiagnostico(String idInt) {
        if (idInt == null || idInt.isBlank()) {
            throw new IllegalArgumentException("Debe enviar idInt");
        }
        return repository.verPreinternamientoDiagnostico(idInt);
    }

    // Finalizar preinternamiento (3 tablas en una sola transacción)
    @Override
    @Transactional
    public boolean finalizarPreinternamiento(String idInt, String idCtacte) {
        if (idInt == null || idInt.isBlank()) {
            throw new IllegalArgumentException("Debe enviar idInt");
        }
        if (idCtacte == null || idCtacte.isBlank()) {
            throw new IllegalArgumentException("Debe enviar idCtacte");
        }

        int updHospInt = internamientoRepository.finalizarHospInt(idInt);
        int updPacDiag = repository.finalizarPacDiag(idInt);
        int updCuenta = cuentaRepository.finalizarCuenta(idCtacte);

        return updHospInt > 0 && updCuenta > 0 && updPacDiag >= 0;
    }
    
    //Eliminar elemento de la tabla de diagnóstico
    @Override
    @Transactional
    public int eliminarDiagnostico(String idInt, String idDiag) {
    if (idInt == null || idInt.isBlank()) {
    throw new IllegalArgumentException("Debe enviar idInt");
    }
    if (idDiag == null || idDiag.isBlank()) {
    throw new IllegalArgumentException("Debe enviar idDiag");
    }

    return repository.eliminarDiagnostico(idInt, idDiag);
    }
    
}