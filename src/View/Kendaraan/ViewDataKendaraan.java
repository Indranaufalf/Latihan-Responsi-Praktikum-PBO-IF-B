/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View.Kendaraan;

/**
 *
 * @author Indera
 */

import Controller.ControllerKendaraan;
import Model.Kendaraan.ModelKendaraan;
import Model.Kendaraan.ModelTableKendaraan;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ViewDataKendaraan extends JFrame {
    private ControllerKendaraan controller = new ControllerKendaraan();
    private ModelTableKendaraan tableModel;
    private JTable table;
    private JTextField txtCari = new JTextField(15);
    private JFrame parent;

    public ViewDataKendaraan(JFrame parent) {
        this.parent = parent;
        setTitle("Kelola Data Kendaraan");
        setSize(600, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);

        tableModel = new ModelTableKendaraan(new ArrayList<>());
        table = new JTable(tableModel);

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Tabel Data Kendaraan"));
        top.add(new JLabel("  Cari:"));
        top.add(txtCari);
        JButton btnCari = new JButton("Cari Data");
        top.add(btnCari);

        JButton btnTambah = new JButton("Tambah");
        JButton btnEdit   = new JButton("Edit");
        JButton btnHapus  = new JButton("Hapus");
        JButton btnKembali = new JButton("Kembali ke Menu");

        JPanel bottom = new JPanel();
        bottom.add(btnTambah);
        bottom.add(btnEdit);
        bottom.add(btnHapus);
        bottom.add(btnKembali);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        loadData();

        btnCari.addActionListener(e -> cari());
        txtCari.addActionListener(e -> cari());

        btnTambah.addActionListener(e -> {
            InputDataKendaraan input = new InputDataKendaraan(this, controller);
            input.setVisible(true);
            loadData();
        });

        btnEdit.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Pilih data terlebih dahulu!");
                return;
            }
            ModelKendaraan selected = tableModel.getRow(row);
            EditDataKendaraan edit = new EditDataKendaraan(this, controller, selected);
            edit.setVisible(true);
            loadData();
        });

        btnHapus.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Pilih data terlebih dahulu!");
                return;
            }
            ModelKendaraan selected = tableModel.getRow(row);
            int confirm = JOptionPane.showConfirmDialog(this,
                "Hapus kendaraan '" + selected.getPlatNomor() + "'?",
                "Konfirmasi", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    controller.hapus(selected.getId());
                    loadData();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, ex.getMessage());
                }
            }
        });

        btnKembali.addActionListener(e -> { parent.setVisible(true); dispose(); });
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent e) {
                parent.setVisible(true); dispose();
            }
        });
    }

    private void loadData() {
        try {
            List<ModelKendaraan> list = controller.getAll();
            tableModel.setData(list);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void cari() {
        try {
            String kw = txtCari.getText().trim();
            List<ModelKendaraan> list = kw.isEmpty() ? controller.getAll() : controller.search(kw);
            tableModel.setData(list);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
}
