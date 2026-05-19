/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Kendaraan;

/**
 *
 * @author Indera
 */
import java.sql.SQLException;
import java.util.List;

public interface InterfaceDAOKendaraan {
    List<ModelKendaraan> getAll() throws SQLException;
    List<ModelKendaraan> search(String keyword) throws SQLException;
    void tambah(ModelKendaraan k) throws SQLException;
    void edit(ModelKendaraan k) throws SQLException;
    void hapus(int id) throws SQLException;
}
