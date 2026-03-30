package com.hospitalizacionapi.hospitalizacionapi.repository.medicos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.hospitalizacionapi.hospitalizacionapi.entity.medicos.MedicoEntity;

public interface MedicoRepository extends JpaRepository<MedicoEntity, String> {
	@Query(value="select id_personal, nombre(id_personal) nombre,  codigo, esp_med(id_personal) esp from datos_medico WHERE estado=1", nativeQuery=true)
	List<Object[]> listarMedicosRaw();
}
