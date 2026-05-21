/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Buku;

import Model.Connector;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Ivaa
 */
public class DAOBuku implements InterfaceDAOBuku {
    @Override
    public void insert(ModelBuku buku) {
        try {
            String query = "INSERT INTO buku (judul, penulis, tahun_terbit, "
                    + "alur_cerita, gaya_bahasa, orisinalitas, rating) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement statement =
                    Connector.Connect().prepareStatement(query);
            statement.setString(1, buku.getJudul());
            statement.setString(2, buku.getPenulis());
            statement.setInt(3, buku.getTahunTerbit());
            statement.setDouble(4, buku.getAlurCerita());
            statement.setDouble(5, buku.getGayaBahasa());
            statement.setDouble(6, buku.getOrisinalitas());
            statement.setDouble(7, buku.getRating());
            statement.executeUpdate();
            statement.close();
        } catch (SQLException e) {
            System.out.println("Insert Failed : " + e.getLocalizedMessage());
        }
    }
    
     @Override
    public void update(ModelBuku buku) {
        try {
            String query = "UPDATE buku SET judul=?, penulis=?, "
                    + "tahun_terbit=?, alur_cerita=?, gaya_bahasa=?, "
                    + "orisinalitas=?, rating=? WHERE id=?";

            PreparedStatement statement =
                    Connector.Connect().prepareStatement(query);
            statement.setString(1, buku.getJudul());
            statement.setString(2, buku.getPenulis());
            statement.setInt(3, buku.getTahunTerbit());
            statement.setDouble(4, buku.getAlurCerita());
            statement.setDouble(5, buku.getGayaBahasa());
            statement.setDouble(6, buku.getOrisinalitas());
            statement.setDouble(7, buku.getRating());
            statement.setInt(8, buku.getId());
            statement.executeUpdate();
            statement.close();
        } catch (SQLException e) {
            System.out.println("Update Failed : " + e.getLocalizedMessage());
        }
    }

    @Override
    public void delete(int id) {
        try {
            String query = "DELETE FROM buku WHERE id=?";
            PreparedStatement statement =
                    Connector.Connect().prepareStatement(query);
            statement.setInt(1, id);
            statement.executeUpdate();
            statement.close();
        } catch (SQLException e) {
            System.out.println("Delete Failed : " + e.getLocalizedMessage());
        }
    }

    @Override
    public List<ModelBuku> getAll() {

        List<ModelBuku> listBuku = null;

        try {

            listBuku = new ArrayList<>();

            Statement statement =
                    Connector.Connect().createStatement();

            String query = "SELECT * FROM buku";

            ResultSet rs =
                    statement.executeQuery(query);

            while (rs.next()) {

                ModelBuku buku =
                        new ModelBuku();

                buku.setId(
                        rs.getInt("id")
                );

                buku.setJudul(
                        rs.getString("judul")
                );

                buku.setPenulis(
                        rs.getString("penulis")
                );

                buku.setTahunTerbit(
                        rs.getInt("tahun_terbit")
                );

                buku.setAlurCerita(
                        rs.getDouble("alur_cerita")
                );

                buku.setGayaBahasa(
                        rs.getDouble("gaya_bahasa")
                );

                buku.setOrisinalitas(
                        rs.getDouble("orisinalitas")
                );

                buku.setRating(
                        rs.getDouble("rating")
                );

                listBuku.add(buku);
            }

            statement.close();

        } catch (SQLException e) {

            System.out.println(
                    "Error : "
                    + e.getLocalizedMessage()
            );
        }

        return listBuku;
    }
}
