package pe.edu.untels.apiuntels.entities;

import jakarta.persistence.*;

import java.time.LocalDate;
@Entity
@Table(name = "Provider")
public class Provider {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idProvider;

    @Column(name = "nameProvider",length = 15,nullable = false)
    private String nameProvider;

    @Column(name = "adressProvider",length = 30,nullable = false)
    private String adressProvider;

    @Column(name = "phoneProvider",length = 9,nullable = false)
    private String phoneProvider;

    @Column(name = "statusProvider",nullable = false)
    private boolean statusProvider;

    @Column(name = "dateRegisterProvider",nullable = false)
    private LocalDate dateRegisterProvider;

    @Column(name = "amountWarrantyProvider",nullable = false)
    private float amountWarrantyProvider;

    public Provider() {
    }

    public Provider(int idProvider, String nameProvider, String adressProvider, String phoneProvider, boolean statusProvider, LocalDate dateRegisterProvider, float amountWarrantyProvider) {
        this.idProvider = idProvider;
        this.nameProvider = nameProvider;
        this.adressProvider = adressProvider;
        this.phoneProvider = phoneProvider;
        this.statusProvider = statusProvider;
        this.dateRegisterProvider = dateRegisterProvider;
        this.amountWarrantyProvider = amountWarrantyProvider;
    }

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
