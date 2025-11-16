package dao;

import model.Client;
import util.SingletonConnexion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DaoClientImpl implements IDaoClient {

    @Override
    public Client save(Client c) {
        try {
            PreparedStatement ps = SingletonConnexion.getConnection()
                .prepareStatement("INSERT INTO client(nom,prenom,age) VALUES(?,?,?)");
            ps.setString(1, c.getNom());
            ps.setString(2, c.getPrenom());
            ps.setInt(3, c.getAge());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
        return c;
    }

    @Override
    public List<Client> findAll() {
        List<Client> list = new ArrayList<>();
        try {
            Statement st = SingletonConnexion.getConnection().createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM client");
            while (rs.next()) {
                list.add(new Client(
                   rs.getInt("id"),
                   rs.getString("nom"),
                   rs.getString("prenom"),
                   rs.getInt("age")
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public List<Client> search(String kw) {
        List<Client> list = new ArrayList<>();
        try {
            PreparedStatement ps = SingletonConnexion.getConnection()
                .prepareStatement("SELECT * FROM client WHERE nom LIKE ?");
            ps.setString(1, "%" + kw + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Client(
                   rs.getInt("id"),
                   rs.getString("nom"),
                   rs.getString("prenom"),
                   rs.getInt("age")
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public Client update(Client c) {
        try {
            PreparedStatement ps = SingletonConnexion.getConnection()
                .prepareStatement("UPDATE client SET nom=?, prenom=?, age=? WHERE id=?");
            ps.setString(1, c.getNom());
            ps.setString(2, c.getPrenom());
            ps.setInt(3, c.getAge());
            ps.setInt(4, c.getId());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
        return c;
    }

    @Override
    public boolean delete(int id) {
        try {
            PreparedStatement ps = SingletonConnexion.getConnection()
                .prepareStatement("DELETE FROM client WHERE id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
            return true;
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    @Override
    public Client getById(int id) {
        Client c = null;
        try {
            PreparedStatement ps = SingletonConnexion.getConnection()
                .prepareStatement("SELECT * FROM client WHERE id=?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                c = new Client(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getInt("age")
                );
            }
        } catch (Exception e) { e.printStackTrace(); }
        return c;
    }
}
