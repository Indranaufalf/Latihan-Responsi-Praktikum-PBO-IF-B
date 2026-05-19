/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

/**
 *
 * @author Indera
 */

import View.Kendaraan.ViewDataKendaraan;
import View.Sopir.ViewDataSopir;
import javax.swing.*;
import java.awt.*;

public class MenuView extends JFrame {
    public MenuView(String username) {
        setTitle("LogistikApp - Menu Utama");
        setSize(300, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridBagLayout());

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(8, 20, 8, 20);
        g.fill = GridBagConstraints.HORIZONTAL;

        JLabel lbl = new JLabel("Selamat Datang, " + username + "!", SwingConstants.CENTER);
        lbl.setFont(new Font("Arial", Font.BOLD, 14));
        g.gridx = 0; g.gridy = 0; add(lbl, g);

        g.gridy = 1;
        add(new JLabel("Pilih menu kelola data:", SwingConstants.CENTER), g);

        JButton btnK = new JButton("Data Kendaraan");
        JButton btnS = new JButton("Data Sopir");
        JButton btnL = new JButton("Logout");

        g.gridy = 2; add(btnK, g);
        g.gridy = 3; add(btnS, g);
        g.gridy = 4; add(btnL, g);

        btnK.addActionListener(e -> {
            new ViewDataKendaraan(this).setVisible(true);
            setVisible(false);
        });
        btnS.addActionListener(e -> {
            new ViewDataSopir(this).setVisible(true);
            setVisible(false);
        });
        btnL.addActionListener(e -> {
            new LoginView().setVisible(true);
            dispose();
        });
    }
}
