package com.hospitalizacionapi.hospitalizacionapi.service.preinternamiento;

import org.springframework.stereotype.Service;

import com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento.PreinternamientoDetalleResponse;
import com.hospitalizacionapi.hospitalizacionapi.repository.preinternamiento.HospitalizacionInternamientoRepository;



@Service
public class PreInternamientoDetalleService {
	
	private final HospitalizacionInternamientoRepository repository; 
	
	public PreInternamientoDetalleService(HospitalizacionInternamientoRepository repository) {
		this.repository =  repository; 
	}
	
	public PreinternamientoDetalleResponse obtenerPorIdInt(String idInt) {
		var row = repository.obtenerDetallePorIdInt(idInt)
				.orElseThrow(() -> new IllegalArgumentException(
                        "No existe preinternamiento para idInt: " + idInt));
		
		PreinternamientoDetalleResponse dto = new PreinternamientoDetalleResponse();
		dto.setIdInt(row.getId_int());
        dto.setIdCtacte(row.getId_ctacte());
        dto.setIdMedico(row.getId_medico());
        dto.setIdEspecialidad(row.getId_especialidad());
        dto.setTipoInt(row.getTipo_int());
        dto.setSucursal(row.getSucursal());
        dto.setPaquete(row.getPaquete());
        dto.setMedico(row.getMedico());
        dto.setEspecialidad(row.getEsp());
        dto.setFechaPre(row.getFecha_pre());
        dto.setResponsableNombre(row.getResp_nombre());
        dto.setResponsableDirec(row.getResp_direc());
        dto.setResponsableFono(row.getResp_fono());
        dto.setNroHab(row.getNro_Hab());
        dto.setTipoHab(row.getTipo_Hab());
        
		
		return dto; 
	}
}
