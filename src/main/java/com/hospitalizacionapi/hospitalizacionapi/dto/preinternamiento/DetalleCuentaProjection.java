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
}
