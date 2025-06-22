// File: StorePaymentSystem.java

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Store Payment System
 * <p>
 * Aplikasi sederhana untuk menghitung total pembayaran pelanggan di toko.
 * Pelanggan dapat memilih produk, menentukan jumlah, lalu sistem otomatis menghitung subtotal, diskon, pajak, dan total akhir.
 * </p>
 *
 * @author Rifqi
 * @version 1.0
 */
public class StorePaymentSystem {
    /**
     * Method utama untuk menjalankan program Store Payment System.
     *
     * @param args argumen baris perintah
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Daftar produk yang tersedia di toko
        List<Product> productList = List.of(
                new Product(1, "Buku Tulis", 5000),
                new Product(2, "Pulpen", 3000),
                new Product(3, "Penggaris", 4000),
                new Product(4, "Tipe-X", 7000)
        );

        Cart cart = new Cart();
        System.out.println("=== STORE PAYMENT SYSTEM ===");
        System.out.println("Masukkan barang belanja pelanggan:");

        while (true) {
            System.out.println("\nDaftar Produk:");
            for (Product p : productList) {
                System.out.printf("%d. %-15s Rp%,d%n", p.getId(), p.getName(), p.getPrice());
            }
            System.out.println("0. Cetak Struk dan Keluar");
            System.out.print("Pilih ID Produk: ");
            int id = sc.nextInt();
            if (id == 0) break;

            System.out.print("Jumlah: ");
            int qty = sc.nextInt();

            Product selected = productList.stream()
                    .filter(p -> p.getId() == id)
                    .findFirst()
                    .orElse(null);

            if (selected != null) {
                cart.addItem(new CartItem(selected, qty));
                System.out.printf("%d x %s ditambahkan.%n", qty, selected.getName());
            } else {
                System.out.println("Produk tidak ditemukan!");
            }
        }

        // Diskon otomatis 10% jika subtotal >= Rp50.000
        if (cart.getSubtotal() >= 50000) {
            cart.setDiscountRate(0.10);
        }

        // Cetak struk pembelian
        System.out.println("\n=== STRUK PEMBAYARAN ===");
        System.out.println(cart.generateReceipt("Customer 1"));

        sc.close();
    }
}

/**
 * Kelas yang merepresentasikan data produk di toko.
 */
class Product {
    private final int id;
    private final String name;
    private final int price;

    /**
     * Konstruktor kelas Product.
     *
     * @param id    ID produk
     * @param name  Nama produk
     * @param price Harga produk dalam Rupiah
     */
    public Product(int id, String name, int price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    /** @return ID produk */
    public int getId() { return id; }

    /** @return Nama produk */
    public String getName() { return name; }

    /** @return Harga produk */
    public int getPrice() { return price; }
}

/**
 * Kelas yang menyimpan data item yang dibeli pelanggan.
 */
class CartItem {
    private final Product product;
    private final int quantity;

    /**
     * Konstruktor CartItem.
     *
     * @param product  Produk yang dibeli
     * @param quantity Jumlah produk
     */
    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = Math.max(1, quantity);
    }

    /** @return Produk yang dibeli */
    public Product getProduct() { return product; }

    /** @return Jumlah produk yang dibeli */
    public int getQuantity() { return quantity; }

    /** @return Total harga (harga produk × jumlah) */
    public double getTotal() { return product.getPrice() * quantity; }
}

/**
 * Kelas yang mengatur seluruh transaksi pelanggan.
 */
class Cart {
    private final List<CartItem> items = new ArrayList<>();
    private double discountRate = 0.0;
    private static final double TAX = 0.11; // 11% pajak

    /** Menambahkan item baru ke keranjang. */
    public void addItem(CartItem ci) { items.add(ci); }

    /** @return daftar item dalam keranjang */
    public List<CartItem> getItems() { return List.copyOf(items); }

    /**
     * Menghitung subtotal semua item sebelum pajak dan diskon.
     *
     * @return total harga sebelum diskon dan pajak
     */
    public double getSubtotal() {
        return items.stream().mapToDouble(CartItem::getTotal).sum();
    }

    /**
     * Menetapkan besaran diskon.
     *
     * @param rate nilai diskon (misal 0.1 untuk 10%)
     */
    public void setDiscountRate(double rate) {
        discountRate = Math.max(0, rate);
    }

    /** @return jumlah diskon dalam Rupiah */
    public double getDiscountAmount() { return getSubtotal() * discountRate; }

    /** @return jumlah pajak dalam Rupiah */
    public double getTaxAmount() { return (getSubtotal() - getDiscountAmount()) * TAX; }

    /**
     * Menghitung total akhir pembayaran.
     * <p>Rumus ini bisa dijadikan <b>Custom Live Template</b> di IntelliJ.</p>
     *
     * @return total pembayaran akhir
     */
    public double getTotal() {
        return getSubtotal() - getDiscountAmount() + getTaxAmount();
    }

    /**
     * Menghasilkan teks struk pembelian yang berisi detail transaksi.
     *
     * @param customerName nama pelanggan
     * @return teks nota pembelian
     */
    public String generateReceipt(String customerName) {
        StringBuilder sb = new StringBuilder();
        sb.append("TOKO MAKMUR JAYA\n");
        sb.append("Nama Pelanggan: ").append(customerName).append("\n");
        sb.append("Tanggal: ").append(LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm"))).append("\n\n");
        sb.append(String.format("%-15s %5s %12s%n", "Produk", "Qty", "Subtotal"));
        sb.append("----------------------------------------\n");
        for (CartItem ci : items) {
            sb.append(String.format("%-15s %5d Rp%,12.0f%n",
                    ci.getProduct().getName(), ci.getQuantity(), ci.getTotal()));
        }
        sb.append("----------------------------------------\n");
        sb.append(String.format("%-20s Rp%,12.0f%n", "Subtotal:", getSubtotal()));
        if (discountRate > 0)
            sb.append(String.format("%-20s Rp%,12.0f%n", "Diskon (10%):", getDiscountAmount()));
        sb.append(String.format("%-20s Rp%,12.0f%n", "Pajak (11%):", getTaxAmount()));
        sb.append(String.format("%-20s Rp%,12.0f%n", "Total:", getTotal()));
        sb.append("----------------------------------------\n");
        sb.append("Terima kasih telah berbelanja!\n");
        return sb.toString();
    }
}
