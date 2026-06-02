package DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import connect.ConnexionMysql;
import model.*;

public class PhaseDAO {

    private Connection connection;

    public PhaseDAO() throws Exception {
        this.connection = ConnexionMysql.getConnection();
    }

    public void insert(Phase phase) throws Exception {
        String sql = "INSERT INTO phases(idProbleme, numeroPhase) VALUES (?, ?)";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, phase.getIdProbleme());
        ps.setInt(2, phase.getNumeroPhase());
        ps.executeUpdate();
        ps.close();
    }

    public Phase findById(int id) throws Exception {
        String sql = "SELECT * FROM phases WHERE id = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();
        Phase phase = null;

        if (rs.next()) {
            phase = new Phase();
            phase.setId(rs.getInt("id"));
            phase.setIdProbleme(rs.getInt("idProbleme"));
            phase.setNumeroPhase(rs.getInt("numeroPhase"));
        }

        rs.close();
        ps.close();
        return phase;
    }

    public List<Phase> findAll() throws Exception {
        List<Phase> liste = new ArrayList<>();
        String sql = "SELECT * FROM phases";
        Statement st = connection.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            Phase phase = new Phase();
            phase.setId(rs.getInt("id"));
            phase.setIdProbleme(rs.getInt("idProbleme"));
            phase.setNumeroPhase(rs.getInt("numeroPhase"));
            liste.add(phase);
        }

        rs.close();
        st.close();
        return liste;
    }

    public void update(Phase phase) throws Exception {
        String sql = "UPDATE phases SET idProbleme = ?, numeroPhase = ? WHERE id = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, phase.getIdProbleme());
        ps.setInt(2, phase.getNumeroPhase());
        ps.setInt(3, phase.getId());
        ps.executeUpdate();
        ps.close();
    }

    public void delete(int id) throws Exception {
        String sql = "DELETE FROM phases WHERE id = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        ps.close();
    }

    public List<Phase> findByIdProbleme(int idProbleme) throws Exception {
        List<Phase> liste = new ArrayList<>();
        String sql = "SELECT * FROM phases WHERE idProbleme = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, idProbleme);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Phase phase = new Phase();
            phase.setId(rs.getInt("id"));
            phase.setIdProbleme(rs.getInt("idProbleme"));
            phase.setNumeroPhase(rs.getInt("numeroPhase"));
            liste.add(phase);
        }

        rs.close();
        ps.close();
        return liste;
    }
}