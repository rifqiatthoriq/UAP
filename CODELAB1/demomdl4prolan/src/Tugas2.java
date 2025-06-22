import java.util.*;
import java.text.*;
import java.util.concurrent.TimeUnit;

public class Tugas2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Masukkan jumlah uang (contoh 15000.75): ");
            double amount = Double.parseDouble(sc.nextLine().trim());

            System.out.print("Masukkan tanggal (format yyyy-MM-dd): ");
            String dateStr = sc.nextLine().trim();
            Date date;
            try {
                date = new SimpleDateFormat("yyyy-MM-dd").parse(dateStr);
            } catch (ParseException e) {
                System.out.println("Format tanggal salah. Gunakan yyyy-MM-dd");
                return;
            }

            // Daftar locale yang ingin ditampilkan (minimal 3)
            Locale[] locales = {
                    new Locale("id", "ID"),           // Indonesia
                    Locale.US,                        // United States
                    Locale.JAPAN,                     // Japan
                    Locale.UK                         // optional tambahan
            };

            for (Locale loc : locales) {
                Currency curr = Currency.getInstance(loc);
                NumberFormat nf = NumberFormat.getCurrencyInstance(loc);
                DateFormat df = DateFormat.getDateInstance(DateFormat.MEDIUM, loc);

                System.out.println("-----");
                System.out.println("Negara: " + loc.getDisplayCountry(loc));
                System.out.println("Kode mata uang: " + curr.getCurrencyCode());
                // simbol mata uang bisa kosong untuk beberapa locale
                System.out.println("Simbol mata uang: " + curr.getSymbol(loc));
                System.out.println("Jumlah (formatted): " + nf.format(amount));
                System.out.println("Tanggal (formatted): " + df.format(date));
            }
        } catch (NumberFormatException nfe) {
            System.out.println("Input jumlah uang harus angka.");
        } finally {
            sc.close();
        }
    }
}
