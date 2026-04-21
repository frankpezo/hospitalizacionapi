package com.hospitalizacionapi.hospitalizacionapi.service.internamiento;

import org.springframework.stereotype.Service;

import com.hospitalizacionapi.hospitalizacionapi.dto.internamiento.DetalleInternamientoDto;
import com.hospitalizacionapi.hospitalizacionapi.repository.internamiento.HospIntHabRepository;
import com.hospitalizacionapi.hospitalizacionapi.repository.internamiento.InternamientoRepository;
import com.hospitalizacionapi.hospitalizacionapi.repository.preinternamiento.CuentaRepository;
import com.hospitalizacionapi.hospitalizacionapi.repository.preinternamiento.PreinternamientoDiagnosticoRepository;

import jakarta.transaction.Transactional;

@Service
public class InternamientoService {
	private final InternamientoRepository repository; 
	private final PreinternamientoDiagnosticoRepository diagnosticoRepository; 
	private final HospIntHabRepository habitacionRepository;
	private final CuentaRepository cuentaRepository; 
	
	
	public InternamientoService(
			InternamientoRepository repository,
			PreinternamientoDiagnosticoRepository diagnosticoRepository,
			HospIntHabRepository habitacionRepository, 
			CuentaRepository cuentaRepository
			) {
		this.repository = repository;
		this.diagnosticoRepository = diagnosticoRepository;
		this.habitacionRepository = habitacionRepository;
		this.cuentaRepository = cuentaRepository;
	}
	
	public DetalleInternamientoDto obtenerDetalleInternamiento(String idInt) {
			return repository.obtenerDetalleInternamiento(idInt);
	}
	
	//Finalizar INTERNAMIENTO
	@Transactional
	public boolean finalizarInternamiento(String idInt, String idCtacte) {
		 int updateHospInt = repository.finalizarInternamientoHospInt(idInt);
		 int updatePacDiag = diagnosticoRepository.finalizarInternamientoPacDiag(idInt);
		 int updateHospIntHab = habitacionRepository.finalizarInternamientoHospIntHab(idInt);
		 int updateCredCtacte = cuentaRepository.finalizarInternamientoCredCtacte(idCtacte);
		 
		 return updateHospInt >0 && updatePacDiag>0 && updateHospIntHab>0 && updateCredCtacte>0;
	}
}
