package ma.projet.classes;

import jakarta.persistence.*;
import java.util.List;

/**
 * Entité représentant un employé
 * Un employé peut gérer des projets et réaliser plusieurs tâches
 */
@Entity
@Table(name = "employes")
@NamedQueries({
    @NamedQuery(
        name = "Employe.findAll",
        query = "SELECT e FROM Employe e"
    ),
    @NamedQuery(
        name = "Employe.findById",
        query = "SELECT e FROM Employe e WHERE e.id = :id"
    )
})
public class Employe {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    @Column(nullable = false, length = 50)
    private String nom;
    
    @Column(nullable = false, length = 50)
    private String prenom;
    
    @Column(length = 15)
    private String telephone;
    
    // Relation : Un employé peut gérer plusieurs projets
    @OneToMany(mappedBy = "chefProjet", fetch = FetchType.LAZY)
    private List<Projet> projetsGeres;
    
    // Relation : Un employé réalise plusieurs tâches (via EmployeTache)
    @OneToMany(mappedBy = "employe", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<EmployeTache> employeTaches;
    
    // Constructeurs
    public Employe() {
    }
    
    public Employe(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
    }
    
    public Employe(String nom, String prenom, String telephone) {
        this.nom = nom;
        this.prenom = prenom;
        this.telephone = telephone;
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
    
    public String getPrenom() {
        return prenom;
    }
    
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }
    
    public String getTelephone() {
        return telephone;
    }
    
    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }
    
    public List<Projet> getProjetsGeres() {
        return projetsGeres;
    }
    
    public void setProjetsGeres(List<Projet> projetsGeres) {
        this.projetsGeres = projetsGeres;
    }
    
    public List<EmployeTache> getEmployeTaches() {
        return employeTaches;
    }
    
    public void setEmployeTaches(List<EmployeTache> employeTaches) {
        this.employeTaches = employeTaches;
    }
    
    @Override
    public String toString() {
        return "Employe{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", telephone='" + telephone + '\'' +
                '}';
    }
}
