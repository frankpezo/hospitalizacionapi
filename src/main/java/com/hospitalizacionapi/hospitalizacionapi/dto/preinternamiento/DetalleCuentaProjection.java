package com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento;

public interface DetalleCuentaProjection {
    String getNro_ctacte();

    String getNom_paciente();

    String getNom_titular();

    String getNom_compania();

    String getNom_empresa();

    String getNom_plan();

    String getNom_tipo_ate();

    String getCodggss();

    String getLimite();

    String getConsumo();

    java.time.LocalDateTime getFecha_ini();
    
    //Para la búsqueda de cuenta hospitalizadas con registro de preinternamiento
    String getId_int_activo();
    String getId_liq_user();
}
