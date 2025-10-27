package ma.projet.classes;

import jakarta.persistence.*;
import java.util.Date;
import java.util.List;

/**
 * Entité représentant une tâche
 * Une tâche appartient à un projet et peut être réalisée par plusieurs employés
 */
@Entity
@Table(name = "taches")
@NamedQueries({
    @NamedQuery(
        name = "Tache.findAll",
        query = "SELECT t FROM Tache t"
    ),
    @NamedQuery(
        name = "Tache.findById",
        query = "SELECT t FROM Tache t WHERE t.id = :id"
    ),
    @NamedQuery(
        name = "Tache.findByPrixSuperieur",
        query = "SELECT t FROM Tache t WHERE t.prix > :prix"
    )
})
public class Tache {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    @Column(nullable = false, length = 100)
    private String nom;
    
    @Temporal(TemporalType.DATE)
    @Column(name = "date_debut_prevue", nullable = false)
    private Date dateDebutPrevue;
    
    @Temporal(TemporalType.DATE)
    @Column(name = "date_fin_prevue", nullable = false)
    private Date dateFinPrevue;
    
    @Column(nullable = false)
    private double prix;
    
    // Relation : Une tâche appartient à un projet
    @ManyToOne
    @JoinColumn(name = "projet_id", nullable = false)
    private Projet projet;
    
    // Relation : Une tâche peut être réalisée par plusieurs employés (via EmployeTache)
    @OneToMany(mappedBy = "tache", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<EmployeTache> employeTaches;
    
    // Constructeurs
    public Tache() {
    }
    
    public Tache(String nom, Date dateDebutPrevue, Date dateFinPrevue, double prix, Projet projet) {
        this.nom = nom;
        this.dateDebutPrevue = dateDebutPrevue;
        this.dateFinPrevue = dateFinPrevue;
        this.prix = prix;
        this.projet = projet;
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
    
    public Date getDateDebutPrevue() {
        return dateDebutPrevue;
    }
    
    public void setDateDebutPrevue(Date dateDebutPrevue) {
        this.dateDebutPrevue = dateDebutPrevue;
    }
    
    public Date getDateFinPrevue() {
        return dateFinPrevue;
    }
    
    public void setDateFinPrevue(Date dateFinPrevue) {
        this.dateFinPrevue = dateFinPrevue;
    }
    
    public double getPrix() {
        return prix;
    }
    
    public void setPrix(double prix) {
        this.prix = prix;
    }
    
    public Projet getProjet() {
        return projet;
    }
    
    public void setProjet(Projet projet) {
        this.projet = projet;
    }
    
    public List<EmployeTache> getEmployeTaches() {
        return employeTaches;
    }
    
    public void setEmployeTaches(List<EmployeTache> employeTaches) {
        this.employeTaches = employeTaches;
    }
    
    @Override
    public String toString() {
        return "Tache{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", dateDebutPrevue=" + dateDebutPrevue +
                ", dateFinPrevue=" + dateFinPrevue +
                ", prix=" + prix +
                '}';
    }
}
