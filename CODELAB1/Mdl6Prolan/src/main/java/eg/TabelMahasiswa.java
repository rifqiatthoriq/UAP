package eg;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TabelMahasiswa extends JFrame {

    JTable table;
    DefaultTableModel model;

    public TabelMahasiswa() {
        setTitle("Data Mahasiswa");
        setSize(550, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        String[] kolom = {"NIM", "Nama", "Jurusan"};
        model = new DefaultTableModel(kolom, 0);
        table = new JTable(model);

        for (String[] d : DataMahasiswa.getData()) {
            model.addRow(d);
        }

        JScrollPane scrollPane = new JScrollPane(table);

        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnBack = new JButton("Kembali");

        btnUpdate.setBackground(new Color(241, 196, 15));
        btnDelete.setBackground(new Color(100, 193, 243));
        btnBack.setBackground(new Color(80, 83, 83));

        btnUpdate.setForeground(Color.BLACK);
        btnDelete.setForeground(Color.WHITE);
        btnBack.setForeground(Color.WHITE);

        //
        JPanel panelBtn = new JPanel();
        panelBtn.add(btnUpdate);
        panelBtn.add(btnDelete);
        panelBtn.add(btnBack);

        btnDelete.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                model.removeRow(row);
                DataMahasiswa.hapusData(row);
            } else {
                JOptionPane.showMessageDialog(this, "Pilih data terlebih dahulu!");
            }
        });

        btnUpdate.addActionListener(e -> {
            int row = table.getSelectedRow();

            if (row >= 0) {
                String nimBaru = JOptionPane.showInputDialog(
                        this,
                        "NIM Baru:",
                        model.getValueAt(row, 0)
                );

                String namaBaru = JOptionPane.showInputDialog(
                        this,
                        "Nama Baru:",
                        model.getValueAt(row, 1)
                );

                String jurusanBaru = JOptionPane.showInputDialog(
                        this,
                        "Jurusan Baru:",
                        model.getValueAt(row, 2)
                );

                if (nimBaru == null || namaBaru == null || jurusanBaru == null ||
                        nimBaru.isEmpty() || namaBaru.isEmpty() || jurusanBaru.isEmpty()) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Semua kolom wajib diisi!",
                            "Peringatan",
                            JOptionPane.WARNING_MESSAGE
                    );
                    return;
                }

                model.setValueAt(nimBaru, row, 0);
                model.setValueAt(namaBaru, row, 1);
                model.setValueAt(jurusanBaru, row, 2);

                DataMahasiswa.updateData(row, nimBaru, namaBaru, jurusanBaru);
            } else {
                JOptionPane.showMessageDialog(this, "Pilih data yang ingin diupdate!");
            }
        });

        btnBack.addActionListener(e -> {
            new FormMahasiswa();
            dispose();
        });

        add(scrollPane, BorderLayout.CENTER);
        add(panelBtn, BorderLayout.SOUTH);
        setVisible(true);
    }
}
