
package com.mycompany.project;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {

    private Perpustakaan perpustakaan;
    private Anggota anggota;
    private BukuDigital bukuDigital;
    private TextArea outputArea;

    @Override
    public void start(Stage stage) {

        perpustakaan = new Perpustakaan("Perpustakaan Sederhana");
        anggota = new Anggota("Mutiara", "2507071001");

        Buku buku1 = new Buku("Bumi", "Tere Liye", 2014);

        bukuDigital = new BukuDigital(
                "Bumi Digital", "Tere Liye", 2014, "PDF", 2.5
        );

        perpustakaan.tambahBuku(buku1);
        perpustakaan.tambahBuku(bukuDigital);

        Label judul = new Label("SISTEM PERPUSTAKAAN SEDERHANA");
        judul.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        GridPane grid = new GridPane();
        grid.setHgap(15);
        grid.setVgap(10);
        grid.setPadding(new Insets(15));

        grid.add(new Label("Nama Anggota:"), 0, 0);
        grid.add(new Label("Mutiara"), 1, 0);

        grid.add(new Label("NPM:"), 0, 1);
        grid.add(new Label("2507071001"), 1, 1);

        outputArea = new TextArea();
        outputArea.setPromptText("Hasil akan ditampilkan di sini...");
        outputArea.setEditable(false);
        outputArea.setPrefHeight(200);

        Button btnBuku = new Button("Tampilkan Buku");
        Button btnAnggota = new Button("Data Anggota");
        Button btnPinjam = new Button("Pinjam Buku Digital");
        Button btnKembali = new Button("Kembalikan Buku");

        TextField inputJudul = new TextField();
        inputJudul.setPromptText("Masukkan judul buku");

        Button btnTambah = new Button("Tambah Buku");

        btnBuku.setOnAction(e -> {
            outputArea.clear();
            outputArea.appendText("DAFTAR BUKU\n");
            outputArea.appendText("Data buku ditampilkan di Output NetBeans.\n");

            perpustakaan.tampilkanDaftarBuku();
        });

        btnAnggota.setOnAction(e -> {
            outputArea.clear();
            outputArea.appendText("DATA ANGGOTA\n");
            outputArea.appendText("Nama: Mutiara\n");
            outputArea.appendText("NPM: 2507071001\n");

            anggota.tampilkanDataAnggota();
        });

        btnPinjam.setOnAction(e -> {
            try {
                bukuDigital.pinjam();
                outputArea.appendText(
                        "Buku digital berhasil dipinjam.\n"
                );
            } catch (PeminjamanTidakValidException ex) {
                outputArea.appendText(
                        "Peminjaman gagal: " + ex.getMessage() + "\n"
                );
            }
        });

        btnKembali.setOnAction(e -> {
            bukuDigital.kembalikan();
            outputArea.appendText(
                    "Buku digital berhasil dikembalikan.\n"
            );
        });

        btnTambah.setOnAction(e -> {
            String judulBuku = inputJudul.getText().trim();

            if (judulBuku.isEmpty()) {
                outputArea.appendText(
                        "Masukkan judul buku terlebih dahulu.\n"
                );
            } else {
                Buku bukuBaru = new Buku(
                        judulBuku, "Belum diketahui", 2026
                );

                perpustakaan.tambahBuku(bukuBaru);

                outputArea.appendText(
                        "Buku berhasil ditambahkan: "
                        + judulBuku + "\n"
                );

                inputJudul.clear();
            }
        });

        HBox tombol1 = new HBox(10, btnBuku, btnAnggota);
        tombol1.setAlignment(Pos.CENTER);

        HBox tombol2 = new HBox(10, btnPinjam, btnKembali);
        tombol2.setAlignment(Pos.CENTER);

        HBox inputBuku = new HBox(10, inputJudul, btnTambah);
        inputBuku.setAlignment(Pos.CENTER);

        VBox header = new VBox(judul);
        header.setAlignment(Pos.CENTER);
        header.setPadding(new Insets(20));

        VBox isi = new VBox(
                15,
                grid,
                tombol1,
                tombol2,
                inputBuku,
                new Label("HASIL AKTIVITAS:"),
                outputArea
        );

        isi.setPadding(new Insets(15));

        BorderPane root = new BorderPane();
        root.setTop(header);
        root.setCenter(isi);

        Scene scene = new Scene(root, 650, 550);

        stage.setTitle("Perpustakaan Sederhana");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
