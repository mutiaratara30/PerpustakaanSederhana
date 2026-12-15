/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.project.model;

/**
 *
 * @author TOSHIBA
 */
public class Petugas {

    private String namaPetugas;

    public Petugas(String namaPetugas) {
        this.namaPetugas = namaPetugas;
    }

    public void layaniAnggota(Anggota anggota) {

        System.out.println(
            namaPetugas + " sedang melayani anggota "
            + anggota.getNama()
        );
    }
}

