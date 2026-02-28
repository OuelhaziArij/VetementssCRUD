package com.arij.vetements.entities;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Collection {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCol;
    private String nomCol;
    private String descriptionCol;

    @JsonIgnore
    @OneToMany(mappedBy = "collection")
    private List<Vetement> vetements;

    public Long getIdCol() { return idCol; }
    public void setIdCol(Long idCol) { this.idCol = idCol; }

    public String getNomCol() { return nomCol; }
    public void setNomCol(String nomCol) { this.nomCol = nomCol; }

    public String getDescriptionCol() { return descriptionCol; }
    public void setDescriptionCol(String descriptionCol) { this.descriptionCol = descriptionCol; }
}