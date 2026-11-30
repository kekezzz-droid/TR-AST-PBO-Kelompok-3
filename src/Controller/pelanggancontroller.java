/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import DAO.pelangganDAO;
import model.pelanggan;
import java.util.ArrayList;

/**
 *
 * @author ASUS
 */
public class pelanggancontroller {

    private pelangganDAO pelangganDAO = new pelangganDAO();

    // CREATE
    public boolean tambah(pelanggan p) {
        return pelangganDAO.tambah(p);
    }

    // READ
    public ArrayList<pelanggan> getAll() {
        return pelangganDAO.getAll();
    }

    // UPDATE
    public boolean update(pelanggan p) {
        return pelangganDAO.update(p);
    }

    // DELETE
    public boolean hapus(int id) {
        return pelangganDAO.hapus(id);
    }
}
