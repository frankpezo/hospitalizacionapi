package com.hospitalizacionapi.hospitalizacionapi.dto.sucursal;

public class SucursalDto {
   private String numero;
   private String nombre; 
   
   public SucursalDto() {}
   public SucursalDto(String numero, String nombre) {
	   this.numero = numero; 
	   this.nombre = nombre;
   }
   
   
   //Getters y setters
   public String getNumero() {return numero; }
   public void setNumero(String numero) {this.numero = numero; }
   
   public String getNombre() {return nombre; }
   public void setNombre(String nombre) {this.nombre = nombre; }
}
