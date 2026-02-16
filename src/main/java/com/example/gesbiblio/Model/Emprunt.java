package com.example.gesbiblio.Model;

import lombok.Data;

import javax.persistence.*;
import java.time.LocalDate;

@Data
@Entity
public class Emprunt {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate dateEmprunt;
    private LocalDate dateRetourPrevue;

    @ManyToOne
    private Etudiant etudiant;

    @ManyToOne
    private Livre livre;


}
