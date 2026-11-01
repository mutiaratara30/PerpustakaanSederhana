/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.project;

/**
 *
 * @author TOSHIBA
 */
public class PerpustakaanSederhana {

    public static void main(String[] args) {

        Buku buku1 = new Buku(
            "Bumi", "Tere Liye", 2014
        );

        BukuDigital bukuDigital1 = new BukuDigital(
            "Bumi Digital", "Tere Liye",
            2014, "PDF", 2.5
        );

        // Menguji aggregation
        System.out.println("=== AGGREGATION ===");

        Perpustakaan perpustakaan =
            new Perpustakaan("Perpustakaan Sederhana");

        perpustakaan.tambahBuku(buku1);
        perpustakaan.tambahBuku(bukuDigital1);

        perpustakaan.tampilkanDaftarBuku();

        System.out.println("=== COMPOSITION ===");

        Anggota anggota1 = new Anggota(
            "Mutiara", "2507071001"
        );

        anggota1.tampilkanDataAnggota();

        System.out.println("\n=== ASSOCIATION ===");

        Petugas petugas1 = new Petugas("Andi");
        petugas1.layaniAnggota(anggota1);

        System.out.println("\n=== EXCEPTION HANDLING ===");

        try {

            System.out.println("Peminjaman pertama:");
            bukuDigital1.pinjam();

            System.out.println("\nPeminjaman kedua:");
            bukuDigital1.pinjam();

        } catch (PeminjamanTidakValidException e) {

            System.out.println("Terjadi Exception: " + e.getMessage());

        } finally {

            System.out.println(
                "Proses peminjaman selesai."
            );
        }

        System.out.println("\n=== PENGEMBALIAN BUKU ===");

        bukuDigital1.kembalikan();

        System.out.println("\nProgram selesai.");
    }
}
