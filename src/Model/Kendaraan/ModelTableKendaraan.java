/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Kendaraan;

/**
 *
 * @author Indera
 */
import javax.swing.table.AbstractTableModel;
import java.util.List;

public class ModelTableKendaraan extends AbstractTableModel {
    private final String[] COLUMNS = {"ID", "Plat Nomor", "Jenis", "Merk"};
    private List<ModelKendaraan> data;

    public ModelTableKendaraan(List<ModelKendaraan> data) {
        this.data = data;
    }

    public void setData(List<ModelKendaraan> data) {
        this.data = data;
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() { return data.size(); }

    @Override
    public int getColumnCount() { return COLUMNS.length; }

    @Override
    public String getColumnName(int col) { return COLUMNS[col]; }

    @Override
    public boolean isCellEditable(int row, int col) { return false; }

    @Override
    public Object getValueAt(int row, int col) {
        ModelKendaraan k = data.get(row);
        switch (col) {
            case 0: return k.getId();
            case 1: return k.getPlatNomor();
            case 2: return k.getJenis();
            case 3: return k.getMerk();
            default: return null;
        }
    }

    public ModelKendaraan getRow(int row) {
        return data.get(row);
    }
}

