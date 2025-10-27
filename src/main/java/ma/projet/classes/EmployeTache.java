package ma.projet.classes;

import jakarta.persistence.*;
import java.util.Date;

/**
 * Entité représentant la relation entre un employé et une tâche
 * Cette classe permet de suivre les dates réelles de réalisation d'une tâche par un employé
 */
@Entity
@Table(name = "employe_tache")
@NamedQueries({
    @NamedQuery(
        name = "EmployeTache.findAll",
        query = "SELECT et FROM EmployeTache et"
    ),
    @NamedQuery(
        name = "EmployeTache.findByEmploye",
        query = "SELECT et FROM EmployeTache et WHERE et.employe.id = :employeId"
    ),
    @NamedQuery(
        name = "EmployeTache.findByTache",
        query = "SELECT et FROM EmployeTache et WHERE et.tache.id = :tacheId"
    ),
    @NamedQuery(
        name = "EmployeTache.findByDateRange",
        query = "SELECT et FROM EmployeTache et WHERE et.dateDebutReelle BETWEEN :dateDebut AND :dateFin"
    )
})
public class EmployeTache {
    
    @EmbeddedId
    private EmployeTachePK id;
    
    @ManyToOne
    @MapsId("employeId")
    @JoinColumn(name = "employe_id")
    private Employe employe;
    
    @ManyToOne
    @MapsId("tacheId")
    @JoinColumn(name = "tache_id")
    private Tache tache;
    
    @Temporal(TemporalType.DATE)
    @Column(name = "date_debut_reelle", nullable = false)
    private Date dateDebutReelle;
    
    @Temporal(TemporalType.DATE)
    @Column(name = "date_fin_reelle")
    private Date dateFinReelle;
    
    // Constructeurs
    public EmployeTache() {
    }
    
    public EmployeTache(Employe employe, Tache tache, Date dateDebutReelle) {
        this.employe = employe;
        this.tache = tache;
        this.dateDebutReelle = dateDebutReelle;
        this.id = new EmployeTachePK(employe.getId(), tache.getId());
    }
    
    public EmployeTache(Employe employe, Tache tache, Date dateDebutReelle, Date dateFinReelle) {
        this.employe = employe;
        this.tache = tache;
        this.dateDebutReelle = dateDebutReelle;
        this.dateFinReelle = dateFinReelle;
        this.id = new EmployeTachePK(employe.getId(), tache.getId());
    }
    
    // Getters et Setters
    public EmployeTachePK getId() {
        return id;
    }
    
    public void setId(EmployeTachePK id) {
        this.id = id;
    }
    
    public Employe getEmploye() {
        return employe;
    }
    
    public void setEmploye(Employe employe) {
        this.employe = employe;
    }
    
    public Tache getTache() {
        return tache;
    }
    
    public void setTache(Tache tache) {
        this.tache = tache;
    }
    
    public Date getDateDebutReelle() {
        return dateDebutReelle;
    }
    
    public void setDateDebutReelle(Date dateDebutReelle) {
        this.dateDebutReelle = dateDebutReelle;
    }
    
    public Date getDateFinReelle() {
        return dateFinReelle;
    }
    
    public void setDateFinReelle(Date dateFinReelle) {
        this.dateFinReelle = dateFinReelle;
    }
    
    @Override
    public String toString() {
        return "EmployeTache{" +
                "employe=" + employe.getNom() + " " + employe.getPrenom() +
                ", tache=" + tache.getNom() +
                ", dateDebutReelle=" + dateDebutReelle +
                ", dateFinReelle=" + dateFinReelle +
                '}';
    }
}
