/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import DAO.layananDAO;
import java.util.ArrayList;

/**
 *
 * @author ASUS
 */
public class layananterlariscontroller {

    private layananDAO layananDAO = new layananDAO();

    // READ - Mendapatkan daftar layanan terlaris berdasarkan jumlah limit
    public ArrayList<Object[]> getLayananTerlaris(int limit) {
        return layananDAO.getLayananTerlaris(limit);
    }

    // READ - Mendapatkan layanan terlaris pada rentang tanggal tertentu
    public ArrayList<Object[]> getLayananTerlaris(int limit, java.sql.Timestamp awal, java.sql.Timestamp akhir) {
        return layananDAO.getLayananTerlaris(limit, awal, akhir);
    }

    // READ - Mendapatkan layanan terlaris (satu)
    public Object[] getLayananTerlarisSatu() {
        return layananDAO.getLayananTerlarisSatu();
    }
}
