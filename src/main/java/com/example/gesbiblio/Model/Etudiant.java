package com.example.gesbiblio.Model;

import lombok.Data;

import javax.persistence.*;
import java.util.List;

@Data
@Entity
public class Etudiant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nom;
    private String prenom;
    private String email;
    private String matricule;

    @OneToMany(mappedBy = "etudiant")
    private List<Emprunt> emprunts;

    @Override
    public String toString() {
        return this.prenom+" "+this.nom;
    }
}
