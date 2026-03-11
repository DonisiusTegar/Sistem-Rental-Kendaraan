/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SistemRentalKendaraan;

/**
 *
 * @author DION
 */
public class MainRentalKendaraan {
    public static void main(String[] args) {

        Kendaraan k1 = new Kendaraan();

        k1.dataMerk("Toyota");
        k1.dataJenis("Mobil");
        k1.dataHarga(500000);

        System.out.println("=== DATA RENTAL KENDARAAN ===");

        k1.cetakMerk();
        k1.cetakJenis();
        k1.cetakHarga();
    }
}

