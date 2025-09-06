// Archivo: src/main/java/com/grupobacata/dianautomation/dto/LoginRequest.java
package com.grupobacata.dianautomation.dto;

public class LoginRequest {
    private String nit;
    private String companyId;

    // Getters y Setters (necesarios para que Spring mapee el JSON)
    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getCompanyId() {
        return companyId;
    }

    public void setCompanyId(String companyId) {
        this.companyId = companyId;
    }
}