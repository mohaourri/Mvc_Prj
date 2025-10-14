package com.ehei.gi4.mvcproject.Entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Entity
@Data
@AllArgsConstructor

public class Patient {


    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotEmpty(message = "Le nom est obligatoire")
    private String nom;

    @NotNull(message = "La date de naissance est obligatoire")
    @Past(message = "La date doit être dans le passé")
    @Temporal(TemporalType. TIMESTAMP)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date dateNaissance;

    private  boolean malade;

    @Min(value = 0, message = "Le score doit être ≥ 0")
    @Max(value = 100, message = "Le score doit être ≤ 100")
    private int  score;


    public void setMalade(boolean malade) {
        this.malade = malade;
    }

    public void setDateNaissance(Date dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Date getDateNaissance() {
        return dateNaissance;
    }

    public int getScore() {
        return score;
    }

    public String getNom() {
        return nom;
    }

    public boolean isMalade() {
        return malade;
    }

    public Long getId() {
        return id;
    }

    public Patient(String mohammed, Date date, boolean b, int i) {
        this.nom = mohammed;
        this.dateNaissance = date;
        this.malade = b;
        this.score = i;
    }

    public Patient() {


    }
    @Override
    public String toString() {
        return nom;
    }
}
