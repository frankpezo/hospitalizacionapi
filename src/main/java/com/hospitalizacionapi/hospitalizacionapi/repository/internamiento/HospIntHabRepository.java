package com.hospitalizacionapi.hospitalizacionapi.repository.internamiento;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospitalizacionapi.hospitalizacionapi.entity.hosp_int_hab.HospIntHabEntity;

public interface HospIntHabRepository extends JpaRepository<HospIntHabEntity, String> {
	Optional<HospIntHabEntity> findByIdInt(String idInt);
}
