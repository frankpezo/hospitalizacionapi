package com.hospitalizacionapi.hospitalizacionapi.repository.preinternamiento;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospitalizacionapi.hospitalizacionapi.entity.HospitalizacionInternoResponsable.HospitalizacionInternoResponsable;

public interface HospitalizacionInternoResponsableRepository
        extends JpaRepository<HospitalizacionInternoResponsable, String> {
    Optional<HospitalizacionInternoResponsable> findFirstByIdInt(String idInt);

}
