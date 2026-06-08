package pe.edu.untels.apiuntels.dtos;

import java.time.LocalDate;

public class ProviderInsertDTO {
    private int idProvider;
    private String nameProvider;
    private String adressProvider;
    private String phoneProvider;
    private boolean statusProvider;
    private LocalDate dateRegisterProvider;
    private float amountWarrantyProvider;

    public int getIdProvider() {
        return idProvider;
    }

    public void setIdProvider(int idProvider) {
        this.idProvider = idProvider;
    }

    public String getNameProvider() {
        return nameProvider;
    }

    public void setNameProvider(String nameProvider) {
        this.nameProvider = nameProvider;
    }

    public String getAdressProvider() {
        return adressProvider;
    }

    public void setAdressProvider(String adressProvider) {
        this.adressProvider = adressProvider;
    }

    public String getPhoneProvider() {
        return phoneProvider;
    }

    public void setPhoneProvider(String phoneProvider) {
        this.phoneProvider = phoneProvider;
    }

    public boolean isStatusProvider() {
        return statusProvider;
    }

    public void setStatusProvider(boolean statusProvider) {
        this.statusProvider = statusProvider;
    }

    public LocalDate getDateRegisterProvider() {
        return dateRegisterProvider;
    }

    public void setDateRegisterProvider(LocalDate dateRegisterProvider) {
        this.dateRegisterProvider = dateRegisterProvider;
    }

    public float getAmountWarrantyProvider() {
        return amountWarrantyProvider;
    }

    public void setAmountWarrantyProvider(float amountWarrantyProvider) {
        this.amountWarrantyProvider = amountWarrantyProvider;
    }
}
