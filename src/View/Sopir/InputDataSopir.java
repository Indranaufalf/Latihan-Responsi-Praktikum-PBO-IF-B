/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View.Sopir;

/**
 *
 * @author Indera
 */

import Controller.ControllerSopir;
import Model.Sopir.ModelSopir;
import javax.swing.*;
import java.awt.*;

public class InputDataSopir extends JDialog {
    private JTextField txtNama = new JTextField(15);
    private JTextField txtSim  = new JTextField(15);
    private JTextField txtHp   = new JTextField(15);
    private ControllerSopir controller;

    public InputDataSopir(JFrame parent, ControllerSopir controller) {
        super(parent, "Tambah Sopir", true);
        this.controller = controller;
        setSize(320, 220);
        setLocationRelativeTo(parent);
        setLayout(new GridBagLayout());

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(5, 10, 5, 10);
        g.fill = GridBagConstraints.HORIZONTAL;

        g.gridx = 0; g.gridy = 0; add(new JLabel("Nama Sopir:"), g);
        g.gridx = 1; add(txtNama, g);
        g.gridx = 0; g.gridy = 1; add(new JLabel("No SIM:"), g);
        g.gridx = 1; add(txtSim, g);
        g.gridx = 0; g.gridy = 2; add(new JLabel("No HP:"), g);
        g.gridx = 1; add(txtHp, g);

        JButton btnSimpan = new JButton("Simpan");
        JButton btnBatal  = new JButton("Batal");
        JPanel btnPanel = new JPanel();
        btnPanel.add(btnSimpan); btnPanel.add(btnBatal);
        g.gridx = 0; g.gridy = 3; g.gridwidth = 2;
        add(btnPanel, g);

        btnSimpan.addActionListener(e -> {
            String nama = txtNama.getText().trim();
            String sim  = txtSim.getText().trim();
            String hp   = txtHp.getText().trim();
            if (nama.isEmpty() || sim.isEmpty() || hp.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Semua field wajib diisi!");
                return;
            }
            try {
                controller.tambah(new ModelSopir(0, nama, sim, hp));
                JOptionPane.showMessageDialog(this, "Data berhasil ditambahkan!");
                dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });
        btnBatal.addActionListener(e -> dispose());
    }
}
