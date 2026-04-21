package com.hospitalizacionapi.hospitalizacionapi.controller.internamiento;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospitalizacionapi.hospitalizacionapi.dto.internamiento.DetalleInternamientoDto;
import com.hospitalizacionapi.hospitalizacionapi.dto.internamiento.FinalizarInternamientoRequest;
import com.hospitalizacionapi.hospitalizacionapi.service.internamiento.InternamientoService;

@RestController
@RequestMapping("/api")
public class InternamientoController {
	@Autowired
   private final InternamientoService service; 
   
   public InternamientoController(InternamientoService service) {
	   this.service = service; 
   }
   
   
   @GetMapping("/detalleinterhabitacion/{idInt}")
   public ResponseEntity<Map<String, Object>> obtenerDetalleInt(@PathVariable String idInt){
	   DetalleInternamientoDto dto = service.obtenerDetalleInternamiento(idInt);
	   
	   Map<String, Object> response = new HashMap<>(); 
	   response.put("estado", "success");
	   response.put("data", dto);
	   
	   return ResponseEntity.ok(response);
   }
   
   //AL FINALIZAR INTERNAMIENTO
   @PostMapping("/finalizarinternamiento")
   public ResponseEntity<Map<String, Object>> finalizarInternamiento(@RequestBody FinalizarInternamientoRequest request) {
       Map<String, Object> response = new HashMap<>();
       try {
           boolean ok = service.finalizarInternamiento(request.getIdInt(), request.getIdCtacte());
           if (!ok) throw new IllegalArgumentException("No se pudo finalizar el internamiento");

           response.put("estado", "success");
           response.put("mensaje", "Internamiento finalizado correctamente");
           return ResponseEntity.ok(response);
       } catch (Exception e) {
           response.put("estado", "error");
           response.put("mensaje", e.getMessage());
           return ResponseEntity.status(500).body(response);
       }
   }
}
