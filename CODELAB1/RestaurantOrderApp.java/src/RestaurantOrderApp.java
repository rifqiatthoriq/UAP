import java.util.Scanner;

/**
 * Program sederhana Nota Pemesanan Makanan di Restoran
 * Menampilkan subtotal, diskon, pajak, dan total bayar.
 *
 * Tugas: Modul 1 - PBO
 * Author: Rifqi Atthoriq
 */
public class RestaurantOrder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input data pelanggan
        System.out.println("=== RESTORAN NUSANTARA ===");
        System.out.print("Masukkan nama pelanggan: ");
        String nama = sc.nextLine();

        // Daftar menu
        String[] menu = {"Nasi Goreng", "Mie Goreng", "Ayam Bakar", "Es Teh", "Es Jeruk"};
        double[] harga = {20000, 18000, 25000, 5000, 7000};
        int[] jumlah = new int[menu.length];

        // Input jumlah pesanan
        for (int i = 0; i < menu.length; i++) {
            System.out.print("Jumlah " + menu[i] + ": ");
            jumlah[i] = sc.nextInt();
        }

        // Hitung subtotal
        double subtotal = 0;
        for (int i = 0; i < menu.length; i++) {
            subtotal += harga[i] * jumlah[i];
        }

        // Live Template digunakan di bawah ini 👇
        ( >= 50000) ?  * 0.05 : 0
        ``` |
        | **Applicable in** | Java → Expression |
        
        ✅ Tekan **Define → Java** → pilih **Expression**
        
                ---
        
        ### ⚙️ **Template 2 — Pajak**
        
                | Field | Isi |
                |-------|-----|
                | **Abbreviation** | `hitungpajak` |
        | **Description** | Rumus menghitung pajak 11% dari harga setelah diskon |
                | **Template text** |  
        ```java
                ( - ) * 0.11
        ``` |
        | **Applicable in** | Java → Expression |
        
                ---
        
        ### ⚙️ **Template 3 — Total Bayar**
        
        | Field | Isi |
                |-------|-----|
                | **Abbreviation** | `hitungtotal` |
        | **Description** | Rumus menghitung total akhir |
                | **Template text** |  
        ```java
         -  + 
        ``` |
        | **Applicable in** | Java → Expression |
        
                ---
        
        ### 💾 Setelah Semua Dibuat
        Klik:
        

        // Output hasil
        System.out.println("\n=== NOTA PEMESANAN ===");
        System.out.println("Pelanggan: " + nama);
        System.out.println("----------------------------");
        System.out.println("Subtotal: Rp" + subtotal);
        System.out.println("Diskon: Rp" + discount);
        System.out.println("Pajak: Rp" + tax);
        System.out.println("Total Bayar: Rp" + total);
        System.out.println("----------------------------");
        System.out.println("Terima kasih, selamat menikmati!");
    }
}
