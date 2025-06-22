package ui;

import model.Mahasiswa;
import util.FileUtil;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class FormMahasiswaFrame extends JFrame {

    private JTextField tfNim, tfNama, tfProdi;
    private JComboBox<Integer> cbAngkatan;
    private Mahasiswa editData;
    private DataMahasiswaFrame parent;

    public FormMahasiswaFrame(DataMahasiswaFrame parent, Mahasiswa m) {
        this.parent = parent;
        this.editData = m;

        setTitle(m == null ? "Tambah Mahasiswa" : "Edit Mahasiswa");
        setSize(520, 340);
        setLocationRelativeTo(parent);
        setLayout(new GridBagLayout());
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(10,10,10,10);
        c.fill = GridBagConstraints.HORIZONTAL;

        tfNim = new JTextField(25);
        tfNama = new JTextField(25);
        tfProdi = new JTextField(25);

        Integer[] angkatan = {2019,2020,2021,2022,2023,2024,2025};
        cbAngkatan = new JComboBox<>(angkatan);
        cbAngkatan.setSelectedIndex(-1);

        JButton btnSimpan = new JButton("Simpan");
        JButton btnBatal = new JButton("Batalkan");

        addRow(c,0,"NIM",tfNim);
        addRow(c,1,"Nama",tfNama);
        addRow(c,2,"Prodi",tfProdi);
        addRow(c,3,"Angkatan",cbAngkatan);

        JPanel pBtn = new JPanel();
        pBtn.add(btnSimpan);
        pBtn.add(btnBatal);

        c.gridx=0; c.gridy=4; c.gridwidth=2;
        add(pBtn,c);

        // MODE EDIT
        if(editData != null){
            tfNim.setText(editData.getNim());
            tfNim.setEnabled(false);
            tfNama.setText(editData.getNama());
            tfProdi.setText(editData.getProdi());
            cbAngkatan.setSelectedItem(editData.getAngkatan());
        }

        btnSimpan.addActionListener(e -> simpan());
        btnBatal.addActionListener(e -> dispose());

        setVisible(true);
    }

    private void simpan(){

        if (tfNim.getText().trim().isEmpty() ||
                tfNama.getText().trim().isEmpty() ||
                tfProdi.getText().trim().isEmpty() ||
                cbAngkatan.getSelectedIndex() == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Semua kolom wajib diisi!",
                    "Validasi Gagal",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        List<Mahasiswa> list = FileUtil.readData();

        // MODE EDIT → HAPUS DATA LAMA
        if(editData != null){
            list.removeIf(m -> m.getNim().equals(editData.getNim()));
        }

        list.add(new Mahasiswa(
                tfNim.getText().trim(),
                tfNama.getText().trim(),
                tfProdi.getText().trim(),
                (int) cbAngkatan.getSelectedItem(),
                LocalDate.now()
        ));

        FileUtil.writeData(list);
        parent.loadData();
        dispose();
    }

    private void addRow(GridBagConstraints c,int y,String l,JComponent f){
        c.gridx=0; c.gridy=y;
        add(new JLabel(l),c);
        c.gridx=1;
        add(f,c);
    }
}
