package com.example.gesbiblio.service;

import com.example.gesbiblio.DAO.EmpruntDAO;
import com.example.gesbiblio.Model.Emprunt;
import com.example.gesbiblio.Model.Livre;
import com.example.gesbiblio.config.FactoryJPA;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;
import com.lowagie.text.Document;
import javax.persistence.EntityManager;

import java.io.FileOutputStream;
import java.time.LocalDate;
import java.util.List;

import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;
import java.io.File;

public class EmpruntService {
    private final EmpruntDAO dao;
    public EmpruntService(EmpruntDAO dao) {this.dao = dao;}
    public void ajout(Emprunt l){
        EntityManager em = FactoryJPA.getManager();
        em.getTransaction().begin();
        dao.ajoutEmprunt(l,em);
        em.getTransaction().commit();
    }

    public List<Emprunt> lister(){
        EntityManager em = FactoryJPA.getManager();
        return dao.listerEmprunt(em);
    }

    public boolean verifierSiLivreEmprunte(Livre livre) {
        EntityManager em = FactoryJPA.getManager();
        try {
            Long count = em.createQuery(
                            "SELECT COUNT(e) FROM Emprunt e WHERE e.livre = :l", Long.class)
                    .setParameter("l", livre)
                    .getSingleResult();

            return count > 0;
        } finally {
            em.close();
        }
    }



    public void genererFicheEmprunt(Emprunt emprunt) {
        Document document = new Document();
        try {

            String fileName = "Emprunts/Fiche_Emprunt_" + emprunt.getEtudiant().getMatricule() + ".pdf";
            PdfWriter.getInstance(document, new FileOutputStream(fileName));
            document.open();

            document.add(new Paragraph("BIBLIOTHEQUE - FICHE D'EMPRUNT",
                    FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18)));
            document.add(new Paragraph("Date de génération : " + LocalDate.now()));
            document.add(new Paragraph("---------------------------------------"));

            document.add(new Paragraph("ETUDIANT :"));
            document.add(new Paragraph("Nom : " + emprunt.getEtudiant().getNom() + " " + emprunt.getEtudiant().getPrenom()));
            document.add(new Paragraph("Matricule : " + emprunt.getEtudiant().getMatricule()));
            document.add(new Paragraph("\n"));
            document.add(new Paragraph("LIVRE EMPRUNTÉ :"));
            document.add(new Paragraph("Titre : " + emprunt.getLivre().getTitre()));
            document.add(new Paragraph("ISBN : " + emprunt.getLivre().getIbn()));

            document.add(new Paragraph("\n"));
            document.add(new Paragraph("Détails de l'emprunt :"));
            document.add(new Paragraph("Date de sortie : " + emprunt.getDateEmprunt()));
            document.add(new Paragraph("Date de retour prévue : " + emprunt.getDateRetourPrevue()));

            document.close();
            System.out.println("PDF généré avec succès : " + fileName);
            envoyerEmailAvecPDF(emprunt,fileName);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void envoyerEmailAvecPDF(Emprunt emprunt, String cheminPDF) {

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        String monEmail = "moistaphadiop57@gmail.com";
        String monMotDePasse = "wjrw tcer beey wrpz";

        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(monEmail, monMotDePasse);
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(monEmail));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(emprunt.getEtudiant().getEmail()));
            message.setSubject("Confirmation d'emprunt - " + emprunt.getLivre().getTitre());

            MimeBodyPart textPart = new MimeBodyPart();
            textPart.setText("Bonjour " + emprunt.getEtudiant().getNom() + " "+emprunt.getEtudiant().getPrenom()+",\n\n" +
                    "Vous venez d'emprunter le livre : " + emprunt.getLivre().getTitre() + ".\n" +
                    "Merci de le rendre avant le : " + emprunt.getDateRetourPrevue() + ".\n\n" +
                    "Cordialement, la Bibliothèque.");

            MimeBodyPart attachmentPart = new MimeBodyPart();
            attachmentPart.attachFile(new File(cheminPDF));

            Multipart multipart = new MimeMultipart();
            multipart.addBodyPart(textPart);
            multipart.addBodyPart(attachmentPart);

            message.setContent(multipart);

            Transport.send(message);
            System.out.println("E-mail envoyé avec succès à " + emprunt.getEtudiant().getEmail());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}
