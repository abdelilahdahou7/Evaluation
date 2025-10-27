package ma.projet.beans;

import jakarta.persistence.*;
import java.util.Date;

/**
 * Entité représentant un mariage entre un homme et une femme
 */
@Entity
public class Mariage {
    
    @EmbeddedId
    private MariagePK id;
    
    @ManyToOne
    @JoinColumn(name = "homme", insertable = false, updatable = false)
    private Homme homme;
    
    @ManyToOne
    @JoinColumn(name = "femme", insertable = false, updatable = false)
    private Femme femme;
    
    @Temporal(TemporalType.DATE)
    private Date dateFin;
    
    @Column(nullable = false)
    private int nbrEnfants;

    // Constructeurs
    public Mariage() {
        this.nbrEnfants = 0;
    }

    public Mariage(MariagePK id, Homme homme, Femme femme, Date dateFin, int nbrEnfants) {
        this.id = id;
        this.homme = homme;
        this.femme = femme;
        this.dateFin = dateFin;
        this.nbrEnfants = nbrEnfants;
    }

    // Getters et Setters
    public MariagePK getId() {
        return id;
    }

    public void setId(MariagePK id) {
        this.id = id;
    }

    public Homme getHomme() {
        return homme;
    }

    public void setHomme(Homme homme) {
        this.homme = homme;
    }

    public Femme getFemme() {
        return femme;
    }

    public void setFemme(Femme femme) {
        this.femme = femme;
    }

    public Date getDateFin() {
        return dateFin;
    }

    public void setDateFin(Date dateFin) {
        this.dateFin = dateFin;
    }

    public int getNbrEnfants() {
        return nbrEnfants;
    }

    public void setNbrEnfants(int nbrEnfants) {
        this.nbrEnfants = nbrEnfants;
    }

    @Override
    public String toString() {
        return "Mariage{" +
                "homme=" + homme.getNom() + " " + homme.getPrenom() +
                ", femme=" + femme.getNom() + " " + femme.getPrenom() +
                ", dateDebut=" + id.getDateDebut() +
                ", dateFin=" + dateFin +
                ", nbrEnfants=" + nbrEnfants +
                '}';
    }
}
