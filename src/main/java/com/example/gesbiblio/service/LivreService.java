package com.example.gesbiblio.service;

import com.example.gesbiblio.DAO.LivreDAO;
import com.example.gesbiblio.Model.Etudiant;
import com.example.gesbiblio.Model.Livre;
import com.example.gesbiblio.config.FactoryJPA;

import javax.persistence.EntityManager;
import java.util.List;

public class LivreService {
    private final LivreDAO dao;
    public LivreService(LivreDAO dao) {this.dao = dao;}
    public void ajout(Livre l){
        EntityManager em = FactoryJPA.getManager();
        em.getTransaction().begin();
        dao.ajoutLivre(l,em);
        em.getTransaction().commit();
    }

    public List<Livre> lister(){
        EntityManager em = FactoryJPA.getManager();
        return dao.listerLivre(em);
    }


}
