package com.example.gesbiblio.Controller;

import com.example.gesbiblio.DAO.EtudiantDAO;
import com.example.gesbiblio.DAO.LivreDAO;
import com.example.gesbiblio.Model.Etudiant;
import com.example.gesbiblio.Model.Livre;
import com.example.gesbiblio.service.EtudiantService;
import com.example.gesbiblio.service.LivreService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class LivreController {
    @FXML
    private TextField isbn;
    @FXML
    private TextField titre;
    @FXML
    private TextField auteur;
    @FXML
    private TableColumn<Livre,Integer> colId;

    @FXML
    private TableColumn<Livre,String> colIsbn;

    @FXML
    private TableColumn<Livre,String> colTitre;

    @FXML
    private TableColumn<Livre,String> colAuteur;


    @FXML
    private TableView<Livre> tableLivres;

    @FXML
    private ObservableList<Livre> livres;
    @FXML
    private final LivreService livreService = new LivreService(new LivreDAO());


    @FXML
    protected void addLivre(){
        Livre e = new Livre();
        e.setIbn(isbn.getText());
        e.setTitre(titre.getText());
        e.setAuteur(auteur.getText());
        livreService.ajout(e);
        chargerTableau();
        viderChamps();
    }



    @FXML
    protected void chargerDonneesSelectionnees() {
        Livre e = tableLivres.getSelectionModel().getSelectedItem();
        if (e != null) {
            isbn.setText(e.getIbn());
            titre.setText(e.getTitre());
            auteur.setText(e.getAuteur());
        }
    }
    @FXML
    private void initialize(){
        //Ajout des données
        if(colId== null)
            return;

        //lier les collones
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colIsbn.setCellValueFactory(new PropertyValueFactory<>("ibn"));
        colAuteur.setCellValueFactory(new PropertyValueFactory<>("auteur"));
        colTitre.setCellValueFactory(new PropertyValueFactory<>("titre"));
        chargerTableau();

    }

    @FXML
    private void viderChamps() {
        isbn.setText("");
        titre.setText("");
        auteur.setText("");
    }

    @FXML
    private void chargerTableau() {
       livres = FXCollections.observableArrayList(livreService.lister());
        tableLivres.setItems(livres);
    }




}
