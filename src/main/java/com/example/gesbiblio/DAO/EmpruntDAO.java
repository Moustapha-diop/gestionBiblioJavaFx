package com.example.gesbiblio.DAO;

import com.example.gesbiblio.Model.Emprunt;
import com.example.gesbiblio.Model.Livre;

import javax.persistence.EntityManager;
import java.util.List;

public class EmpruntDAO {
    public void ajoutEmprunt(Emprunt l, EntityManager em){
        em.persist(l);
    }

    public List<Emprunt> listerEmprunt(EntityManager em){
        return em.createQuery("from Emprunt",Emprunt.class).getResultList();

    }
}
