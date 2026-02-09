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
    private BorderPane root;

    @FXML
    public void initialize() {
        // Tenta carregar a home ao iniciar. Se o arquivo não existir, não travará o menu.
        abrirHome();
    }

    @FXML
    public void abrirHome() {
        carregarTela("Home.fxml");
    }

    @FXML
    public void abrirClientes() {
        carregarTela("Cadastrar_clientes.fxml");
    }

    @FXML
    public void abrirVendas() {
        carregarTela("Nova_venda.fxml");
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
            URL resource = getClass().getResource("fxml/" + fxml);

            if (resource == null) {
                System.err.println("Arquivo não encontrado: fxml/" + fxml);
                return;
            }

            Parent view = FXMLLoader.load(resource);
            root.setCenter(view);

        } catch (IOException e) {
            System.err.println("Erro ao carregar a tela: " + fxml);
            e.printStackTrace();
        }
    }
}