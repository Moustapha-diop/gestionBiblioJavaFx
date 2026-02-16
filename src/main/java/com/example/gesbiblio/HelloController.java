package com.example.gesbiblio;

import com.example.gesbiblio.Utilitaire.Navigation;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;

public class HelloController {
    @FXML
    private Label welcomeText;

    @FXML
    private StackPane stackPane;
    @FXML
    protected void onHelloButtonClick() {

        welcomeText.setText("Welcome to JavaFX Application!");

    }

    @FXML
    protected void afficheEtudiant(){
        Navigation.loadView("etudiants/listeEt.fxml",stackPane);
    }

    @FXML
    protected void afficheLivre(){
        Navigation.loadView("livres/listeLi.fxml",stackPane);
    }
    @FXML
    protected void afficheEmprunt(){
        Navigation.loadView("emprunt/listeEm.fxml",stackPane);
    }



}