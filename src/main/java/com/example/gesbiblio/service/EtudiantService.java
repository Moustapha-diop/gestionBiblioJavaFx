package com.example.gesbiblio.service;

import com.example.gesbiblio.DAO.EtudiantDAO;
import com.example.gesbiblio.Model.Etudiant;
import com.example.gesbiblio.config.FactoryJPA;

import javax.persistence.EntityManager;
import java.util.List;

public class EtudiantService {
    private final EtudiantDAO dao;
    public EtudiantService(EtudiantDAO dao) {this.dao = dao;}
    public void ajout(Etudiant et){
        EntityManager em = FactoryJPA.getManager();
        em.getTransaction().begin();
        dao.ajoutEtudiant(et,em);
        em.getTransaction().commit();
    }

    public List<Etudiant> lister(){
        EntityManager em = FactoryJPA.getManager();
        return dao.listerEtudiant(em);
    }

    public void modifier(Etudiant et){
        EntityManager em = FactoryJPA.getManager();
        em.getTransaction().begin();
        dao.modifierEtudiant(et,em);
        em.getTransaction().commit();
    }

    public void supprimer(Etudiant et){
        EntityManager em = FactoryJPA.getManager();
        em.getTransaction().begin();
        dao.supprimerEtudiant(et,em);
        em.getTransaction().commit();
    }
}
