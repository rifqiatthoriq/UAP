package eg;

import javax.swing.*;
import java.awt.*;

public class FormMahasiswa extends JFrame {

    JTextField tfNim, tfNama, tfJurusan;

    public FormMahasiswa() {
        setTitle("Form Input Mahasiswa");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));


        panel.add(new JLabel("NIM"));
        tfNim = new JTextField();
        panel.add(tfNim);

        panel.add(new JLabel("Nama"));
        tfNama = new JTextField();
        panel.add(tfNama);

        panel.add(new JLabel("Jurusan"));
        tfJurusan = new JTextField();
        panel.add(tfJurusan);

        JButton btnSimpan = new JButton("Simpan");
        JButton btnKeData = new JButton("Lihat Data");

        btnSimpan.setBackground(new Color(236, 8, 8));
        btnSimpan.setForeground(Color.WHITE);

        btnKeData.setBackground(new Color(52, 152, 219));
        btnKeData.setForeground(Color.WHITE);

        panel.add(btnSimpan);
        panel.add(btnKeData);

        btnSimpan.addActionListener(e -> {
            if (tfNim.getText().isEmpty() ||
                    tfNama.getText().isEmpty() ||
                    tfJurusan.getText().isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Semua field wajib diisi!",
                        "Peringatan",
                        JOptionPane.WARNING_MESSAGE
                );
            } else {
                DataMahasiswa.tambahData(
                        tfNim.getText(),
                        tfNama.getText(),
                        tfJurusan.getText()
                );

                JOptionPane.showMessageDialog(this, "Data berhasil disimpan");

                tfNim.setText("");
                tfNama.setText("");
                tfJurusan.setText("");
            }
        });

        btnKeData.addActionListener(e -> {
            new TabelMahasiswa();
            dispose();
        });

        add(panel);
        setVisible(true);
    }
}
