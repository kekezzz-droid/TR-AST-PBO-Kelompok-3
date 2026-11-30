/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import DAO.transaksiDAO;
import model.transaksi;
import java.util.ArrayList;

/**
 *
 * @author ASUS
 */
public class transaksicontroller {

    private transaksiDAO transaksiDAO = new transaksiDAO();

    // CREATE
    public boolean tambah(transaksi t) {
        return transaksiDAO.tambah(t);
    }

    // READ
    public ArrayList<transaksi> getAll() {
        return transaksiDAO.getAll();
    }

    // UPDATE
    public boolean update(transaksi t) {
        return transaksiDAO.update(t);
    }

    // DELETE
    public boolean hapus(int id) {
        return transaksiDAO.hapus(id);
    }
}
