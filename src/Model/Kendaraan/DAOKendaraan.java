/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Kendaraan;

/**
 *
 * @author Indera
 */

import Model.Connector;
import java.sql.*;
import java.util.*;

public class DAOKendaraan implements InterfaceDAOKendaraan {

    @Override
    public List<ModelKendaraan> getAll() throws SQLException {
        List<ModelKendaraan> list = new ArrayList<>();
        String sql = "SELECT * FROM kendaraan ORDER BY id";
        ResultSet rs = Connector.getConnection().createStatement().executeQuery(sql);
        while (rs.next()) {
            list.add(new ModelKendaraan(
                rs.getInt("id"),
                rs.getString("plat_nomor"),
                rs.getString("jenis"),
                rs.getString("merk")
            ));
        }
        return list;
    }

    @Override
    public List<ModelKendaraan> search(String keyword) throws SQLException {
        List<ModelKendaraan> list = new ArrayList<>();
        String sql = "SELECT * FROM kendaraan WHERE plat_nomor LIKE ? OR merk LIKE ?";
        PreparedStatement ps = Connector.getConnection().prepareStatement(sql);
        ps.setString(1, "%" + keyword + "%");
        ps.setString(2, "%" + keyword + "%");
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            list.add(new ModelKendaraan(
                rs.getInt("id"),
                rs.getString("plat_nomor"),
                rs.getString("jenis"),
                rs.getString("merk")
            ));
        }
        return list;
    }

    @Override
    public void tambah(ModelKendaraan k) throws SQLException {
        String sql = "INSERT INTO kendaraan (plat_nomor, jenis, merk) VALUES (?, ?, ?)";
        PreparedStatement ps = Connector.getConnection().prepareStatement(sql);
        ps.setString(1, k.getPlatNomor());
        ps.setString(2, k.getJenis());
        ps.setString(3, k.getMerk());
        ps.executeUpdate();
    }

    @Override
    public void edit(ModelKendaraan k) throws SQLException {
        String sql = "UPDATE kendaraan SET plat_nomor=?, jenis=?, merk=? WHERE id=?";
        PreparedStatement ps = Connector.getConnection().prepareStatement(sql);
        ps.setString(1, k.getPlatNomor());
        ps.setString(2, k.getJenis());
        ps.setString(3, k.getMerk());
        ps.setInt(4, k.getId());
        ps.executeUpdate();
    }

    @Override
    public void hapus(int id) throws SQLException {
        String sql = "DELETE FROM kendaraan WHERE id=?";
        PreparedStatement ps = Connector.getConnection().prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
    }
}
