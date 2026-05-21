/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Buku;

/**
 *
 * @author Ivaa
 */
public class ModelBuku {
    private Integer id;
    private String judul;
    private String penulis;
    private Integer tahunTerbit;
    private Double alurCerita;
    private Double gayaBahasa;
    private Double orisinalitas;
    private Double rating;

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getJudul() {
        return judul;
    }
    public void setJudul(String judul) {
        this.judul = judul;
    }
    public String getPenulis() {
        return penulis;
    }
    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }
    public Integer getTahunTerbit() {
        return tahunTerbit;
    }
    public void setTahunTerbit(Integer tahunTerbit) {
        this.tahunTerbit = tahunTerbit;
    }
    public Double getAlurCerita() {
        return alurCerita;
    }
    public void setAlurCerita(Double alurCerita) {
        this.alurCerita = alurCerita;
    }
    public Double getGayaBahasa() {
        return gayaBahasa;
    }
    public void setGayaBahasa(Double gayaBahasa) {
        this.gayaBahasa = gayaBahasa;
    }
    public Double getOrisinalitas() {
        return orisinalitas;
    }
    public void setOrisinalitas(Double orisinalitas) {
        this.orisinalitas = orisinalitas;
    }
    public Double getRating() {
        return rating;
    }
    public void setRating(Double rating) {
        this.rating = rating;
    }
}
