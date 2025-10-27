package ma.projet.classes;

import jakarta.persistence.*;
import java.util.Date;
import java.util.List;

/**
 * Entité représentant un projet
 * Un projet contient plusieurs tâches et peut être géré par un employé
 */
@Entity
@Table(name = "projets")
@NamedQueries({
    @NamedQuery(
        name = "Projet.findAll",
        query = "SELECT p FROM Projet p"
    ),
    @NamedQuery(
        name = "Projet.findById",
        query = "SELECT p FROM Projet p WHERE p.id = :id"
    )
})
public class Projet {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    @Column(nullable = false, length = 100)
    private String nom;
    
    @Temporal(TemporalType.DATE)
    @Column(name = "date_debut", nullable = false)
    private Date dateDebut;
    
    @Temporal(TemporalType.DATE)
    @Column(name = "date_fin")
    private Date dateFin;
    
    // Relation : Un projet a plusieurs tâches
    @OneToMany(mappedBy = "projet", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Tache> taches;
    
    // Relation : Un projet est géré par un employé (chef de projet)
    @ManyToOne
    @JoinColumn(name = "chef_projet_id")
    private Employe chefProjet;
    
    // Constructeurs
    public Projet() {
    }
    
    public Projet(String nom, Date dateDebut) {
        this.nom = nom;
        this.dateDebut = dateDebut;
    }
    
    public Projet(String nom, Date dateDebut, Date dateFin, Employe chefProjet) {
        this.nom = nom;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.chefProjet = chefProjet;
    }
    
    // Getters et Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getNom() {
        return nom;
    }
    
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public Date getDateDebut() {
        return dateDebut;
    }
    
    public void setDateDebut(Date dateDebut) {
        this.dateDebut = dateDebut;
    }
    
    public Date getDateFin() {
        return dateFin;
    }
    
    public void setDateFin(Date dateFin) {
        this.dateFin = dateFin;
    }
    
    public List<Tache> getTaches() {
        return taches;
    }
    
    public void setTaches(List<Tache> taches) {
        this.taches = taches;
    }
    
    public Employe getChefProjet() {
        return chefProjet;
    }
    
    public void setChefProjet(Employe chefProjet) {
        this.chefProjet = chefProjet;
    }
    
    @Override
    public String toString() {
        return "Projet{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", dateDebut=" + dateDebut +
                ", dateFin=" + dateFin +
                '}';
    }
}
