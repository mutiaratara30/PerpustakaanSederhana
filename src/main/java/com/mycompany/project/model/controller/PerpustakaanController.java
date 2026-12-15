package com.mycompany.project.controller;

import com.mycompany.project.model.*;
import com.mycompany.project.view.PerpustakaanView;
import javafx.scene.control.Alert;

public class PerpustakaanController {
    private final PerpustakaanView view;
    private final Perpustakaan perpustakaan;
    private final Anggota anggota;
    private final BukuDigital bukuDigital;

    public PerpustakaanController(PerpustakaanView view) {
        this.view = view;
        this.perpustakaan = new Perpustakaan("Perpustakaan Sederhana");
        this.anggota = new Anggota("Mutiara", "2507071001");

        Buku buku1 = new Buku("Bumi", "Tere Liye", 2014);
        this.bukuDigital = new BukuDigital("Bumi Digital", "Tere Liye", 2014, "PDF", 2.5);
        perpustakaan.tambahBuku(buku1);
        perpustakaan.tambahBuku(bukuDigital);
    }

    public void initialize() {
        view.getTambahButton().setOnAction(e -> tambahBuku());
        view.getResetButton().setOnAction(e -> resetForm());
        view.getTampilButton().setOnAction(e -> tampilkanBuku());
        view.getAnggotaButton().setOnAction(e -> tampilkanAnggota());
        view.getPinjamButton().setOnAction(e -> pinjamBuku());
        view.getKembaliButton().setOnAction(e -> kembalikanBuku());
        view.getClearButton().setOnAction(e -> {
            view.getOutputArea().clear();
            view.getStatusLabel().setText("Output berhasil dibersihkan.");
        });
        tampilkanBuku();
    }

    private void tambahBuku() {
        String judul = view.getJudulField().getText().trim();
        String penulis = view.getPenulisField().getText().trim();
        String tahunText = view.getTahunField().getText().trim();

        if (judul.isEmpty() || penulis.isEmpty() || tahunText.isEmpty()) {
            tampilkanAlert(Alert.AlertType.WARNING, "Validasi Form",
                    "Judul, penulis, dan tahun terbit wajib diisi.");
            return;
        }

        int tahun;
        try {
            tahun = Integer.parseInt(tahunText);
        } catch (NumberFormatException ex) {
            tampilkanAlert(Alert.AlertType.ERROR, "Input Tidak Valid",
                    "Tahun terbit harus berupa angka.");
            return;
        }

        if (tahun < 0 || tahun > 2026) {
            tampilkanAlert(Alert.AlertType.WARNING, "Validasi Tahun",
                    "Tahun terbit harus berada di antara 0 dan 2026.");
            return;
        }

        Buku bukuBaru;
        if ("Buku Digital".equals(view.getKategoriBox().getValue())) {
            bukuBaru = new BukuDigital(judul, penulis, tahun, "PDF", 2.5);
        } else {
            bukuBaru = new Buku(judul, penulis, tahun);
        }
        perpustakaan.tambahBuku(bukuBaru);
        view.getOutputArea().appendText("Buku berhasil ditambahkan: " + judul + "\n");
        view.getStatusLabel().setText("Data buku berhasil disimpan.");
        resetForm();
        tampilkanAlert(Alert.AlertType.INFORMATION, "Berhasil",
                "Data buku berhasil ditambahkan.");
    }

    private void resetForm() {
        view.getJudulField().clear();
        view.getPenulisField().clear();
        view.getTahunField().clear();
        view.getKategoriBox().setValue("Buku Fisik");
        view.getStatusLabel().setText("Form berhasil direset.");
    }

    private void tampilkanBuku() {
        StringBuilder hasil = new StringBuilder("DAFTAR BUKU PERPUSTAKAAN\n");
        hasil.append("Nama: Perpustakaan Sederhana\n\n");
        for (Buku buku : perpustakaan.getDaftarBuku()) {
            hasil.append("Judul        : ").append(buku.getJudul()).append("\n");
            hasil.append("Penulis      : ").append(buku.getPenulis()).append("\n");
            hasil.append("Tahun Terbit : ").append(buku.getTahunTerbit()).append("\n");
            if (buku instanceof BukuDigital) {
                BukuDigital digital = (BukuDigital) buku;
                hasil.append("Format File  : ").append(digital.getFormatFile()).append("\n");
                hasil.append("Ukuran File  : ").append(digital.getUkuranFile()).append(" MB\n");
            }
            hasil.append("------------------------------\n");
        }
        view.getOutputArea().setText(hasil.toString());
        view.getStatusLabel().setText("Daftar buku ditampilkan.");
    }

    private void tampilkanAnggota() {
        view.getOutputArea().setText(
                "DATA ANGGOTA\n"
                + "Nama Anggota  : " + anggota.getNama() + "\n"
                + "Nomor Anggota : " + anggota.getNomorAnggota() + "\n"
                + "Nomor Kartu   : KTM-" + anggota.getNomorAnggota() + "\n"
                + "Tanggal Berlaku: 31 Desember 2027\n"
        );
        view.getStatusLabel().setText("Data anggota ditampilkan.");
    }

    private void pinjamBuku() {
        try {
            bukuDigital.pinjam();
            view.getOutputArea().appendText("\nBuku digital berhasil dipinjam.\n");
            view.getStatusLabel().setText("Peminjaman berhasil.");
        } catch (PeminjamanTidakValidException ex) {
            view.getOutputArea().appendText("\nPeminjaman gagal: " + ex.getMessage() + "\n");
            tampilkanAlert(Alert.AlertType.WARNING, "Peminjaman Gagal", ex.getMessage());
        }
    }

    private void kembalikanBuku() {
        bukuDigital.kembalikan();
        view.getOutputArea().appendText("\nBuku digital berhasil dikembalikan.\n");
        view.getStatusLabel().setText("Pengembalian berhasil.");
    }

    private void tampilkanAlert(Alert.AlertType tipe, String judul, String pesan) {
        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }
}
