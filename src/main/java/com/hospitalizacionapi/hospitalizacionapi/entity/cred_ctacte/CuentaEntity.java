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

    public String getIdCtaCte() {
        return idCtaCte;
    }

    public void setIdCtaCte(String idCtaCte) {
        this.idCtaCte = idCtaCte;
    }

}
