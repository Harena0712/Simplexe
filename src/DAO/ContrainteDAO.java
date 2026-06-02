package DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import connect.ConnexionMysql;
import model.*;

public class ContrainteDAO {

    private Connection connection;

    public ContrainteDAO() throws Exception {
        this.connection = ConnexionMysql.getConnection();
    }

    public void insert(Contrainte contrainte) throws Exception {
        String sql = "INSERT INTO contraintes(idProbleme, typeContrainte, secondMembre) VALUES (?, ?, ?)";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, contrainte.getIdProbleme());
        ps.setString(2, contrainte.getTypeContrainte());
        ps.setDouble(3, contrainte.getSecondMembre());
        ps.executeUpdate();
        ps.close();
    }

    public Contrainte findById(int id) throws Exception {
        String sql = "SELECT * FROM contraintes WHERE id = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();
        Contrainte contrainte = null;

        if (rs.next()) {
            contrainte = new Contrainte();
            contrainte.setId(rs.getInt("id"));
            contrainte.setIdProbleme(rs.getInt("idProbleme"));
            contrainte.setTypeContrainte(rs.getString("typeContrainte"));
            contrainte.setSecondMembre(rs.getDouble("secondMembre"));
        }

        rs.close();
        ps.close();
        return contrainte;
    }

    public List<Contrainte> findAll() throws Exception {
        List<Contrainte> liste = new ArrayList<>();
        String sql = "SELECT * FROM contraintes";
        Statement st = connection.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            Contrainte contrainte = new Contrainte();
            contrainte.setId(rs.getInt("id"));
            contrainte.setIdProbleme(rs.getInt("idProbleme"));
            contrainte.setTypeContrainte(rs.getString("typeContrainte"));
            contrainte.setSecondMembre(rs.getDouble("secondMembre"));
            liste.add(contrainte);
        }

        rs.close();
        st.close();
        return liste;
    }

    public void update(Contrainte contrainte) throws Exception {
        String sql = "UPDATE contraintes SET idProbleme = ?, typeContrainte = ?, secondMembre = ? WHERE id = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, contrainte.getIdProbleme());
        ps.setString(2, contrainte.getTypeContrainte());
        ps.setDouble(3, contrainte.getSecondMembre());
        ps.setInt(4, contrainte.getId());
        ps.executeUpdate();
        ps.close();
    }

    public void delete(int id) throws Exception {
        String sql = "DELETE FROM contraintes WHERE id = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        ps.close();
    }

    public List<Contrainte> findByidProbleme(int idProbleme) throws Exception {
        List<Contrainte> liste = new ArrayList<>();
        String sql = "SELECT * FROM contraintes WHERE idProbleme = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, idProbleme);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Contrainte contrainte = new Contrainte();
            contrainte.setId(rs.getInt("id"));
            contrainte.setIdProbleme(rs.getInt("idProbleme"));
            contrainte.setTypeContrainte(rs.getString("typeContrainte"));
            contrainte.setSecondMembre(rs.getDouble("secondMembre"));
            liste.add(contrainte);
        }

        rs.close();
        ps.close();
        return liste;
    }

}