package eg;

import java.util.ArrayList;

public class DataMahasiswa {

    private static ArrayList<String[]> data = new ArrayList<>();

    public static void tambahData(String nim, String nama, String jurusan) {
        data.add(new String[]{nim, nama, jurusan});
    }

    public static ArrayList<String[]> getData() {
        return data;
    }

    public static void hapusData(int index) {
        data.remove(index);
    }

    public static void updateData(int index, String nim, String nama, String jurusan) {
        data.get(index)[0] = nim;
        data.get(index)[1] = nama;
        data.get(index)[2] = jurusan;
    }
}
