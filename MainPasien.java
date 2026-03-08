/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PraktikumT1;

/**
 * Driver Class: MainPasien.java
 * Class ini berisi method main() dan berfungsi untuk
 * menginstansiasi objek dari class Pasien serta menjalankan program.
 * @author Saverio Eudes Sikteubun
 */
public class MainPasien {

    public static void main(String[] args) {

        // Membuat objek pasien pertama (instansiasi dari class Pasien)
        Pasien pasien1 = new Pasien();

        // Mengisi data pasien menggunakan method dataPasien()
        pasien1.dataPasien("P001", "Budi Santoso", 30, 70.0, 170.0);

        // Memanggil method cetakDataPasien() untuk menampilkan hasil
        pasien1.cetakDataPasien();

        System.out.println(); // baris kosong pemisah

        // Membuat objek pasien kedua
        Pasien pasien2 = new Pasien();
        pasien2.dataPasien("P002", "Siti Rahayu", 25, 48.0, 158.0);
        pasien2.cetakDataPasien();

        System.out.println(); // baris kosong pemisah

        // Membuat objek pasien ketiga
        Pasien pasien3 = new Pasien();
        pasien3.dataPasien("P003", "Doni Kurniawan", 40, 95.0, 165.0);
        pasien3.cetakDataPasien();
    }
}