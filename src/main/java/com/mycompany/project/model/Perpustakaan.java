/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.project.model;

/**
 *
 * @author TOSHIBA
 */
import java.util.ArrayList;
import java.util.List;

public class Perpustakaan {

    private String namaPerpustakaan;
    private List<Buku> daftarBuku;

    public Perpustakaan(String namaPerpustakaan) {
        this.namaPerpustakaan = namaPerpustakaan;
        this.daftarBuku = new ArrayList<>();
    }

    public void tambahBuku(Buku buku) {
        daftarBuku.add(buku);
    }

    public List<Buku> getDaftarBuku() {
        return daftarBuku;
    }

    public void tampilkanDaftarBuku() {

        System.out.println("=== DAFTAR BUKU PERPUSTAKAAN ===");
        System.out.println("Nama Perpustakaan : " + namaPerpustakaan);

        for (Buku buku : daftarBuku) {
            buku.tampilkanInfo();
            System.out.println();
        }
    }
}

