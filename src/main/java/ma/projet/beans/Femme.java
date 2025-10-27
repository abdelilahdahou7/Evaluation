package ma.projet.beans;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Entité représentant une femme dans le système de gestion de l'état civil
 */
@Entity
@NamedQueries({
    @NamedQuery(
        name = "Femme.findMarriedTwiceOrMore",
        query = "SELECT f FROM Femme f WHERE (SELECT COUNT(m) FROM Mariage m WHERE m.femme = f) >= 2"
    )
})
public class Femme extends Personne {
    
    @OneToMany(mappedBy = "femme", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    private List<Mariage> mariages;

    // Constructeurs
    public Femme() {
        super();
        this.mariages = new ArrayList<>();
    }

    public Femme(String nom, String prenom, String telephone, String adresse, Date dateNaissance) {
        super(nom, prenom, telephone, adresse, dateNaissance);
        this.mariages = new ArrayList<>();
    }

    // Getters et Setters
    public List<Mariage> getMariages() {
        return mariages;
    }

    public void setMariages(List<Mariage> mariages) {
        this.mariages = mariages;
    }

    @Override
    public String toString() {
        return "Femme{" +
                "id=" + getId() +
                ", nom='" + getNom() + '\'' +
                ", prenom='" + getPrenom() + '\'' +
                ", dateNaissance=" + getDateNaissance() +
                '}';
    }
}
