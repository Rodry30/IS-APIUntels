package pe.edu.untels.apiuntels.dtos;

public class ProviderDTO {
    private String nameProvider;
    private String adressProvider;
    private String phoneProvider;
    private float amountWarrantyProvider;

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

    public float getAmountWarrantyProvider() {
        return amountWarrantyProvider;
    }

    public void setAmountWarrantyProvider(float amountWarrantyProvider) {
        this.amountWarrantyProvider = amountWarrantyProvider;
    }
}
