/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.project.model;

/**
 *
 * @author TOSHIBA
 */
public class Anggota {

    private String nama;
    private String nomorAnggota;
    private KartuAnggota kartu;

    public Anggota(String nama, String nomorAnggota) {

        this.nama = nama;
        this.nomorAnggota = nomorAnggota;

        this.kartu = new KartuAnggota(
            "KTM-" + nomorAnggota,
            "31 Desember 2027"
        );
    }

    public String getNama() {
        return nama;
    }

    public String getNomorAnggota() {
        return nomorAnggota;
    }

    public void tampilkanDataAnggota() {
        System.out.println("Nama Anggota    : " + nama);
        System.out.println("Nomor Anggota   : " + nomorAnggota);
        kartu.tampilkanKartu();
    }
}
