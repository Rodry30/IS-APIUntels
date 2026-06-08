package pe.edu.untels.apiuntels.entities;

import jakarta.persistence.*;
import org.hibernate.annotations.ManyToAny;

import java.time.LocalDate;

@Entity
@Table(name = "Software")
public class Software {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idSoftware;

    @Column(name = "nameSoftware",length = 30,nullable = false)
    private String nameSoftware;

    @Column(name = "versionSoftware",length = 5,nullable = false)
    private String  versionSoftware;

    @Column(name = "typeSoftware",length = 20,nullable = false)
    private String typeSoftware;
    @Column(name = "licenseSoftware",length = 20,nullable = false)
    private String licenseSoftware;
    @Column(name = "statusSoftware",nullable = false)
    private boolean statusSoftware;
    @Column(name = "purchaseDateSoftware",length = 20,nullable = false)
    private LocalDate purchaseDateSoftware;
    @ManyToOne
    @JoinColumn(name ="idProvider")
    private Provider provider;

    public Software() {
    }

    public Software(int idSoftware, String nameSoftware, String versionSoftware, String typeSoftware, String licenseSoftware, boolean statusSoftware, LocalDate purchaseDateSoftware, Provider provider) {
        this.idSoftware = idSoftware;
        this.nameSoftware = nameSoftware;
        this.versionSoftware = versionSoftware;
        this.typeSoftware = typeSoftware;
        this.licenseSoftware = licenseSoftware;
        this.statusSoftware = statusSoftware;
        this.purchaseDateSoftware = purchaseDateSoftware;
        this.provider = provider;
    }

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

    public Provider getProvider() {
        return provider;
    }

    public void setProvider(Provider provider) {
        this.provider = provider;
    }
}
