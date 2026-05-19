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
import javax.swing.*;
import java.awt.*;

public class InputDataKendaraan extends JDialog {
    private JTextField txtPlat = new JTextField(15);
    private JComboBox<String> cmbJenis = new JComboBox<>(new String[]{"Truk", "Pickup", "Van"});
    private JTextField txtMerk = new JTextField(15);
    private ControllerKendaraan controller;

    public InputDataKendaraan(JFrame parent, ControllerKendaraan controller) {
        super(parent, "Tambah Kendaraan", true);
        this.controller = controller;
        setSize(320, 220);
        setLocationRelativeTo(parent);
        setLayout(new GridBagLayout());

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(5, 10, 5, 10);
        g.fill = GridBagConstraints.HORIZONTAL;

        g.gridx = 0; g.gridy = 0; add(new JLabel("Plat Nomor:"), g);
        g.gridx = 1; add(txtPlat, g);
        g.gridx = 0; g.gridy = 1; add(new JLabel("Jenis:"), g);
        g.gridx = 1; add(cmbJenis, g);
        g.gridx = 0; g.gridy = 2; add(new JLabel("Merk:"), g);
        g.gridx = 1; add(txtMerk, g);

        JButton btnSimpan = new JButton("Simpan");
        JButton btnBatal  = new JButton("Batal");
        JPanel btnPanel = new JPanel();
        btnPanel.add(btnSimpan); btnPanel.add(btnBatal);
        g.gridx = 0; g.gridy = 3; g.gridwidth = 2;
        add(btnPanel, g);

        btnSimpan.addActionListener(e -> {
            String plat = txtPlat.getText().trim();
            String jenis = (String) cmbJenis.getSelectedItem();
            String merk = txtMerk.getText().trim();
            if (plat.isEmpty() || merk.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Semua field wajib diisi!");
                return;
            }
            try {
                controller.tambah(new ModelKendaraan(0, plat, jenis, merk));
                JOptionPane.showMessageDialog(this, "Data berhasil ditambahkan!");
                dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });
        btnBatal.addActionListener(e -> dispose());
    }
}
