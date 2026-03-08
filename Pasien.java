/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PraktikumT1;

/**
 * Object Class: Pasien.java
 * Berisi atribut dan method yang merepresentasikan data pasien
 * beserta perhitungan Indeks Massa Tubuh (IMT).
 * @author Saverio Eudes Sikteubun
 */
public class Pasien {

    // Atribut private untuk menyimpan data pasien
    private String idPasien;
    private String namaPasien;
    private int    umur;
    private double beratBadan;   // dalam kilogram
    private double tinggiBadan;  // dalam meter

    /**
     * Method untuk mengisi seluruh data pasien sekaligus.
     * @param id      - ID unik pasien
     * @param nama    - Nama lengkap pasien
     * @param umur    - Umur pasien dalam tahun
     * @param bb      - Berat badan dalam kg
     * @param tb      - Tinggi badan dalam cm (akan dikonversi ke meter)
     */
    public void dataPasien(String id, String nama, int umur,
                           double bb, double tb) {
        this.idPasien     = id;
        this.namaPasien   = nama;
        this.umur         = umur;
        this.beratBadan   = bb;
        this.tinggiBadan  = tb / 100; // konversi cm ke meter
    }

    /**
     * Method untuk menghitung nilai IMT (Indeks Massa Tubuh).
     * Rumus: IMT = berat badan (kg) / (tinggi badan (m))^2
     * @return nilai IMT bertipe double
     */
    public double hitungIMT() {
        return beratBadan / (tinggiBadan * tinggiBadan);
    }

    /**
     * Method untuk menentukan status gizi berdasarkan nilai IMT.
     * Kategori WHO yang digunakan:
     *   < 18.5  : Kurus (Underweight)
     *   18.5-24.9: Normal
     *   25.0-29.9: Gemuk (Overweight)
     *   >= 30   : Obesitas
     * @return status gizi bertipe String
     */
    public String statusGizi() {
        double imt = hitungIMT();
        if (imt < 18.5) {
            return "Kurus (Underweight)";
        } else if (imt < 25.0) {
            return "Normal";
        } else if (imt < 30.0) {
            return "Gemuk (Overweight)";
        } else {
            return "Obesitas";
        }
    }

    /**
     * Method untuk mencetak seluruh informasi pasien ke konsol.
     * Method ini bertipe void karena tidak mengembalikan nilai.
     */
    public void cetakDataPasien() {
        System.out.println("===== DATA PASIEN =====");
        System.out.println("ID Pasien    : " + idPasien);
        System.out.println("Nama         : " + namaPasien);
        System.out.println("Umur         : " + umur + " tahun");
        System.out.println("Berat Badan  : " + beratBadan + " kg");
        System.out.println("Tinggi Badan : " + (tinggiBadan * 100) + " cm");
        System.out.printf ("Nilai IMT    : %.2f%n", hitungIMT());
        System.out.println("Status Gizi  : " + statusGizi());
        System.out.println("========================");
    }
}