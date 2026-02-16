package com.example.gesbiblio.Controller;

import com.example.gesbiblio.DAO.EtudiantDAO;
import com.example.gesbiblio.Model.Etudiant;
import com.example.gesbiblio.service.EtudiantService;
import javafx.collections.ObservableList;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;


public class EtudiantController {
    @FXML
    private TextField nom;
    @FXML
    private TextField prenom;
    @FXML
    private TextField email;
    @FXML
    private TextField matricule;
    @FXML
    private TableColumn<Etudiant,Integer> colId;

    @FXML
    private TableColumn<Etudiant,String> colNom;

    @FXML
    private TableColumn<Etudiant,String> colPrenom;

    @FXML
    private TableColumn<Etudiant,String> colEmail;

    @FXML
    private TableColumn<Etudiant,String> colMatricule;

    @FXML
    private TableView<Etudiant> tableEtudiants;

    @FXML
    private ObservableList<Etudiant> etudiants;
    @FXML
    private final EtudiantService etudiantService = new EtudiantService(new EtudiantDAO());


    @FXML
    protected void addEtudiant(){
        Etudiant e = new Etudiant();
        e.setPrenom(prenom.getText());
        e.setNom(nom.getText());
        e.setEmail(email.getText());
        e.setMatricule(matricule.getText());
        etudiantService.ajout(e);
        chargerTableau();
        viderChamps();
    }

    @FXML
    protected void modifierEtudiant(){
        Etudiant e = tableEtudiants.getSelectionModel().getSelectedItem();
        e.setPrenom(prenom.getText());
        e.setNom(nom.getText());
        e.setEmail(email.getText());
        e.setMatricule(matricule.getText());
        etudiantService.modifier(e);
        chargerTableau();
        viderChamps();
    }
@FXML
    protected void supprimerEtudiant(){
        Etudiant e = tableEtudiants.getSelectionModel().getSelectedItem();
        if(e!=null){
            etudiantService.supprimer(e);
            chargerTableau();
            viderChamps();
        }

    }


    @FXML
    protected void chargerDonneesSelectionnees() {
        Etudiant e = tableEtudiants.getSelectionModel().getSelectedItem();
        if (e != null) {
            prenom.setText(e.getPrenom());
            nom.setText(e.getNom());
            email.setText(e.getEmail());
            matricule.setText(e.getMatricule());
        }
    }
    @FXML
    private void initialize(){
        //Ajout des données
        if(colId== null)
            return;

        //lier les collones
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colPrenom.setCellValueFactory(new PropertyValueFactory<>("prenom"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colMatricule.setCellValueFactory(new PropertyValueFactory<>("matricule"));
        chargerTableau();

    }

    @FXML
    private void viderChamps() {
        nom.setText("");
        prenom.setText("");
        email.setText("");
        matricule.setText("");
    }

    @FXML
    private void chargerTableau() {
        etudiants = FXCollections.observableArrayList(etudiantService.lister());
        tableEtudiants.setItems(etudiants);
    }






}
