/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

/**
 *
 * @author Indera
 */

import Model.Kendaraan.DAOKendaraan;
import Model.Kendaraan.InterfaceDAOKendaraan;
import Model.Kendaraan.ModelKendaraan;
import java.sql.SQLException;
import java.util.List;

public class ControllerKendaraan {
    private InterfaceDAOKendaraan dao = new DAOKendaraan();

    public List<ModelKendaraan> getAll() throws SQLException {
        return dao.getAll();
    }

    public List<ModelKendaraan> search(String keyword) throws SQLException {
        return dao.search(keyword);
    }

    public void tambah(ModelKendaraan k) throws SQLException {
        dao.tambah(k);
    }

    public void edit(ModelKendaraan k) throws SQLException {
        dao.edit(k);
    }

    public void hapus(int id) throws SQLException {
        dao.hapus(id);
    }
}
