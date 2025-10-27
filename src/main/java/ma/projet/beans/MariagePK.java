package ma.projet.beans;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

/**
 * Clé primaire composite pour l'entité Mariage
 */
@Embeddable
public class MariagePK implements Serializable {
    
    private int homme;
    private int femme;
    
    @Temporal(TemporalType.DATE)
    private Date dateDebut;

    // Constructeurs
    public MariagePK() {
    }

    public MariagePK(int homme, int femme, Date dateDebut) {
        this.homme = homme;
        this.femme = femme;
        this.dateDebut = dateDebut;
    }

    // Getters et Setters
    public int getHomme() {
        return homme;
    }

    public void setHomme(int homme) {
        this.homme = homme;
    }

    public int getFemme() {
        return femme;
    }

    public void setFemme(int femme) {
        this.femme = femme;
    }

    public Date getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(Date dateDebut) {
        this.dateDebut = dateDebut;
    }

    // equals et hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MariagePK mariagePK = (MariagePK) o;
        return homme == mariagePK.homme &&
               femme == mariagePK.femme &&
               Objects.equals(dateDebut, mariagePK.dateDebut);
    }

    @Override
    public int hashCode() {
        return Objects.hash(homme, femme, dateDebut);
    }
}
