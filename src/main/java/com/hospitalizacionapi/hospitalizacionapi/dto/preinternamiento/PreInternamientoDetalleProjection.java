package com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento;

public interface PreInternamientoDetalleProjection {
	String getId_int();
    String getId_ctacte();
    String getId_medico();
    String getId_especialidad();
    String getTipo_int();
    String getSucursal();
    String getPaquete();
    String getMedico();
    String getEsp();
    String getFecha_pre();
    String getResp_nombre();
    String getResp_direc();
    String getResp_fono();
    String getNro_Hab();
    String getTipo_Hab();
}
