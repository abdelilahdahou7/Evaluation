package ma.projet.classes;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;

/**
 * Classe représentant la clé primaire composite de EmployeTache
 */
@Embeddable
public class EmployeTachePK implements Serializable {
    
    @Column(name = "employe_id")
    private int employeId;
    
    @Column(name = "tache_id")
    private int tacheId;
    
    public EmployeTachePK() {
    }
    
    public EmployeTachePK(int employeId, int tacheId) {
        this.employeId = employeId;
        this.tacheId = tacheId;
    }
    
    public int getEmployeId() {
        return employeId;
    }
    
    public void setEmployeId(int employeId) {
        this.employeId = employeId;
    }
    
    public int getTacheId() {
        return tacheId;
    }
    
    public void setTacheId(int tacheId) {
        this.tacheId = tacheId;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        
        EmployeTachePK that = (EmployeTachePK) o;
        
        if (employeId != that.employeId) return false;
        return tacheId == that.tacheId;
    }
    
    @Override
    public int hashCode() {
        int result = employeId;
        result = 31 * result + tacheId;
        return result;
    }
}
