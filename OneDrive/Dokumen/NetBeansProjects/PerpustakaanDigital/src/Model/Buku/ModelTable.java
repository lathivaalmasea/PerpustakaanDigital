/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Buku;

import java.util.List;
import javax.swing.table.AbstractTableModel;
/**
 *
 * @author Ivaa
 */
public class ModelTable extends AbstractTableModel {
    List<ModelBuku> daftarBuku;
    String kolom[] = {"ID", "Judul", "Penulis", "Tahun", "Alur", "Bahasa", 
        "Orisinalitas", "Rating"};
    
    public ModelTable(List<ModelBuku> daftarBuku) {
        this.daftarBuku = daftarBuku;
    }
    
    @Override
    public int getRowCount() {
        return daftarBuku.size();
    }

    @Override
    public int getColumnCount() {
        return kolom.length;
    }
    
    @Override
    public Object getValueAt(int row, int col) {

        switch (col) {

            case 0: return daftarBuku.get(row).getId();
            case 1: return daftarBuku.get(row).getJudul();
            case 2: return daftarBuku.get(row).getPenulis();
            case 3: return daftarBuku.get(row).getTahunTerbit();
            case 4: return daftarBuku.get(row).getAlurCerita();
            case 5: return daftarBuku.get(row).getGayaBahasa();
            case 6: return daftarBuku.get(row).getOrisinalitas();
            case 7: return daftarBuku.get(row).getRating();
            default: return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolom[column];
    }
}
