/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Sopir;

/**
 *
 * @author Indera
 */

import Model.Connector;
import java.sql.*;
import java.util.*;

public class DAOSopir implements InterfaceDAOSopir {

    @Override
    public List<ModelSopir> getAll() throws SQLException {
        List<ModelSopir> list = new ArrayList<>();
        String sql = "SELECT * FROM sopir ORDER BY id";
        ResultSet rs = Connector.getConnection().createStatement().executeQuery(sql);
        while (rs.next()) {
            list.add(new ModelSopir(
                rs.getInt("id"),
                rs.getString("nama"),
                rs.getString("no_sim"),
                rs.getString("no_hp")
            ));
        }
        return list;
    }

    @Override
    public List<ModelSopir> search(String keyword) throws SQLException {
        List<ModelSopir> list = new ArrayList<>();
        String sql = "SELECT * FROM sopir WHERE nama LIKE ? OR no_sim LIKE ?";
        PreparedStatement ps = Connector.getConnection().prepareStatement(sql);
        ps.setString(1, "%" + keyword + "%");
        ps.setString(2, "%" + keyword + "%");
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            list.add(new ModelSopir(
                rs.getInt("id"),
                rs.getString("nama"),
                rs.getString("no_sim"),
                rs.getString("no_hp")
            ));
        }
        return list;
    }

    @Override
    public void tambah(ModelSopir s) throws SQLException {
        String sql = "INSERT INTO sopir (nama, no_sim, no_hp) VALUES (?, ?, ?)";
        PreparedStatement ps = Connector.getConnection().prepareStatement(sql);
        ps.setString(1, s.getNama());
        ps.setString(2, s.getNoSim());
        ps.setString(3, s.getNoHp());
        ps.executeUpdate();
    }

    @Override
    public void edit(ModelSopir s) throws SQLException {
        String sql = "UPDATE sopir SET nama=?, no_sim=?, no_hp=? WHERE id=?";
        PreparedStatement ps = Connector.getConnection().prepareStatement(sql);
        ps.setString(1, s.getNama());
        ps.setString(2, s.getNoSim());
        ps.setString(3, s.getNoHp());
        ps.setInt(4, s.getId());
        ps.executeUpdate();
    }

    @Override
    public void hapus(int id) throws SQLException {
        String sql = "DELETE FROM sopir WHERE id=?";
        PreparedStatement ps = Connector.getConnection().prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
    }
}
