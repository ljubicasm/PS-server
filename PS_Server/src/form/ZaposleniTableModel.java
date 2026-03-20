/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package form;

import domen.Zaposleni;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author SEma
 */
public class ZaposleniTableModel extends AbstractTableModel {
    List<Zaposleni> lista = new ArrayList<>();
    String[] names = {"Ime", "Prezime", "Username","Password"};

    public ZaposleniTableModel() {
 
    }

    public ZaposleniTableModel(List<Zaposleni> lista) {
        this.lista = lista;
    }

    @Override
    public int getRowCount() {
        return lista.size();
    }

    @Override
    public int getColumnCount() {
        return names.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        switch (columnIndex) {
            case 0:
                return lista.get(rowIndex).getIme();
            case 1:
                return lista.get(rowIndex).getPrezime();
            case 2:
                return lista.get(rowIndex).getUsername();
            case 3:
                return lista.get(rowIndex).getPassword();
            default:
                throw new AssertionError();
        }
    }

    @Override
    public String getColumnName(int column) {
        return names[column];
    }

    public void dodaj(Zaposleni zaposleni) {
        lista.add(zaposleni);
        fireTableDataChanged();
    }

    public Zaposleni get(int row) {
        return lista.get(row);
    }

    public void dodajZaposlene(List<Zaposleni> lista) {
        this.lista = lista;
        fireTableDataChanged();
    }

    public void obrisi(Zaposleni zaposleni) {
        lista.remove(zaposleni);
        fireTableDataChanged();
    }

    public void clear() {
        this.lista = new ArrayList<>();
        fireTableDataChanged();
    }

}
