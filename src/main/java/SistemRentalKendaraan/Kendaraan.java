/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SistemRentalKendaraan;

/**
 *
 * @author DION
 */
public class Kendaraan {
    String merk;
    String jenis;
    int hargaSewa;

    void dataMerk(String Merk){
        merk = Merk;
    }
    void dataJenis(String Jenis){
        jenis = Jenis;
    }
    void dataHarga(int Harga){
        hargaSewa = Harga;
    }
    void cetakMerk(){
        System.out.println("Merk Kendaraan : " + merk);
    }
    void cetakJenis(){
        System.out.println("Jenis Kendaraan : " + jenis);
    }
    void cetakHarga(){
        System.out.println("Harga Sewa / Hari : " + hargaSewa);
    }
}

