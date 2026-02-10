package com.senai.sistemavendas.controller;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.layout.BorderPane;
import java.io.IOException;
import java.net.URL;

public class MainController {

    @FXML
    private BorderPane root; // O ID no FXML deve ser "root"

    @FXML
    public void initialize() {
        // Carrega a home automaticamente ao abrir o sistema
        Platform.runLater(this::abrirHome);
    }

    @FXML
    public void abrirHome() {
        carregarTela("Tela_inicial.fxml");
    }

    @FXML
    public void abrirClientes() {
        carregarTela("Cadastrar_clientes.fxml");
    }

    @FXML
    public void abrirVendas() {
        carregarTela("Cadastrar_vendas.fxml");
    }

    @FXML
    public void abrirAjuda() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Sobre o Sistema");
        alert.setHeaderText("Sistema de Vendas v1.0");
        alert.setContentText("Desenvolvedor: Davi Souza Carmo\nAno: 2026");
        alert.showAndWait();
    }

    @FXML
    public void fecharPrograma() {
        Platform.exit();
    }

    private void carregarTela(String fxml) {
        try {
            // Ajuste o caminho conforme sua estrutura de pastas em resources
            URL resource = getClass().getResource("/com/senai/sistemavendas/fxml/" + fxml);

            if (resource == null) {
                throw new IOException("Arquivo FXML não encontrado: " + fxml);
            }

            Parent view = FXMLLoader.load(resource);
            root.setCenter(view); // Coloca a nova tela no meio do BorderPane

        } catch (IOException e) {
            System.err.println("Erro ao carregar a tela: " + fxml);
            e.printStackTrace();
        }
    }
}