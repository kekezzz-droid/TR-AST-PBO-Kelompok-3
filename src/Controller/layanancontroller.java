/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import DAO.layananDAO;
import model.layanan;
import java.util.ArrayList;

/**
 *
 * @author ASUS
 */
public class layanancontroller {

    private layananDAO layananDAO = new layananDAO();

    // CREATE
    public boolean tambah(layanan p) {
        return layananDAO.tambah(p);
    }

    // READ
    public ArrayList<layanan> getAll() {
        return layananDAO.getAll();
    }

    // READ - berdasarkan id
    public layanan getById(int id) {
        return layananDAO.getById(id);
    }

    // UPDATE
    public boolean update(layanan p) {
        return layananDAO.update(p);
    }

    // DELETE
    public boolean hapus(int id) {
        return layananDAO.hapus(id);
    }
}
