package DAO;

import java.sql.*;
import java.util.*;

import connect.ConnexionMysql;
import model.*;

public class CelluleTableauDAO {

    private Connection connection;

    public CelluleTableauDAO() throws Exception {
        this.connection = ConnexionMysql.getConnection();
    }

    public void insert(CelluleTableau celluleTableau) throws Exception {
        String sql = "INSERT INTO cellulesTableau(idTableauSimplexe, ligne, colonne, variableBase, nomVariable, valeur) VALUES (?, ?, ?, ?, ?, ?)";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, celluleTableau.getIdTableauSimplexe());
        ps.setInt(2, celluleTableau.getLigne());
        ps.setInt(3, celluleTableau.getColonne());
        ps.setString(4, celluleTableau.getVariableBase());
        ps.setString(5, celluleTableau.getNomVariable());
        ps.setDouble(6, celluleTableau.getValeur());
        ps.executeUpdate();
        ps.close();
    }

    public CelluleTableau findById(int id) throws Exception {
        String sql = "SELECT * FROM cellulesTableau WHERE id = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();
        CelluleTableau celluleTableau = null;

        if (rs.next()) {
            celluleTableau = new CelluleTableau();
            celluleTableau.setId(rs.getInt("id"));
            celluleTableau.setIdTableauSimplexe(rs.getInt("idTableauSimplexe"));
            celluleTableau.setLigne(rs.getInt("ligne"));
            celluleTableau.setColonne(rs.getInt("colonne"));
            celluleTableau.setVariableBase(rs.getString("variableBase"));
            celluleTableau.setNomVariable(rs.getString("nomVariable"));
            celluleTableau.setValeur(rs.getDouble("valeur"));
        }

        rs.close();
        ps.close();
        return celluleTableau;
    }

    public List<CelluleTableau> findAll() throws Exception {
        List<CelluleTableau> liste = new ArrayList<>();
        String sql = "SELECT * FROM cellulesTableau";
        Statement st = connection.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            CelluleTableau celluleTableau = new CelluleTableau();
            celluleTableau.setId(rs.getInt("id"));
            celluleTableau.setIdTableauSimplexe(rs.getInt("idTableauSimplexe"));
            celluleTableau.setLigne(rs.getInt("ligne"));
            celluleTableau.setColonne(rs.getInt("colonne"));
            celluleTableau.setVariableBase(rs.getString("variableBase"));
            celluleTableau.setNomVariable(rs.getString("nomVariable"));
            celluleTableau.setValeur(rs.getDouble("valeur"));
            liste.add(celluleTableau);
        }

        rs.close();
        st.close();
        return liste;
    }

    public void update(CelluleTableau celluleTableau) throws Exception {
        String sql = "UPDATE cellulesTableau SET idTableauSimplexe = ?, ligne = ?, colonne = ?, variableBase = ?, nomVariable = ?, valeur = ? WHERE id = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, celluleTableau.getIdTableauSimplexe());
        ps.setInt(2, celluleTableau.getLigne());
        ps.setInt(3, celluleTableau.getColonne());
        ps.setString(4, celluleTableau.getVariableBase());
        ps.setString(5, celluleTableau.getNomVariable());
        ps.setDouble(6, celluleTableau.getValeur());
        ps.setInt(7, celluleTableau.getId());
        ps.executeUpdate();
        ps.close();
    }

    public void delete(int id) throws Exception {
        String sql = "DELETE FROM cellulesTableau WHERE id = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        ps.close();
    }

    public List<CelluleTableau> findByLigneZ(int idTableau) throws Exception {
        List<CelluleTableau> liste = new ArrayList<>();
        String sql = "SELECT * FROM cellulesTableau WHERE variableBase = 'Z' AND idTableauSimplexe = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, idTableau);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            CelluleTableau celluleTableau = new CelluleTableau();
            celluleTableau.setId(rs.getInt("id"));
            celluleTableau.setIdTableauSimplexe(rs.getInt("idTableauSimplexe"));
            celluleTableau.setLigne(rs.getInt("ligne"));
            celluleTableau.setColonne(rs.getInt("colonne"));
            celluleTableau.setVariableBase(rs.getString("variableBase"));
            celluleTableau.setNomVariable(rs.getString("nomVariable"));
            celluleTableau.setValeur(rs.getDouble("valeur"));
            liste.add(celluleTableau);
        }

        rs.close();
        ps.close();
        return liste;
    }

    public List<CelluleTableau> findByLigneNonZ(int idTableau, int colonne) throws Exception {
        List<CelluleTableau> liste = new ArrayList<>();
        String sql = "SELECT * FROM cellulesTableau WHERE variableBase != 'Z' AND idTableauSimplexe = ? AND colonne = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, idTableau);
        ps.setInt(2, colonne);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            CelluleTableau celluleTableau = new CelluleTableau();
            celluleTableau.setId(rs.getInt("id"));
            celluleTableau.setIdTableauSimplexe(rs.getInt("idTableauSimplexe"));
            celluleTableau.setLigne(rs.getInt("ligne"));
            celluleTableau.setColonne(rs.getInt("colonne"));
            celluleTableau.setVariableBase(rs.getString("variableBase"));
            celluleTableau.setNomVariable(rs.getString("nomVariable"));
            celluleTableau.setValeur(rs.getDouble("valeur"));
            liste.add(celluleTableau);
        }

        rs.close();
        ps.close();
        return liste;
    }

    public List<Double> findSecondMembre(int idTableau) throws Exception {
        List<Double> liste = new ArrayList<>();
        String sql = "SELECT valeur FROM cellulesTableau WHERE variableBase != 'Z' AND idTableauSimplexe = ? AND nomVariable = 'b'";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, idTableau);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            liste.add(rs.getDouble("valeur"));
        }

        rs.close();
        ps.close();
        return liste;
    }

    public List<CelluleTableau> findByIdTableauSimplexe(int idTableau) throws Exception {
        List<CelluleTableau> liste = new ArrayList<>();
        String sql = "SELECT * FROM cellulesTableau WHERE idTableauSimplexe = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, idTableau);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            CelluleTableau celluleTableau = new CelluleTableau();
            celluleTableau.setId(rs.getInt("id"));
            celluleTableau.setIdTableauSimplexe(rs.getInt("idTableauSimplexe"));
            celluleTableau.setLigne(rs.getInt("ligne"));
            celluleTableau.setColonne(rs.getInt("colonne"));
            celluleTableau.setVariableBase(rs.getString("variableBase"));
            celluleTableau.setNomVariable(rs.getString("nomVariable"));
            celluleTableau.setValeur(rs.getDouble("valeur"));
            liste.add(celluleTableau);
        }

        rs.close();
        ps.close();
        return liste;
    }

    public Map<String, Double> findNomVariableValeurByIdTableau(int idTableau) throws Exception {
        Map<String, Double> map = new HashMap<>();
        String sql = "SELECT nomVariable, valeur FROM cellulesTableau WHERE idTableauSimplexe = ? AND nomVariable != 'b'";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, idTableau);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            map.put(rs.getString("nomVariable"), rs.getDouble("valeur"));
        }

        rs.close();
        ps.close();
        return map;
    }

    public Map<String, Double> findValeurbByVariableBase(int idTableau) throws Exception {
        Map<String, Double> map = new HashMap<>();
        String sql = "SELECT variableBase, valeur FROM cellulesTableau WHERE idTableauSimplexe = ? AND nomVariable = 'b'";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, idTableau);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            map.put(rs.getString("variableBase"), rs.getDouble("valeur"));
        }

        rs.close();
        ps.close();
        return map;
    }

    public List<String> findVariableBaseByIdTableau(int idTableau) throws Exception {
        List<String> liste = new ArrayList<>();
        String sql = "SELECT DISTINCT variableBase FROM cellulesTableau WHERE idTableauSimplexe = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, idTableau);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            liste.add(rs.getString("variableBase"));
        }

        rs.close();
        ps.close();
        return liste;
    }

    public List<CelluleTableau> findByIdTableauSimplexeWithoutA(int idTableau) throws Exception {
        List<CelluleTableau> liste = new ArrayList<>();
        String sql = "SELECT * FROM cellulesTableau WHERE idTableauSimplexe = ? AND nomVariable NOT LIKE 'a%'";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, idTableau);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            CelluleTableau celluleTableau = new CelluleTableau();
            celluleTableau.setId(rs.getInt("id"));
            celluleTableau.setIdTableauSimplexe(rs.getInt("idTableauSimplexe"));
            celluleTableau.setLigne(rs.getInt("ligne"));
            celluleTableau.setColonne(rs.getInt("colonne"));
            celluleTableau.setVariableBase(rs.getString("variableBase"));
            celluleTableau.setNomVariable(rs.getString("nomVariable"));
            celluleTableau.setValeur(rs.getDouble("valeur"));
            liste.add(celluleTableau);
        }

        rs.close();
        ps.close();
        return liste;
    }
}