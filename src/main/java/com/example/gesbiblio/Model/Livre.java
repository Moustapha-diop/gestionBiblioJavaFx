package com.example.gesbiblio.Model;

import lombok.Data;

import javax.persistence.*;
import java.util.List;

@Data
@Entity
public class Livre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String ibn;
    private String titre;
    private String auteur;

    @OneToMany(mappedBy = "livre")
    private List<Emprunt> emprunts;

    @Override
    public String toString() {
        return this.titre;
    }

}
