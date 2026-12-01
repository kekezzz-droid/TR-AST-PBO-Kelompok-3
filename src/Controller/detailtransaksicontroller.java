/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import DAO.detailtransaksiDAO;
import model.detailtransaksi;
import java.util.ArrayList;

/**
 *
 * @author ASUS
 */
public class detailtransaksicontroller {

    private detailtransaksiDAO detailtransaksiDAO = new detailtransaksiDAO();

    // CREATE
    public boolean tambah(detailtransaksi d) {
        return detailtransaksiDAO.tambah(d);
    }

    // READ
    public ArrayList<detailtransaksi> getAll() {
        return detailtransaksiDAO.getAll();
    }

    // READ - berdasarkan id transaksi
    public ArrayList<detailtransaksi> getByTransaksi(int idTransaksi) {
        return detailtransaksiDAO.getByTransaksi(idTransaksi);
    }

    // UPDATE
//    public boolean update(detailtransaksi d) {
//        return detailtransaksiDAO.update(d);
//    }

    // DELETE
    public boolean hapus(int id) {
        return detailtransaksiDAO.hapus(id);
    }
}
