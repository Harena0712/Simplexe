package DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import connect.ConnexionMysql;
import model.*;

public class SolutionVariableDAO {

    private Connection connection;

    public SolutionVariableDAO() throws Exception {
        this.connection = ConnexionMysql.getConnection();
    }

    public void insert(SolutionVariable solutionVariable) throws Exception {
        String sql = "INSERT INTO solutionsVariables(idProbleme, nomVariable, valeur) VALUES (?, ?, ?)";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, solutionVariable.getIdProbleme());
        ps.setString(2, solutionVariable.getNomVariable());
        ps.setDouble(3, solutionVariable.getValeur());
        ps.executeUpdate();
        ps.close();
    }

    public SolutionVariable findById(int id) throws Exception {
        String sql = "SELECT * FROM solutionsVariables WHERE id = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();
        SolutionVariable solutionVariable = null;

        if (rs.next()) {
            solutionVariable = new SolutionVariable();
            solutionVariable.setId(rs.getInt("id"));
            solutionVariable.setIdProbleme(rs.getInt("idProbleme"));
            solutionVariable.setNomVariable(rs.getString("nomVariable"));
            solutionVariable.setValeur(rs.getDouble("valeur"));
        }

        rs.close();
        ps.close();
        return solutionVariable;
    }

    public List<SolutionVariable> findAll() throws Exception {
        List<SolutionVariable> liste = new ArrayList<>();
        String sql = "SELECT * FROM solutionsVariables";
        Statement st = connection.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            SolutionVariable solutionVariable = new SolutionVariable();
            solutionVariable.setId(rs.getInt("id"));
            solutionVariable.setIdProbleme(rs.getInt("idProbleme"));
            solutionVariable.setNomVariable(rs.getString("nomVariable"));
            solutionVariable.setValeur(rs.getDouble("valeur"));
            liste.add(solutionVariable);
        }

        rs.close();
        st.close();
        return liste;
    }

    public void update(SolutionVariable solutionVariable) throws Exception {
        String sql = "UPDATE solutionsVariables SET idProbleme = ?, nomVariable = ?, valeur = ? WHERE id = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, solutionVariable.getIdProbleme());
        ps.setString(2, solutionVariable.getNomVariable());
        ps.setDouble(3, solutionVariable.getValeur());
        ps.setInt(4, solutionVariable.getId());
        ps.executeUpdate();
        ps.close();
    }

    public void delete(int id) throws Exception {
        String sql = "DELETE FROM solutionsVariables WHERE id = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        ps.close();
    }

    public List<SolutionVariable> findByIdProbleme(int idProbleme) throws Exception {
        List<SolutionVariable> liste = new ArrayList<>();
        String sql = "SELECT * FROM solutionsVariables WHERE idProbleme = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, idProbleme);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            SolutionVariable solutionVariable = new SolutionVariable();
            solutionVariable.setId(rs.getInt("id"));
            solutionVariable.setIdProbleme(rs.getInt("idProbleme"));
            solutionVariable.setNomVariable(rs.getString("nomVariable"));
            solutionVariable.setValeur(rs.getDouble("valeur"));
            liste.add(solutionVariable);
        }

        rs.close();
        ps.close();
        return liste;
    }
}