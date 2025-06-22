package ui;

import model.Mahasiswa;
import util.FileUtil;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class DataMahasiswaFrame extends JFrame {

    private JTable table;
    private DefaultTableModel model;
    private List<Mahasiswa> list;

    public DataMahasiswaFrame() {
        setTitle("Data Mahasiswa");
        setSize(750, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10,10));

        JLabel title = new JLabel("Data Mahasiswa", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        add(title, BorderLayout.NORTH);

        String[] kolom = {"NIM","Nama","Prodi","Angkatan","Tanggal"};
        model = new DefaultTableModel(kolom,0){
            public boolean isCellEditable(int r,int c){ return false; }
        };

        table = new JTable(model);
        table.setRowHeight(28);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton btnTambah = new JButton("Tambah");
        JButton btnEdit = new JButton("Edit");
        JButton btnHapus = new JButton("Hapus");

        JPanel panelBtn = new JPanel();
        panelBtn.add(btnTambah);
        panelBtn.add(btnEdit);
        panelBtn.add(btnHapus);
        add(panelBtn, BorderLayout.SOUTH);

        loadData();

        // ===== AKSI =====
        btnTambah.addActionListener(e ->
                new FormMahasiswaFrame(this, null));

        btnEdit.addActionListener(e -> {
            int row = table.getSelectedRow();
            if(row < 0){
                JOptionPane.showMessageDialog(this,"Pilih data dulu");
                return;
            }
            new FormMahasiswaFrame(this, list.get(row));
        });

        btnHapus.addActionListener(e -> {
            int row = table.getSelectedRow();
            if(row < 0){
                JOptionPane.showMessageDialog(this,"Pilih data dulu");
                return;
            }
            int ok = JOptionPane.showConfirmDialog(
                    this,"Yakin hapus data?","Konfirmasi",
                    JOptionPane.YES_NO_OPTION);
            if(ok == JOptionPane.YES_OPTION){
                list.remove(row);
                FileUtil.writeData(list);
                loadData();
            }
        });

        setVisible(true);
    }

    public void loadData() {
        list = FileUtil.readData();
        model.setRowCount(0);
        for(Mahasiswa m : list){
            model.addRow(new Object[]{
                    m.getNim(), m.getNama(),
                    m.getProdi(), m.getAngkatan(),
                    m.getTanggal()
            });
        }
    }
}
