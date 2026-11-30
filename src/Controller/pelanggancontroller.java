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

    // CREATE - mengembalikan id pelanggan baru
    public int tambahDanKembalikanId(pelanggan p) {
        return pelangganDAO.tambahDanKembalikanId(p);
    }

    // READ
    public ArrayList<pelanggan> getAll() {
        return pelangganDAO.getAll();
    }

    // READ - berdasarkan id
    public pelanggan getById(int id) {
        return pelangganDAO.getById(id);
    }

    // READ - berdasarkan nama
    public pelanggan getByNama(String nama) {
        return pelangganDAO.getByNama(nama);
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
