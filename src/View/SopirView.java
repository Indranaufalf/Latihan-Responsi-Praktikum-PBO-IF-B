/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

/**
 *
 * @author Indera
 */
import Controller.ControllerSopir;
import Model.Sopir.ModelSopir;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class SopirView extends JFrame {
    private DefaultTableModel model = new DefaultTableModel(new String[]{"ID", "Nama Sopir", "No SIM", "No HP"}, 0) {
        public boolean isCellEditable(int r, int c) { return false; }
    };
    private JTable table = new JTable(model);
    private JTextField txtCari = new JTextField(15);
    private ControllerSopir controller = new ControllerSopir();
    private JFrame parent;

    public SopirView(JFrame parent) {
        this.parent = parent;
        setTitle("Kelola Data Sopir");
        setSize(600, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Tabel Data Sopir"));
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
            JTextField fNama = new JTextField();
            JTextField fSim = new JTextField();
            JTextField fHp = new JTextField();
            Object[] fields = {"Nama Sopir:", fNama, "No SIM:", fSim, "No HP:", fHp};
            if (JOptionPane.showConfirmDialog(this, fields, "Tambah Sopir", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
                if (fNama.getText().trim().isEmpty() || fSim.getText().trim().isEmpty() || fHp.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Semua field wajib diisi!"); return;
                }
                try {
                    ModelSopir s = new ModelSopir(0, fNama.getText().trim(), fSim.getText().trim(), fHp.getText().trim());
                    controller.tambah(s);
                    loadData();
                } catch (Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); }
            }
        });

        btnEdit.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) { JOptionPane.showMessageDialog(this, "Pilih data terlebih dahulu!"); return; }
            int id = (int) model.getValueAt(row, 0);
            JTextField fNama = new JTextField((String) model.getValueAt(row, 1));
            JTextField fSim = new JTextField((String) model.getValueAt(row, 2));
            JTextField fHp = new JTextField((String) model.getValueAt(row, 3));
            Object[] fields = {"Nama Sopir:", fNama, "No SIM:", fSim, "No HP:", fHp};
            if (JOptionPane.showConfirmDialog(this, fields, "Edit Sopir", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
                try {
                    ModelSopir s = new ModelSopir(id, fNama.getText().trim(), fSim.getText().trim(), fHp.getText().trim());
                    controller.edit(s);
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
            for (ModelSopir s : controller.getAll())
                model.addRow(new Object[]{s.getId(), s.getNama(), s.getNoSim(), s.getNoHp()});
        } catch (Exception e) { JOptionPane.showMessageDialog(this, e.getMessage()); }
    }

    private void cari() {
        try {
            String kw = txtCari.getText().trim();
            List<ModelSopir> list = kw.isEmpty() ? controller.getAll() : controller.search(kw);
            model.setRowCount(0);
            for (ModelSopir s : list)
                model.addRow(new Object[]{s.getId(), s.getNama(), s.getNoSim(), s.getNoHp()});
        } catch (Exception e) { JOptionPane.showMessageDialog(this, e.getMessage()); }
    }
}
