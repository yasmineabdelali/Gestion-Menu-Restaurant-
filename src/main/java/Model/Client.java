package Model ;
import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Entity
@Table(name = "Client")
@Data
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // identity ye5dem kima ya3ref
    @Column(name = "idClient") //nsamyh ch n7eb
    private Long idClient;
    private String identifiant;
    @Temporal(TemporalType.DATE) //n7otouhe ken m3a type Date
    private Date datePremiereVisite;

    @Transient // ma3neha l'attribut hedha ma t7ottouch fyl BD
    Integer difference;



    public Long getIdClient() {
        return idClient;
    }

    public void setIdClient(Long idClient) {
        this.idClient = idClient;
    }

    public String getIdentifiant() {
        return identifiant;
    }

    public void setIdentifiant(String identifiant) {
        this.identifiant = identifiant;
    }

    public Date getDatePremiereVisite() {
        return datePremiereVisite;
    }

    public void setDatePremiereVisite(Date datePremiereVisite) {
        this.datePremiereVisite = datePremiereVisite;
    }

    public Integer getDifference() {
        return difference;
    }

    public void setDifference(Integer difference) {
        this.difference = difference;
    }


}