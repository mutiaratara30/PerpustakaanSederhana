package com.mycompany.project.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class PerpustakaanView {
    private final BorderPane root = new BorderPane();
    private final TextField judulField = new TextField();
    private final TextField penulisField = new TextField();
    private final TextField tahunField = new TextField();
    private final ComboBox<String> kategoriBox = new ComboBox<>();
    private final TextArea outputArea = new TextArea();
    private final Label statusLabel = new Label("Selamat datang di Sistem Perpustakaan Sederhana");

    private final Button tambahButton = new Button("Tambah Buku");
    private final Button resetButton = new Button("Reset Form");
    private final Button tampilButton = new Button("Tampilkan Buku");
    private final Button anggotaButton = new Button("Data Anggota");
    private final Button pinjamButton = new Button("Pinjam Buku Digital");
    private final Button kembaliButton = new Button("Kembalikan Buku");
    private final Button clearButton = new Button("Hapus Output");

    public PerpustakaanView() {
        root.setStyle("-fx-background-color: #F4F7FA;");

        Label title = new Label("SISTEM PERPUSTAKAAN SEDERHANA");
        title.setStyle("-fx-font-size: 23px; -fx-font-weight: bold; -fx-text-fill: white;");
        Label subtitle = new Label("Pengelolaan data buku dan anggota perpustakaan");
        subtitle.setStyle("-fx-font-size: 13px; -fx-text-fill: #DCE8F0;");

        VBox header = new VBox(7, title, subtitle);
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(25, 30, 25, 30));
        header.setStyle("-fx-background-color: #142B45;");
        root.setTop(header);

        Label formTitle = sectionTitle("FORM TAMBAH BUKU");
        judulField.setPromptText("Masukkan judul buku");
        penulisField.setPromptText("Masukkan nama penulis");
        tahunField.setPromptText("Contoh: 2024");
        kategoriBox.getItems().addAll("Buku Fisik", "Buku Digital");
        kategoriBox.setValue("Buku Fisik");

        GridPane form = new GridPane();
        form.setHgap(12);
        form.setVgap(12);
        form.add(new Label("Judul Buku"), 0, 0);
        form.add(judulField, 1, 0);
        form.add(new Label("Penulis"), 0, 1);
        form.add(penulisField, 1, 1);
        form.add(new Label("Tahun Terbit"), 0, 2);
        form.add(tahunField, 1, 2);
        form.add(new Label("Kategori"), 0, 3);
        form.add(kategoriBox, 1, 3);
        ColumnConstraints left = new ColumnConstraints();
        left.setMinWidth(105);
        ColumnConstraints right = new ColumnConstraints();
        right.setHgrow(Priority.ALWAYS);
        form.getColumnConstraints().addAll(left, right);

        styleInput(judulField);
        styleInput(penulisField);
        styleInput(tahunField);
        kategoriBox.setMaxWidth(Double.MAX_VALUE);

        stylePrimary(tambahButton);
        styleSecondary(resetButton);
        HBox formButtons = new HBox(10, tambahButton, resetButton);
        formButtons.setAlignment(Pos.CENTER_RIGHT);

        VBox formCard = new VBox(16, formTitle, form, formButtons);
        formCard.setPadding(new Insets(20));
        formCard.setStyle(cardStyle());

        Label actionTitle = sectionTitle("MENU AKTIVITAS");
        styleSecondary(tampilButton);
        styleSecondary(anggotaButton);
        styleSecondary(pinjamButton);
        styleSecondary(kembaliButton);
        styleSecondary(clearButton);
        FlowPane actions = new FlowPane(10, 10, tampilButton, anggotaButton, pinjamButton, kembaliButton, clearButton);
        VBox actionCard = new VBox(15, actionTitle, actions);
        actionCard.setPadding(new Insets(20));
        actionCard.setStyle(cardStyle());

        Label outputTitle = sectionTitle("HASIL AKTIVITAS");
        outputArea.setEditable(false);
        outputArea.setWrapText(true);
        outputArea.setPromptText("Informasi dan hasil aktivitas akan muncul di sini...");
        outputArea.setPrefRowCount(9);
        outputArea.setStyle("-fx-control-inner-background: white; -fx-font-family: 'Consolas'; -fx-font-size: 13px;");

        statusLabel.setStyle("-fx-text-fill: #167D83; -fx-font-weight: bold;");
        VBox outputCard = new VBox(12, outputTitle, outputArea, statusLabel);
        outputCard.setPadding(new Insets(20));
        outputCard.setStyle(cardStyle());

        VBox content = new VBox(16, formCard, actionCard, outputCard);
        content.setPadding(new Insets(22, 30, 25, 30));
        ScrollPane scroll = new ScrollPane(content);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background: #F4F7FA; -fx-background-color: #F4F7FA;");
        root.setCenter(scroll);
    }

    private Label sectionTitle(String text) {
        Label label = new Label(text);
        label.setStyle("-fx-font-size: 15px; -fx-font-weight: bold; -fx-text-fill: #142B45;");
        return label;
    }

    private String cardStyle() {
        return "-fx-background-color: white; -fx-background-radius: 10; "
             + "-fx-border-color: #DCE5EC; -fx-border-radius: 10;";
    }

    private void styleInput(TextField field) {
        field.setMaxWidth(Double.MAX_VALUE);
        field.setStyle("-fx-background-radius: 6; -fx-border-radius: 6; -fx-border-color: #C8D5DF;");
    }

    private void stylePrimary(Button button) {
        button.setStyle("-fx-background-color: #167D83; -fx-text-fill: white; "
                + "-fx-font-weight: bold; -fx-background-radius: 6; -fx-padding: 9 16 9 16;");
    }

    private void styleSecondary(Button button) {
        button.setStyle("-fx-background-color: #E5EEF3; -fx-text-fill: #142B45; "
                + "-fx-font-weight: bold; -fx-background-radius: 6; -fx-padding: 9 14 9 14;");
    }

    public Parent getRoot() { return root; }
    public TextField getJudulField() { return judulField; }
    public TextField getPenulisField() { return penulisField; }
    public TextField getTahunField() { return tahunField; }
    public ComboBox<String> getKategoriBox() { return kategoriBox; }
    public TextArea getOutputArea() { return outputArea; }
    public Label getStatusLabel() { return statusLabel; }
    public Button getTambahButton() { return tambahButton; }
    public Button getResetButton() { return resetButton; }
    public Button getTampilButton() { return tampilButton; }
    public Button getAnggotaButton() { return anggotaButton; }
    public Button getPinjamButton() { return pinjamButton; }
    public Button getKembaliButton() { return kembaliButton; }
    public Button getClearButton() { return clearButton; }
}
