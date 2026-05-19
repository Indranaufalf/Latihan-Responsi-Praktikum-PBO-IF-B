/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

/**
 *
 * @author Indera
 */

import Model.Sopir.DAOSopir;
import Model.Sopir.InterfaceDAOSopir;
import Model.Sopir.ModelSopir;
import java.sql.SQLException;
import java.util.List;

public class ControllerSopir {
    private InterfaceDAOSopir dao = new DAOSopir();

    public List<ModelSopir> getAll() throws SQLException {
        return dao.getAll();
    }

    public List<ModelSopir> search(String keyword) throws SQLException {
        return dao.search(keyword);
    }

    public void tambah(ModelSopir s) throws SQLException {
        dao.tambah(s);
    }

    public void edit(ModelSopir s) throws SQLException {
        dao.edit(s);
    }

    public void hapus(int id) throws SQLException {
        dao.hapus(id);
    }
}
