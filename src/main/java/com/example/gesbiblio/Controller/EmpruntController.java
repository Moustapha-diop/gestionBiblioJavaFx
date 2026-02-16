package com.example.gesbiblio.Controller;

import com.example.gesbiblio.DAO.EmpruntDAO;
import com.example.gesbiblio.DAO.EtudiantDAO;
import com.example.gesbiblio.DAO.LivreDAO;
import com.example.gesbiblio.Model.Emprunt;
import com.example.gesbiblio.Model.Etudiant;
import com.example.gesbiblio.Model.Livre;
import com.example.gesbiblio.service.EmpruntService;
import com.example.gesbiblio.service.EtudiantService;
import com.example.gesbiblio.service.LivreService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class EmpruntController {
    @FXML
    private ComboBox<Livre> livre;
    @FXML
    private ComboBox<Etudiant> etudiant;
    @FXML
    private DatePicker dateRetour;
    @FXML
    private TableColumn<Emprunt,Integer> colId;

    @FXML
    private TableColumn<Emprunt,Livre> colLivre;

    @FXML
    private TableColumn<Emprunt,Etudiant> colEtudiant;

    @FXML
    private TableColumn<Emprunt,DatePicker> colDebut;

    @FXML
    private TableColumn<Emprunt,DatePicker> colRetour;
    @FXML
    private TableView<Emprunt> tableEmprunts;

    @FXML
    private ObservableList<Emprunt> emprunts;
    @FXML
    private final EmpruntService empruntService = new EmpruntService(new EmpruntDAO());
    @FXML
    private final LivreService livreService = new LivreService(new LivreDAO());
    @FXML
    private final EtudiantService etudiantService = new EtudiantService(new EtudiantDAO());



    @FXML
    protected void addEmprunt(){
        Livre livreSelectionne = livre.getValue();
        Etudiant etudiantSelectionne = etudiant.getValue();
        LocalDate dateSelectionnee = dateRetour.getValue();
        if (livreSelectionne == null || etudiantSelectionne == null || dateRetour.getValue() == null) {
            System.out.println("Veuillez remplir tous les champs");
            return;
        }
        if (empruntService.verifierSiLivreEmprunte(livreSelectionne)) {
            afficherAlerte("Erreur","Ce livre est déjà en cours d'emprunt !");
            return;
        }

        if (dateSelectionnee == null) {
            afficherAlerte("Erreur", "La date de retour est obligatoire.");
            return;
        }

        if (dateSelectionnee.isBefore(LocalDate.now())) {
            afficherAlerte("Date Invalide", "La date de retour ne peut pas être dans le passé.");
            return;
        }
        Emprunt e = new Emprunt();
        e.setLivre(livreSelectionne);
        e.setEtudiant(etudiantSelectionne);
        e.setDateEmprunt(LocalDate.now());
        e.setDateRetourPrevue(dateRetour.getValue());
        empruntService.ajout(e);
        empruntService.genererFicheEmprunt(e);
        chargerTableau();
        viderChamps();

    }
@FXML
    private void afficherAlerte(String titre, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(titre);
        alert.setContentText(message);
        alert.showAndWait();
    }




    @FXML
    private void initialize(){
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colLivre.setCellValueFactory(new PropertyValueFactory<>("livre"));
        colEtudiant.setCellValueFactory(new PropertyValueFactory<>("etudiant"));
        colDebut.setCellValueFactory(new PropertyValueFactory<>("dateEmprunt"));
        colRetour.setCellValueFactory(new PropertyValueFactory<>("dateRetourPrevue"));

        // 2. Charger les listes pour les ComboBox (Appel aux autres services)
        livre.setItems(FXCollections.observableArrayList(livreService.lister()));
        etudiant.setItems(FXCollections.observableArrayList(etudiantService.lister()));

        chargerTableau();

    }




    @FXML
    private void chargerTableau() {
        emprunts = FXCollections.observableArrayList(empruntService.lister());
        tableEmprunts.setItems(emprunts);
    }
    @FXML
    private void viderChamps() {
        livre.getSelectionModel().clearSelection();
        etudiant.getSelectionModel().clearSelection();
        dateRetour.setValue(null);
    }


}
