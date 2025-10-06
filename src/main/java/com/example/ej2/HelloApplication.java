package com.example.ej2;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;



public class HelloApplication extends Application {


    private TextArea txtCodigo;
    private Button btnComprobar;
    private Label lblResultado;
    private Label lblParentesis;
    private Label lblLlaves;
    private Label lblCorchetes;


    private Pila pila = new Pila();

    @Override
    public void start(Stage primaryStage) {


        txtCodigo = new TextArea();
        txtCodigo.setPromptText("Introduce el código a verificar...");
        txtCodigo.setPrefHeight(200);

        btnComprobar = new Button("Comprobar Balance");
        btnComprobar.setMaxWidth(Double.MAX_VALUE);

        lblResultado = new Label("Estado: En espera");
        lblParentesis = new Label("Paréntesis de apertura: 0");
        lblLlaves = new Label("Llaves de apertura: 0");
        lblCorchetes = new Label("Corchetes de apertura: 0");

        btnComprobar.setOnAction(e -> {
            comprobarBalance();
        });

        VBox contadoresVBox = new VBox(5, lblParentesis, lblLlaves, lblCorchetes);
        contadoresVBox.setPadding(new Insets(10, 0, 0, 0));


        VBox principal = new VBox(10);
        principal.setPadding(new Insets(15));
        principal.setAlignment(Pos.TOP_CENTER);

        principal.getChildren().addAll(
                new Label("Editor de Código"),
                txtCodigo,
                btnComprobar,
                lblResultado,
                contadoresVBox
        );


        Scene scene = new Scene(principal, 500, 450);
        primaryStage.setTitle("Verificador de Código (JavaFX)");
        primaryStage.setScene(scene);
        primaryStage.show();
    }


    private void comprobarBalance() {
        try {
            String codigo = txtCodigo.getText();
            boolean balanceado = pila.balanceada(codigo);


            if (balanceado) {
                lblResultado.setText(" Código balanceado");
            } else {
                lblResultado.setText(" Código no balanceado");
            }


            lblParentesis.setText("Paréntesis de apertura: " + pila.getParentesis());
            lblLlaves.setText("Llaves de apertura: " + pila.getLlaves());
            lblCorchetes.setText("Corchetes de apertura: " + pila.getCorchetes());

        } catch (Exception ex) {
            lblResultado.setText("Error: " + ex.getMessage());
        }
    }


    public static void main(String[] args) {
        launch(args);
    }
}
