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

public class EditDataSopir extends JDialog {
    private JTextField txtNama;
    private JTextField txtSim;
    private JTextField txtHp;
    private ControllerSopir controller;
    private ModelSopir data;

    public EditDataSopir(JFrame parent, ControllerSopir controller, ModelSopir data) {
        super(parent, "Edit Sopir", true);
        this.controller = controller;
        this.data = data;
        setSize(320, 220);
        setLocationRelativeTo(parent);
        setLayout(new GridBagLayout());

        txtNama = new JTextField(data.getNama(), 15);
        txtSim  = new JTextField(data.getNoSim(), 15);
        txtHp   = new JTextField(data.getNoHp(), 15);

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(5, 10, 5, 10);
        g.fill = GridBagConstraints.HORIZONTAL;

        g.gridx = 0; g.gridy = 0; add(new JLabel("Nama Sopir:"), g);
        g.gridx = 1; add(txtNama, g);
        g.gridx = 0; g.gridy = 1; add(new JLabel("No SIM:"), g);
        g.gridx = 1; add(txtSim, g);
        g.gridx = 0; g.gridy = 2; add(new JLabel("No HP:"), g);
        g.gridx = 1; add(txtHp, g);

        JButton btnUpdate = new JButton("Update");
        JButton btnBatal  = new JButton("Batal");
        JPanel btnPanel = new JPanel();
        btnPanel.add(btnUpdate); btnPanel.add(btnBatal);
        g.gridx = 0; g.gridy = 3; g.gridwidth = 2;
        add(btnPanel, g);

        btnUpdate.addActionListener(e -> {
            String nama = txtNama.getText().trim();
            String sim  = txtSim.getText().trim();
            String hp   = txtHp.getText().trim();
            if (nama.isEmpty() || sim.isEmpty() || hp.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Semua field wajib diisi!");
                return;
            }
            try {
                controller.edit(new ModelSopir(data.getId(), nama, sim, hp));
                JOptionPane.showMessageDialog(this, "Data berhasil diupdate!");
                dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });
        btnBatal.addActionListener(e -> dispose());
    }
}
