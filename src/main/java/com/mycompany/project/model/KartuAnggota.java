/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.project.model;

/**
 *
 * @author TOSHIBA
 */
public class KartuAnggota {

    private String nomorKartu;
    private String tanggalBerlaku;

    public KartuAnggota(String nomorKartu, String tanggalBerlaku) {
        this.nomorKartu = nomorKartu;
        this.tanggalBerlaku = tanggalBerlaku;
    }

    public void tampilkanKartu() {
        System.out.println("Nomor Kartu     : " + nomorKartu);
        System.out.println("Tanggal Berlaku : " + tanggalBerlaku);
    }
}
