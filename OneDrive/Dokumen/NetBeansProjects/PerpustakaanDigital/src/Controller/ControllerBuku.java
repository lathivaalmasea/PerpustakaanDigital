/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.Buku.*;
import View.Buku.ViewData;
import java.util.List;
import javax.swing.JOptionPane;
/**
 *
 * @author Ivaa
 */
public class ControllerBuku {
    ViewData halaman;
    InterfaceDAOBuku daoBuku;
    List<ModelBuku> daftarBuku;
    
    public ControllerBuku(ViewData halaman) {
        
        this.halaman = halaman;
        
        daoBuku = new DAOBuku();
    }
    
    public void showAllBuku() {

        daftarBuku = daoBuku.getAll();

        ModelTable table = new ModelTable(daftarBuku);

        halaman.getTableBuku().setModel(table);
    }
    
    public void insertBuku() {
        try {
            ModelBuku buku = new ModelBuku();
            String judul = halaman.getInputJudul();
            String penulis = halaman.getInputPenulis();
            int tahun = Integer.parseInt(halaman.getInputTahun());
            double alur = Double.parseDouble(halaman.getInputAlur());
            double bahasa = Double.parseDouble(halaman.getInputBahasa());
            double orisinalitas = 
                    Double.parseDouble(halaman.getInputOrisinalitas());
            double rating = (alur + bahasa + orisinalitas) / 3.0;

            buku.setJudul(judul);
            buku.setPenulis(penulis);
            buku.setTahunTerbit(tahun);
            buku.setAlurCerita(alur);
            buku.setGayaBahasa(bahasa);
            buku.setOrisinalitas(orisinalitas);
            buku.setRating(rating);
            daoBuku.insert(buku);

            JOptionPane.showMessageDialog(
                    null,
                    "Data berhasil ditambahkan"
            );
            showAllBuku();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error : " + e.getMessage());
        }
    }
    
    public void deleteBuku(int id) {
        try {
            daoBuku.delete(id);
            JOptionPane.showMessageDialog(
                    null,
                    "Data berhasil dihapus"
            );
            showAllBuku();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error : " + e.getMessage());
        }
    }
    
    public void updateBuku(int id) {
        try {
            ModelBuku buku = new ModelBuku();
            String judul = halaman.getInputJudul();
            String penulis = halaman.getInputPenulis();
            int tahun = Integer.parseInt(halaman.getInputTahun());
            double alur = Double.parseDouble(halaman.getInputAlur());
            double bahasa = Double.parseDouble(halaman.getInputBahasa());
            double orisinalitas = 
                    Double.parseDouble(halaman.getInputOrisinalitas());
            double rating = (alur + bahasa + orisinalitas) / 3.0;

            buku.setId(id);
            buku.setJudul(judul);
            buku.setPenulis(penulis);
            buku.setTahunTerbit(tahun);
            buku.setAlurCerita(alur);
            buku.setGayaBahasa(bahasa);
            buku.setOrisinalitas(orisinalitas);
            buku.setRating(rating);
            daoBuku.update(buku);

            JOptionPane.showMessageDialog(null, "Data berhasil diupdate");

            showAllBuku();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error : " + e.getMessage());
        }
    }
}
