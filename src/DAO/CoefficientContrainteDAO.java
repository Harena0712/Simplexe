package DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import connect.ConnexionMysql;
import model.*;

public class CoefficientContrainteDAO {

    private Connection connection;

    public CoefficientContrainteDAO() throws Exception {
        this.connection = ConnexionMysql.getConnection();
    }

    public void insert(CoefficientContrainte coefficientContrainte) throws Exception {
        String sql = "INSERT INTO coefficientsContraintes(idContrainte, indiceVariable, coefficient) VALUES (?, ?, ?)";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, coefficientContrainte.getIdContrainte());
        ps.setInt(2, coefficientContrainte.getIndiceVariable());
        ps.setDouble(3, coefficientContrainte.getCoefficient());
        ps.executeUpdate();
        ps.close();
    }

    public CoefficientContrainte findById(int id) throws Exception {
        String sql = "SELECT * FROM coefficientsContraintes WHERE id = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();
        CoefficientContrainte coefficientContrainte = null;

        if (rs.next()) {
            coefficientContrainte = new CoefficientContrainte();
            coefficientContrainte.setId(rs.getInt("id"));
            coefficientContrainte.setIdContrainte(rs.getInt("idContrainte"));
            coefficientContrainte.setIndiceVariable(rs.getInt("indiceVariable"));
            coefficientContrainte.setCoefficient(rs.getDouble("coefficient"));
        }

        rs.close();
        ps.close();
        return coefficientContrainte;
    }

    public List<CoefficientContrainte> findAll() throws Exception {
        List<CoefficientContrainte> liste = new ArrayList<>();
        String sql = "SELECT * FROM coefficientsContraintes";
        Statement st = connection.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            CoefficientContrainte coefficientContrainte = new CoefficientContrainte();
            coefficientContrainte.setId(rs.getInt("id"));
            coefficientContrainte.setIdContrainte(rs.getInt("idContrainte"));
            coefficientContrainte.setIndiceVariable(rs.getInt("indiceVariable"));
            coefficientContrainte.setCoefficient(rs.getDouble("coefficient"));
            liste.add(coefficientContrainte);
        }

        rs.close();
        st.close();
        return liste;
    }

    public void update(CoefficientContrainte coefficientContrainte) throws Exception {
        String sql = "UPDATE coefficientsContraintes SET idContrainte = ?, indiceVariable = ?, coefficient = ? WHERE id = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, coefficientContrainte.getIdContrainte());
        ps.setInt(2, coefficientContrainte.getIndiceVariable());
        ps.setDouble(3, coefficientContrainte.getCoefficient());
        ps.setInt(4, coefficientContrainte.getId());
        ps.executeUpdate();
        ps.close();
    }

    public void delete(int id) throws Exception {
        String sql = "DELETE FROM coefficientsContraintes WHERE id = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        ps.close();
    }

    public List<CoefficientContrainte> findByIdContrainte(int idContrainte) throws Exception {
        List<CoefficientContrainte> liste = new ArrayList<>();
        String sql = "SELECT * FROM coefficientsContraintes WHERE idContrainte = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, idContrainte);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            CoefficientContrainte coefficientContrainte = new CoefficientContrainte();
            coefficientContrainte.setId(rs.getInt("id"));
            coefficientContrainte.setIdContrainte(rs.getInt("idContrainte"));
            coefficientContrainte.setIndiceVariable(rs.getInt("indiceVariable"));
            coefficientContrainte.setCoefficient(rs.getDouble("coefficient"));
            liste.add(coefficientContrainte);
        }

        rs.close();
        ps.close();
        return liste;
    }
}