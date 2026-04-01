package com.hospitalizacionapi.hospitalizacionapi.repository.preinternamiento;



import org.springframework.data.jpa.repository.JpaRepository;


import com.hospitalizacionapi.hospitalizacionapi.entity.HospitalizacionInternamiento.HospitalizacionInternamientoEntity;


public interface HospitalizacionInternamientoRepository
        extends JpaRepository<HospitalizacionInternamientoEntity, String> {
					
}
