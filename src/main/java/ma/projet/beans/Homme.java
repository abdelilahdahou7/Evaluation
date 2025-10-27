package ma.projet.beans;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Entité représentant un homme dans le système de gestion de l'état civil
 */
@Entity
public class Homme extends Personne {
    
    @OneToMany(mappedBy = "homme", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    private List<Mariage> mariages;

    // Constructeurs
    public Homme() {
        super();
        this.mariages = new ArrayList<>();
    }

    public Homme(String nom, String prenom, String telephone, String adresse, Date dateNaissance) {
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
        return "Homme{" +
                "id=" + getId() +
                ", nom='" + getNom() + '\'' +
                ", prenom='" + getPrenom() + '\'' +
                ", dateNaissance=" + getDateNaissance() +
                '}';
    }
}
