/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Sopir;

/**
 *
 * @author Indera
 */

import javax.swing.table.AbstractTableModel;
import java.util.List;

public class ModelTableSopir extends AbstractTableModel {
    private final String[] COLUMNS = {"ID", "Nama Sopir", "No SIM", "No HP"};
    private List<ModelSopir> data;

    public ModelTableSopir(List<ModelSopir> data) {
        this.data = data;
    }

    public void setData(List<ModelSopir> data) {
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
        ModelSopir s = data.get(row);
        switch (col) {
            case 0: return s.getId();
            case 1: return s.getNama();
            case 2: return s.getNoSim();
            case 3: return s.getNoHp();
            default: return null;
        }
    }

    public ModelSopir getRow(int row) {
        return data.get(row);
    }
}
