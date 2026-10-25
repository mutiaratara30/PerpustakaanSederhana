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

        // Membuat objek buku
        Buku buku1 = new Buku(
                "Bumi", "Tere Liye", 2014
        );

        // Membuat objek buku digital
        BukuDigital bukuDigital1 = new BukuDigital(
                "Bumi Digital", "Tere Liye", 2014,
                "PDF", 2.5
        );

        // Menguji method overloading
        System.out.println("=== UJI OVERLOADING ===");
        buku1.tampilkanInfo("Novel");

        // Menguji upcasting dan polymorphism
        System.out.println("\n=== UJI POLYMORPHISM ===");

        BahanBacaan[] daftarBacaan = {
            buku1,
            bukuDigital1
        };

        for (BahanBacaan bacaan : daftarBacaan) {
            bacaan.tampilkanInfo();
            System.out.println();
        }

        // Menguji interface Peminjaman
        System.out.println("=== UJI INTERFACE ===");
        bukuDigital1.pinjam();
        bukuDigital1.kembalikan();
    }
}
