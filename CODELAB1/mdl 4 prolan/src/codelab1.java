public class codelab1 {
    public static void main(String[] args) {
        String kalimat = "Saya belajar Java hari ini";

        String[] kata = kalimat.split("\\s+");
        String kataKedua = kata.length >= 2 ? kata[1] : "";
        System.out.println("Kata kedua: " + kataKedua);

        String kapital = kalimat.toUpperCase();
        System.out.println("Huruf kapital: " + kapital);

        boolean mengandungJava = kalimat.toLowerCase().contains("java");
        System.out.println("Mengandung kata 'java'? " + mengandungJava);

        String tambahan = "mantap";
        String digabung = kalimat + " " + tambahan;
        System.out.println("Setelah ditambahkan: " + digabung);

        String dibalik = new StringBuilder(digabung).reverse().toString();
        System.out.println("Dibalik: " + dibalik);
    }
}
