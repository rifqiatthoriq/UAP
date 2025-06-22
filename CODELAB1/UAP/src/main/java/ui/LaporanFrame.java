package ui;

import util.FileUtil;

import javax.swing.*;

public class LaporanFrame extends JFrame {

    public LaporanFrame() {
        setTitle("Laporan");
        setSize(300,200);
        setLocationRelativeTo(null);

        int total = FileUtil.readData().size();
        JLabel lbl = new JLabel("Total Mahasiswa: " + total, JLabel.CENTER);
        lbl.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 18));

        add(lbl);
        setVisible(true);
    }
}
