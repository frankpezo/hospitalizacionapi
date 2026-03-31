package com.hospitalizacionapi.hospitalizacionapi.service.liquidador;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospitalizacionapi.hospitalizacionapi.dto.liquidador.LiquidadorDto;
import com.hospitalizacionapi.hospitalizacionapi.repository.liquidador.LiquidadorRepository;

@Service
public class LiquidadorService {
	@Autowired
	private LiquidadorRepository repository; 
	
	public List<LiquidadorDto> listaLiquidadorService(){
		List<Object[]> lista = repository.listarLiquidadorRaw();
		List<LiquidadorDto> respuesta = new ArrayList<>();
		
		for(Object[] row : lista) {
			LiquidadorDto dto = new LiquidadorDto(
					String.valueOf(row[0]), //idPersonal
					String.valueOf(row[1])  //nombre
					);
			respuesta.add(dto);
		}
		return respuesta; 
	}
}
