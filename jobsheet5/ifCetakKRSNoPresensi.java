package jobsheet5;

import java.util.Scanner;  

public class ifCetakKRSNoPresensi {
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in); 
     System.out.println("--- Cetak KRS  SIAKAD ---");
     System.out.println("Apakah UKT sudah lunas? (true/false): ");
     boolean uktLunas = sc.nextBoolean();

    //  Struktur pemilihan IF-ELSE
     if (uktLunas) {
            System.out.println("Silahkan cetak KRS anda.");
        } else {
            System.out.println("Registrasi ditolak. Silahkan lunasi UKT terlebih dahulu."); 
            
        
     }

    sc.close(); 
    }
}
