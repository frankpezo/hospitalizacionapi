package com.hospitalizacionapi.hospitalizacionapi.service.internamiento;

import org.springframework.stereotype.Service;

import com.hospitalizacionapi.hospitalizacionapi.dto.internamiento.HospIntHabDto;
import com.hospitalizacionapi.hospitalizacionapi.entity.hosp_int_hab.HospIntHabEntity;
import com.hospitalizacionapi.hospitalizacionapi.repository.internamiento.HospIntHabRepository;

@Service
public class HospIntHabService {
		private final HospIntHabRepository repository; 
		
		public HospIntHabService(HospIntHabRepository repository) {
			this.repository = repository; 
		}
		
		public HospIntHabEntity guardarHospIntHab(HospIntHabDto dto) {
			HospIntHabEntity entity = repository.findByIdInt(dto.getIdInt()).orElse(new HospIntHabEntity());
			
			if(entity.getIdIntHab() == null) {
				entity.setIdIntHab(String.valueOf(System.currentTimeMillis()));
			}
			
			entity.setIdInt(dto.getIdInt());
			entity.setIdCtacte(dto.getIdCtacte());
			entity.setIdServicio(dto.getIdServicio());
			entity.setFecha(dto.getFecha());
			entity.setHora(dto.getHora());
			entity.setEstado(dto.getEstado());
			entity.setCama(dto.getCama());
			
			return repository.save(entity);
		}
}
