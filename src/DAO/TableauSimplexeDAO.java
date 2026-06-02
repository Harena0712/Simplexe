package DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import connect.ConnexionMysql;
import model.*;

public class TableauSimplexeDAO {

    private Connection connection;

    public TableauSimplexeDAO() throws Exception {
        this.connection = ConnexionMysql.getConnection();
    }

    public void insert(TableauSimplexe tableauSimplexe) throws Exception {
        String sql = "INSERT INTO tableauxSimplexe(idPhase, numeroIteration, variableEntrante, variableSortante, pivot, valeurZ) VALUES (?, ?, ?, ?, ?, ?)";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, tableauSimplexe.getIdPhase());
        ps.setInt(2, tableauSimplexe.getNumeroIteration());
        ps.setString(3, tableauSimplexe.getVariableEntrante());
        ps.setString(4, tableauSimplexe.getVariableSortante());
        if (tableauSimplexe.getPivot() != null) {
            ps.setDouble(5, tableauSimplexe.getPivot());
        } else {
            ps.setNull(5, Types.DECIMAL);
        }
        if (tableauSimplexe.getValeurZ() != null) {
            ps.setDouble(6, tableauSimplexe.getValeurZ());
        } else {
            ps.setNull(6, Types.DECIMAL);
        }
        ps.executeUpdate();
        ps.close();
    }

    public TableauSimplexe findById(int id) throws Exception {
        String sql = "SELECT * FROM tableauxSimplexe WHERE id = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();
        TableauSimplexe tableauSimplexe = null;

        if (rs.next()) {
            tableauSimplexe = new TableauSimplexe();
            tableauSimplexe.setId(rs.getInt("id"));
            tableauSimplexe.setIdPhase(rs.getInt("idPhase"));
            tableauSimplexe.setNumeroIteration(rs.getInt("numeroIteration"));
            tableauSimplexe.setVariableEntrante(rs.getString("variableEntrante"));
            tableauSimplexe.setVariableSortante(rs.getString("variableSortante"));
            tableauSimplexe.setPivot(rs.getDouble("pivot"));
            tableauSimplexe.setValeurZ(rs.getDouble("valeurZ"));
        }

        rs.close();
        ps.close();
        return tableauSimplexe;
    }

    public List<TableauSimplexe> findAll() throws Exception {
        List<TableauSimplexe> liste = new ArrayList<>();
        String sql = "SELECT * FROM tableauxSimplexe";
        Statement st = connection.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            TableauSimplexe tableauSimplexe = new TableauSimplexe();
            tableauSimplexe.setId(rs.getInt("id"));
            tableauSimplexe.setIdPhase(rs.getInt("idPhase"));
            tableauSimplexe.setNumeroIteration(rs.getInt("numeroIteration"));
            tableauSimplexe.setVariableEntrante(rs.getString("variableEntrante"));
            tableauSimplexe.setVariableSortante(rs.getString("variableSortante"));
            tableauSimplexe.setPivot(rs.getDouble("pivot"));
            tableauSimplexe.setValeurZ(rs.getDouble("valeurZ"));
            liste.add(tableauSimplexe);
        }

        rs.close();
        st.close();
        return liste;
    }

    public void update(TableauSimplexe tableauSimplexe) throws Exception {
        String sql = "UPDATE tableauxSimplexe SET idPhase = ?, numeroIteration = ?, variableEntrante = ?, variableSortante = ?, pivot = ?, valeurZ = ? WHERE id = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, tableauSimplexe.getIdPhase());
        ps.setInt(2, tableauSimplexe.getNumeroIteration());
        ps.setString(3, tableauSimplexe.getVariableEntrante());
        ps.setString(4, tableauSimplexe.getVariableSortante());
        if (tableauSimplexe.getPivot() != null) {
            ps.setDouble(5, tableauSimplexe.getPivot());
        } else {
            ps.setNull(5, Types.DECIMAL);
        }
        if (tableauSimplexe.getValeurZ() != null) {
            ps.setDouble(6, tableauSimplexe.getValeurZ());
        } else {
            ps.setNull(6, Types.DECIMAL);
        }
        ps.setInt(7, tableauSimplexe.getId());
        ps.executeUpdate();
        ps.close();
    }

    public void delete(int id) throws Exception {
        String sql = "DELETE FROM tableauxSimplexe WHERE id = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        ps.close();
    }

    public List<TableauSimplexe> findByIdPhase(int idPhase) throws Exception {
        List<TableauSimplexe> liste = new ArrayList<>();
        String sql = "SELECT * FROM tableauxSimplexe WHERE idPhase = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, idPhase);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            TableauSimplexe tableauSimplexe = new TableauSimplexe();
            tableauSimplexe.setId(rs.getInt("id"));
            tableauSimplexe.setIdPhase(rs.getInt("idPhase"));
            tableauSimplexe.setNumeroIteration(rs.getInt("numeroIteration"));
            tableauSimplexe.setVariableEntrante(rs.getString("variableEntrante"));
            tableauSimplexe.setVariableSortante(rs.getString("variableSortante"));
            tableauSimplexe.setPivot(rs.getDouble("pivot"));
            tableauSimplexe.setValeurZ(rs.getDouble("valeurZ"));
            liste.add(tableauSimplexe);
        }

        rs.close();
        ps.close();
        return liste;
    }

    public TableauSimplexe findByIdPhaseNumeroiteraion(int idPhase, int numeroIteration) throws Exception {
        String sql = "SELECT * FROM tableauxSimplexe WHERE idPhase = ? AND numeroIteration = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, idPhase);
        ps.setInt(2, numeroIteration);
        ResultSet rs = ps.executeQuery();
        TableauSimplexe tableauSimplexe = null;

        if (rs.next()) {
            tableauSimplexe = new TableauSimplexe();
            tableauSimplexe.setId(rs.getInt("id"));
            tableauSimplexe.setIdPhase(rs.getInt("idPhase"));
            tableauSimplexe.setNumeroIteration(rs.getInt("numeroIteration"));
            tableauSimplexe.setVariableEntrante(rs.getString("variableEntrante"));
            tableauSimplexe.setVariableSortante(rs.getString("variableSortante"));
            tableauSimplexe.setPivot(rs.getDouble("pivot"));
            tableauSimplexe.setValeurZ(rs.getDouble("valeurZ"));
        }

        rs.close();
        ps.close();
        return tableauSimplexe;
    }
}