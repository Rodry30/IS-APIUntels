package pe.edu.untels.apiuntels.dtos;


import java.time.LocalDate;

public class SoftwareDTO {
     private int idSoftware;
     private String nameSoftware;
     private String versionSoftware;
     private String typeSoftware;
     private String licenseSoftware;
     private boolean statusSoftware;
     private LocalDate purchaseDateSoftware;
     private int idProvider;

    public int getIdSoftware() {
        return idSoftware;
    }

    public void setIdSoftware(int idSoftware) {
        this.idSoftware = idSoftware;
    }

    public String getNameSoftware() {
        return nameSoftware;
    }

    public void setNameSoftware(String nameSoftware) {
        this.nameSoftware = nameSoftware;
    }

    public String getVersionSoftware() {
        return versionSoftware;
    }

    public void setVersionSoftware(String versionSoftware) {
        this.versionSoftware = versionSoftware;
    }

    public String getTypeSoftware() {
        return typeSoftware;
    }

    public void setTypeSoftware(String typeSoftware) {
        this.typeSoftware = typeSoftware;
    }

    public String getLicenseSoftware() {
        return licenseSoftware;
    }

    public void setLicenseSoftware(String licenseSoftware) {
        this.licenseSoftware = licenseSoftware;
    }

    public boolean isStatusSoftware() {
        return statusSoftware;
    }

    public void setStatusSoftware(boolean statusSoftware) {
        this.statusSoftware = statusSoftware;
    }

    public LocalDate getPurchaseDateSoftware() {
        return purchaseDateSoftware;
    }

    public void setPurchaseDateSoftware(LocalDate purchaseDateSoftware) {
        this.purchaseDateSoftware = purchaseDateSoftware;
    }

    public int getIdProvider() {
        return idProvider;
    }

    public void setIdProvider(int idProvider) {
        this.idProvider = idProvider;
    }
}
