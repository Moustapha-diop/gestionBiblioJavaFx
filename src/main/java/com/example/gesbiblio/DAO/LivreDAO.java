package com.example.gesbiblio.DAO;

import com.example.gesbiblio.Model.Etudiant;
import com.example.gesbiblio.Model.Livre;

import javax.persistence.EntityManager;
import java.util.List;

public class LivreDAO {
    public void ajoutLivre(Livre l, EntityManager em){
        em.persist(l);
    }

    public List<Livre> listerLivre(EntityManager em){
        return em.createQuery("from Livre",Livre.class).getResultList();

    }

}
