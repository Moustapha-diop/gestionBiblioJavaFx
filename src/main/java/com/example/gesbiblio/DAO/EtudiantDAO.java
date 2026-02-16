package com.example.gesbiblio.DAO;

import com.example.gesbiblio.Model.Etudiant;

import javax.persistence.EntityManager;
import java.util.List;

public class EtudiantDAO {
    public void ajoutEtudiant(Etudiant e, EntityManager em){
        em.persist(e);
    }

    public List<Etudiant> listerEtudiant(EntityManager em){
       return em.createQuery("from Etudiant",Etudiant.class).getResultList();

    }
    public void modifierEtudiant(Etudiant e, EntityManager em){
        em.merge(e);
    }

    public void supprimerEtudiant(Etudiant e, EntityManager em){
        em.remove(em.merge(e));
    }
}
