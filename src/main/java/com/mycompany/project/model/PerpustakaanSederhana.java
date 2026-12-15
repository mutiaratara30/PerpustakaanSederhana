
package com.mycompany.project.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.io.*;


public class PerpustakaanSederhana {

    public static void main(String[] args) {

        Buku buku1 = new Buku(
            "Bumi", "Tere Liye", 2014
        );

        BukuDigital bukuDigital1 = new BukuDigital(
            "Bumi Digital", "Tere Liye",
            2014, "PDF", 2.5
        );

        System.out.println("=== AGGREGATION ===");

        Perpustakaan perpustakaan =
            new Perpustakaan("Perpustakaan Sederhana");

        perpustakaan.tambahBuku(buku1);
        perpustakaan.tambahBuku(bukuDigital1);

        perpustakaan.tampilkanDaftarBuku();

        System.out.println("\n=== COMPOSITION ===");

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

            System.out.println(
                "Terjadi Exception: " + e.getMessage()
            );

        } finally {

            System.out.println(
                "Proses peminjaman selesai."
            );
        }

        System.out.println("\n=== PENGEMBALIAN BUKU ===");

        bukuDigital1.kembalikan();

        Buku buku2 = new Buku(
            "Laskar Pelangi", "Andrea Hirata", 2005
        );

        Buku buku3 = new Buku(
            "Negeri 5 Menara", "Ahmad Fuadi", 2009
        );

        System.out.println("\n=== ARRAYLIST ===");

        ArrayList<Buku> daftarBuku = new ArrayList<>();

        daftarBuku.add(buku1);
        daftarBuku.add(bukuDigital1);
        daftarBuku.add(buku2);
        daftarBuku.add(buku3);

        for (Buku buku : daftarBuku) {
            buku.tampilkanInfo();
            System.out.println("--------------------");
        }

        System.out.println(
            "Jumlah Buku: " + daftarBuku.size()
        );

        System.out.println("\n=== HASHMAP ===");

        HashMap<String, Integer> stokBuku = new HashMap<>();

        stokBuku.put(buku1.getJudul(), 5);
        stokBuku.put(bukuDigital1.getJudul(), 3);
        stokBuku.put(buku2.getJudul(), 4);
        stokBuku.put(buku3.getJudul(), 2);

        System.out.println(
            "Stok Bumi: " + stokBuku.get(buku1.getJudul())
        );

        stokBuku.put(buku1.getJudul(), 8);

        System.out.println(
            "Stok Bumi setelah diperbarui: "
            + stokBuku.get(buku1.getJudul())
        );

        System.out.println("\n=== MENGHAPUS DATA ===");

        daftarBuku.remove(buku3);
        stokBuku.remove(buku3.getJudul());

        System.out.println(
            "Jumlah buku sekarang: " + daftarBuku.size()
        );

        System.out.println(
            "Jumlah data stok sekarang: " + stokBuku.size()
        );
        
        
System.out.println("\n=== MENYIMPAN DATA BUKU ===");

try (BufferedWriter writer = new BufferedWriter(
        new FileWriter("data_buku.txt"))) {

    for (Buku buku : daftarBuku) {
        writer.write(
            buku.getJudul() + ", "
            + buku.getPenulis() + ", "
            + buku.getTahunTerbit()
        );
        writer.newLine();
    }

    System.out.println(
        "Data buku berhasil disimpan ke data_buku.txt"
    );

} catch (IOException e) {
    System.out.println(
        "Gagal menyimpan data: " + e.getMessage()
    );
}
        
        
System.out.println("\n=== MEMBACA FILE TEKS ===");

try (BufferedReader reader = new BufferedReader(
        new FileReader("data_buku.txt"))) {

    String baris;

    while ((baris = reader.readLine()) != null) {
        System.out.println(baris);
    }

} catch (IOException e) {
    System.out.println(
        "Gagal membaca file: " + e.getMessage()
    );
}

System.out.println("\n=== SERIALIZATION ===");

try (ObjectOutputStream output = new ObjectOutputStream(
        new FileOutputStream("buku.ser"))) {

    output.writeObject(daftarBuku);

    System.out.println(
        "Objek buku berhasil disimpan."
    );

} catch (IOException e) {
    System.out.println(
        "Gagal menyimpan objek: " + e.getMessage()
    );
}


System.out.println("\n=== DESERIALIZATION ===");

try (ObjectInputStream input = new ObjectInputStream(
        new FileInputStream("buku.ser"))) {

    ArrayList<Buku> dataBuku =
            (ArrayList<Buku>) input.readObject();

    for (Buku buku : dataBuku) {
        buku.tampilkanInfo();
        System.out.println("--------------------");
    }

} catch (IOException | ClassNotFoundException e) {
    System.out.println(
            "Gagal membaca objek: " + e.getMessage()
    );
}
        System.out.println("\nProgram selesai.");
    }
}
