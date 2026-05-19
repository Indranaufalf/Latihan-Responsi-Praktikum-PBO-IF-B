/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Model.Sopir;

/**
 *
 * @author Indera
 */

import java.sql.SQLException;
import java.util.List;

public interface InterfaceDAOSopir {
    List<ModelSopir> getAll() throws SQLException;
    List<ModelSopir> search(String keyword) throws SQLException;
    void tambah(ModelSopir s) throws SQLException;
    void edit(ModelSopir s) throws SQLException;
    void hapus(int id) throws SQLException;
}
