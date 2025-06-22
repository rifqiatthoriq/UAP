package ui;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    public DashboardFrame() {
        setTitle("Aplikasi Manajemen Mahasiswa");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Manajemen Data Mahasiswa", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setBorder(BorderFactory.createEmptyBorder(20,0,20,0));

        JButton btnData = createButton("📋 Kelola Data Mahasiswa");
        JButton btnLaporan = createButton("📊 Laporan");

        btnData.addActionListener(e -> new DataMahasiswaFrame());
        btnLaporan.addActionListener(e -> new LaporanFrame());

        JPanel center = new JPanel(new GridLayout(2,1,15,15));
        center.setBorder(BorderFactory.createEmptyBorder(30,80,30,80));
        center.add(btnData);
        center.add(btnLaporan);

        add(title, BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);
        setVisible(true);
    }

    private JButton createButton(String text){
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(new Color(41, 234, 12));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(200,45));
        return btn;
    }
}
