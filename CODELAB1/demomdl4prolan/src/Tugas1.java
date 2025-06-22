import java.util.*;

class Film {
    private String title;
    private int year;

    public Film(String title, int year) {
        this.title = title;     this.year = year;
    }
    public String getTitle() { return title; }
    public int getYear() { return year; }

    @Override
    public String toString() {
        return title + " (" + year + ")";
    }
}

public class Tugas1 {
    public static void main(String[] args) {
        List<Film> films = new ArrayList<>();
        // contoh data — ganti / tambahkan sesuai kebutuhan
        films.add(new Film("Avengers", 2012));
        films.add(new Film("Batman", 2005));
        films.add(new Film("Avengers", 2018));
        films.add(new Film("Godzilla", 2014));
        films.add(new Film("Batman", 1999));

        // Comparator: pertama by title (case-insensitive), lalu by year ascending
        Collections.sort(films, Comparator
                .comparing((Film f) -> f.getTitle().toLowerCase())
                .thenComparingInt(Film::getYear));

        System.out.println("Daftar film terurut:");
        for (Film f : films) {
            System.out.println(f);
        }
    }
}
