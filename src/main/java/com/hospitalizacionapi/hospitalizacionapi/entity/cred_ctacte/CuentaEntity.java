package com.hospitalizacionapi.hospitalizacionapi.entity.cred_ctacte;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "CRED_CTACTE")
public class CuentaEntity {
    @Id
    @Column(name = "ID_CTACTE")
    private String idCtaCte;

    @Column(name="titular")
    private String titular; 
    
    @Column(name="paquete")
    private String paquete; 
    
    @Column(name="id_liq_user")
    private String idLiqUser;
    
    
    
    
    public CuentaEntity() {}
    public CuentaEntity(String idCtacte, String titular, String paquete, String idLiqUser) {
    	  this.idCtaCte = idCtacte;
    	  this.titular = titular;
    	  this.paquete = paquete;
    	  this.idLiqUser = idLiqUser; 
    }
    
    
    //Getters y setters
    public String getIdCtaCte() {
        return idCtaCte;
    }

    public void setIdCtaCte(String idCtaCte) {
        this.idCtaCte = idCtaCte;
    }
    
    public String getTitular() {return titular; }
    public void setTitular(String titular) {this.titular = titular; }
    
    public String getPaquete() {return paquete; }
    public void setPaquete(String paquete) {this.paquete = paquete; }

    public String getIdLiqUser() {return idLiqUser; }
    public void setIdLiqUser(String idLiqUser) {this.idLiqUser = idLiqUser; }
}
