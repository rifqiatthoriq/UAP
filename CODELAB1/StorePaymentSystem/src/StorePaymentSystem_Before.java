import java.util.Scanner;

public class StorePaymentSystem_Before {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] products = {"Buku Tulis", "Pulpen", "Penggaris"};
        int[] prices = {5000, 3000, 4000};
        int[] qty = new int[3];
        int total = 0;

        System.out.println("=== STORE PAYMENT SYSTEM (Before Refactoring) ===");
        for (int i = 0; i < products.length; i++) {
            System.out.print("Masukkan jumlah " + products[i] + ": ");
            qty[i] = sc.nextInt();
            total += prices[i] * qty[i];
        }

        double discount = 0;
        if (total >= 50000) {
            discount = total * 0.1;
        }
        double tax = (total - discount) * 0.11;
        double finalTotal = total - discount + tax;

        System.out.println("\n=== STRUK PEMBAYARAN ===");
        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i] + " x " + qty[i] + " = Rp" + (prices[i] * qty[i]));
        }
        System.out.println("Subtotal: Rp" + total);
        System.out.println("Diskon: Rp" + discount);
        System.out.println("Pajak: Rp" + tax);
        System.out.println("Total Bayar: Rp" + finalTotal);
        sc.close();
    }
}
