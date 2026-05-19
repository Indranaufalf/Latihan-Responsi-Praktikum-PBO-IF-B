/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

/**
 *
 * @author Indera
 */
import Controller.ControllerKendaraan;
import Model.Kendaraan.ModelKendaraan;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class KendaraanView extends JFrame {
    private DefaultTableModel model = new DefaultTableModel(new String[]{"ID", "Plat Nomor", "Jenis", "Merk"}, 0) {
        public boolean isCellEditable(int r, int c) { return false; }
    };
    private JTable table = new JTable(model);
    private JTextField txtCari = new JTextField(15);
    private ControllerKendaraan controller = new ControllerKendaraan();
    private JFrame parent;

    public KendaraanView(JFrame parent) {
        this.parent = parent;
        setTitle("Kelola Data Kendaraan");
        setSize(600, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);

        // Panel atas: judul + cari
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Tabel Data Kendaraan"));
        top.add(new JLabel("  Cari:"));
        top.add(txtCari);
        JButton btnCari = new JButton("Cari Data");
        top.add(btnCari);

        JButton btnTambah = new JButton("Tambah");
        JButton btnEdit = new JButton("Edit");
        JButton btnHapus = new JButton("Hapus");
        JButton btnKembali = new JButton("Kembali ke Menu");

        JPanel bottom = new JPanel();
        bottom.add(btnTambah); bottom.add(btnEdit);
        bottom.add(btnHapus); bottom.add(btnKembali);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        loadData();

        btnCari.addActionListener(e -> cari());
        txtCari.addActionListener(e -> cari());

        btnTambah.addActionListener(e -> {
            JTextField fPlat = new JTextField();
            JComboBox<String> fJenis = new JComboBox<>(new String[]{"Truk", "Pickup", "Van"});
            JTextField fMerk = new JTextField();
            Object[] fields = {"Plat Nomor:", fPlat, "Jenis:", fJenis, "Merk:", fMerk};
            if (JOptionPane.showConfirmDialog(this, fields, "Tambah Kendaraan", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
                if (fPlat.getText().trim().isEmpty() || fMerk.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Semua field wajib diisi!"); return;
                }
                try {
                    ModelKendaraan k = new ModelKendaraan(0, fPlat.getText().trim(), (String) fJenis.getSelectedItem(), fMerk.getText().trim());
                    controller.tambah(k);
                    loadData();
                } catch (Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); }
            }
        });

        btnEdit.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) { JOptionPane.showMessageDialog(this, "Pilih data terlebih dahulu!"); return; }
            int id = (int) model.getValueAt(row, 0);
            JTextField fPlat = new JTextField((String) model.getValueAt(row, 1));
            JComboBox<String> fJenis = new JComboBox<>(new String[]{"Truk", "Pickup", "Van"});
            fJenis.setSelectedItem(model.getValueAt(row, 2));
            JTextField fMerk = new JTextField((String) model.getValueAt(row, 3));
            Object[] fields = {"Plat Nomor:", fPlat, "Jenis:", fJenis, "Merk:", fMerk};
            if (JOptionPane.showConfirmDialog(this, fields, "Edit Kendaraan", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
                try {
                    ModelKendaraan k = new ModelKendaraan(id, fPlat.getText().trim(), (String) fJenis.getSelectedItem(), fMerk.getText().trim());
                    controller.edit(k);
                    loadData();
                } catch (Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); }
            }
        });

        btnHapus.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) { JOptionPane.showMessageDialog(this, "Pilih data terlebih dahulu!"); return; }
            int id = (int) model.getValueAt(row, 0);
            if (JOptionPane.showConfirmDialog(this, "Hapus data ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                try { controller.hapus(id); loadData(); }
                catch (Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); }
            }
        });

        btnKembali.addActionListener(e -> { parent.setVisible(true); dispose(); });
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent e) { parent.setVisible(true); dispose(); }
        });
    }

    private void loadData() {
        try {
            model.setRowCount(0);
            for (ModelKendaraan k : controller.getAll())
                model.addRow(new Object[]{k.getId(), k.getPlatNomor(), k.getJenis(), k.getMerk()});
        } catch (Exception e) { JOptionPane.showMessageDialog(this, e.getMessage()); }
    }

    private void cari() {
        try {
            String kw = txtCari.getText().trim();
            List<ModelKendaraan> list = kw.isEmpty() ? controller.getAll() : controller.search(kw);
            model.setRowCount(0);
            for (ModelKendaraan k : list)
                model.addRow(new Object[]{k.getId(), k.getPlatNomor(), k.getJenis(), k.getMerk()});
        } catch (Exception e) { JOptionPane.showMessageDialog(this, e.getMessage()); }
    }
}
