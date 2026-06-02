package DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import connect.ConnexionMysql;
import model.*;

public class SolutionOptimaleDAO {

    private Connection connection;

    public SolutionOptimaleDAO() throws Exception {
        this.connection = ConnexionMysql.getConnection();
    }

    public void insert(SolutionOptimale solutionOptimale) throws Exception {
        String sql = "INSERT INTO solutionOptimale(idProbleme, valeurObjectif, statut) VALUES (?, ?, ?)";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, solutionOptimale.getIdProbleme());
        if (solutionOptimale.getValeurObjectif() != null) {
            ps.setDouble(2, solutionOptimale.getValeurObjectif());
        } else {
            ps.setNull(2, Types.DECIMAL);
        }
        ps.setString(3, solutionOptimale.getStatut());
        ps.executeUpdate();
        ps.close();
    }

    public SolutionOptimale findById(int id) throws Exception {
        String sql = "SELECT * FROM solutionOptimale WHERE id = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();
        SolutionOptimale solutionOptimale = null;

        if (rs.next()) {
            solutionOptimale = new SolutionOptimale();
            solutionOptimale.setId(rs.getInt("id"));
            solutionOptimale.setIdProbleme(rs.getInt("idProbleme"));
            solutionOptimale.setValeurObjectif(rs.getDouble("valeurObjectif"));
            solutionOptimale.setStatut(rs.getString("statut"));
        }

        rs.close();
        ps.close();
        return solutionOptimale;
    }

    public List<SolutionOptimale> findAll() throws Exception {
        List<SolutionOptimale> liste = new ArrayList<>();
        String sql = "SELECT * FROM solutionOptimale";
        Statement st = connection.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            SolutionOptimale solutionOptimale = new SolutionOptimale();
            solutionOptimale.setId(rs.getInt("id"));
            solutionOptimale.setIdProbleme(rs.getInt("idProbleme"));
            solutionOptimale.setValeurObjectif(rs.getDouble("valeurObjectif"));
            solutionOptimale.setStatut(rs.getString("statut"));
            liste.add(solutionOptimale);
        }

        rs.close();
        st.close();
        return liste;
    }

    public void update(SolutionOptimale solutionOptimale) throws Exception {
        String sql = "UPDATE solutionOptimale SET idProbleme = ?, valeurObjectif = ?, statut = ? WHERE id = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, solutionOptimale.getIdProbleme());
        if (solutionOptimale.getValeurObjectif() != null) {
            ps.setDouble(2, solutionOptimale.getValeurObjectif());
        } else {
            ps.setNull(2, Types.DECIMAL);
        }
        ps.setString(3, solutionOptimale.getStatut());
        ps.setInt(4, solutionOptimale.getId());
        ps.executeUpdate();
        ps.close();
    }

    public void delete(int id) throws Exception {
        String sql = "DELETE FROM solutionOptimale WHERE id = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        ps.close();
    }

    public SolutionOptimale findByIdProbleme(int idProbleme) throws Exception {
        String sql = "SELECT * FROM solutionOptimale WHERE idProbleme = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, idProbleme);

        ResultSet rs = ps.executeQuery();
        SolutionOptimale solutionOptimale = null;

        if (rs.next()) {
            solutionOptimale = new SolutionOptimale();
            solutionOptimale.setId(rs.getInt("id"));
            solutionOptimale.setIdProbleme(rs.getInt("idProbleme"));
            solutionOptimale.setValeurObjectif(rs.getDouble("valeurObjectif"));
            solutionOptimale.setStatut(rs.getString("statut"));
        }

        rs.close();
        ps.close();
        return solutionOptimale;
    }
}