package com.hospitalizacionapi.hospitalizacionapi.service.sucursal;

import java.util.List;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospitalizacionapi.hospitalizacionapi.repository.SucursalRepository;
import com.hospitalizacionapi.hospitalizacionapi.dto.sucursal.*;
import com.hospitalizacionapi.hospitalizacionapi.entity.sucursal.SucursalEntity;

@Service
public class SucursalService {
	@Autowired
	private SucursalRepository repository; 
	
	public List<SucursalDto> listarSucursal(){
		List<SucursalEntity> lista = repository.listaSucursal();
		List<SucursalDto> respuesta = new ArrayList<>();
		
		for(SucursalEntity datos : lista) {
			SucursalDto dto = new SucursalDto();
			
			dto.setNumero(datos.getNumero());
			dto.setNombre(datos.getNombre());
			
			respuesta.add(dto);
		}
		
		return respuesta; 
	}

}
