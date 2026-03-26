package com.example.ventanas;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.io.IOException;

public class HelloController {

    @FXML
    private TextField text1;

    @FXML
    private Label fallo;


    @FXML
    private TextField text2;

    public void abrirVentana(ActionEvent event) {
        String usuario = text1.getText();
        String password = text2.getText();

        if (usuario.equals("admin") && password.equals("admin123")) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("SegundaVista.fxml"));
                Parent root = loader.load();

                Stage stage = new Stage();
                stage.setTitle("Segunda ventana");
                stage.setScene(new Scene(root));
                stage.show();

            } catch (IOException e) {
                e.printStackTrace();
                fallo.setText("te has equivocado");
            }
        } else {

        }
    }
}
