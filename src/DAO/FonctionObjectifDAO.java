package DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import connect.ConnexionMysql;
import model.*;

public class FonctionObjectifDAO {

    private Connection connection;

    public FonctionObjectifDAO() throws Exception {
        this.connection = ConnexionMysql.getConnection();
    }

    public void insert(FonctionObjectif fonctionObjectif) throws Exception {
        String sql = "INSERT INTO fonctionObjectif(idProbleme, indiceVariable, coefficient) VALUES (?, ?, ?)";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, fonctionObjectif.getIdProbleme());
        ps.setInt(2, fonctionObjectif.getIndiceVariable());
        ps.setDouble(3, fonctionObjectif.getCoefficient());
        ps.executeUpdate();
        ps.close();
    }

    public FonctionObjectif findById(int id) throws Exception {
        String sql = "SELECT * FROM fonctionObjectif WHERE id = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();
        FonctionObjectif fonctionObjectif = null;

        if (rs.next()) {
            fonctionObjectif = new FonctionObjectif();
            fonctionObjectif.setId(rs.getInt("id"));
            fonctionObjectif.setIdProbleme(rs.getInt("idProbleme"));
            fonctionObjectif.setIndiceVariable(rs.getInt("indiceVariable"));
            fonctionObjectif.setCoefficient(rs.getDouble("coefficient"));
        }

        rs.close();
        ps.close();
        return fonctionObjectif;
    }

    public List<FonctionObjectif> findAll() throws Exception {
        List<FonctionObjectif> liste = new ArrayList<>();
        String sql = "SELECT * FROM fonctionObjectif";
        Statement st = connection.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            FonctionObjectif fonctionObjectif = new FonctionObjectif();
            fonctionObjectif.setId(rs.getInt("id"));
            fonctionObjectif.setIdProbleme(rs.getInt("idProbleme"));
            fonctionObjectif.setIndiceVariable(rs.getInt("indiceVariable"));
            fonctionObjectif.setCoefficient(rs.getDouble("coefficient"));
            liste.add(fonctionObjectif);
        }

        rs.close();
        st.close();
        return liste;
    }

    public void update(FonctionObjectif fonctionObjectif) throws Exception {
        String sql = "UPDATE fonctionObjectif SET idProbleme = ?, indiceVariable = ?, coefficient = ? WHERE id = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, fonctionObjectif.getIdProbleme());
        ps.setInt(2, fonctionObjectif.getIndiceVariable());
        ps.setDouble(3, fonctionObjectif.getCoefficient());
        ps.setInt(4, fonctionObjectif.getId());
        ps.executeUpdate();
        ps.close();
    }

    public void delete(int id) throws Exception {
        String sql = "DELETE FROM fonctionObjectif WHERE id = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        ps.close();
    }

    public List<FonctionObjectif> findByIdProbleme(int idProbleme) throws Exception {
        List<FonctionObjectif> liste = new ArrayList<>();
        String sql = "SELECT * FROM fonctionObjectif WHERE idProbleme = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, idProbleme);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            FonctionObjectif fonctionObjectif = new FonctionObjectif();
            fonctionObjectif.setId(rs.getInt("id"));
            fonctionObjectif.setIdProbleme(rs.getInt("idProbleme"));
            fonctionObjectif.setIndiceVariable(rs.getInt("indiceVariable"));
            fonctionObjectif.setCoefficient(rs.getDouble("coefficient"));
            liste.add(fonctionObjectif);
        }

        rs.close();
        ps.close();
        return liste;
    }
}