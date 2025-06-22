package util;

import model.Mahasiswa;

import java.io.*;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FileUtil {

    private static final String DIR = "data";
    private static final String FILE = DIR + "/mahasiswa.csv";

    public static List<Mahasiswa> readData() {
        List<Mahasiswa> list = new ArrayList<>();

        try {
            Files.createDirectories(Paths.get(DIR));
            File file = new File(FILE);

            if (!file.exists()) {
                PrintWriter pw = new PrintWriter(new FileWriter(file));
                pw.println("NIM,Nama,Prodi,Angkatan,Tanggal");
                pw.close();
                return list;
            }

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            boolean skipHeader = true;

            while ((line = br.readLine()) != null) {
                if (skipHeader) {
                    skipHeader = false;
                    continue;
                }

                if (line.trim().isEmpty()) continue;

                String[] d = line.split(",");
                if (d.length != 5) continue;

                list.add(new Mahasiswa(
                        d[0],
                        d[1],
                        d[2],
                        Integer.parseInt(d[3]),
                        LocalDate.parse(d[4])
                ));
            }
            br.close();
        } catch (Exception e) {
            System.out.println("Error file: " + e.getMessage());
        }
        return list;
    }

    public static void writeData(List<Mahasiswa> list) {
        try {
            PrintWriter pw = new PrintWriter(new FileWriter(FILE));
            pw.println("NIM,Nama,Prodi,Angkatan,Tanggal");
            for (Mahasiswa m : list) {
                pw.println(m.toCSV());
            }
            pw.close();
        } catch (IOException e) {
            System.out.println("Gagal simpan file");
        }
    }
}
