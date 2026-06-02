package DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.*;
import connect.ConnexionMysql;

public class ProblemeDAO {

    private Connection connection;

    public ProblemeDAO() throws Exception {
        this.connection = ConnexionMysql.getConnection();
    }

    // ======================
    // INSERT
    // ======================
    public void insert(Probleme probleme) throws Exception {
        String sql = "INSERT INTO problemes(typeOptimisation, nbVariables, nbContraintes) VALUES (?, ?, ?)";

        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setString(1, probleme.getTypeOptimisation());
        ps.setInt(2, probleme.getNbVariables());
        ps.setInt(3, probleme.getNbContraintes());

        ps.executeUpdate();
        ps.close();
    }

    // ======================
    // FIND BY ID
    // ======================
    public Probleme findById(int id) throws Exception {
        String sql = "SELECT * FROM problemes WHERE id = ?";

        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();
        Probleme probleme = null;

        if (rs.next()) {
            probleme = new Probleme();
            probleme.setId(rs.getInt("id"));
            probleme.setTypeOptimisation(rs.getString("typeOptimisation"));
            probleme.setNbVariables(rs.getInt("nbVariables"));
            probleme.setNbContraintes(rs.getInt("nbContraintes"));

            Timestamp dateCreation = rs.getTimestamp("dateCreation");
            if (dateCreation != null) {
                probleme.setDateCreation(dateCreation.toLocalDateTime());
            }
        }

        rs.close();
        ps.close();

        return probleme;
    }

    // ======================
    // FIND ALL
    // ======================
    public List<Probleme> findAll() throws Exception {
        List<Probleme> liste = new ArrayList<>();
        String sql = "SELECT * FROM problemes";
        Statement st = connection.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            Probleme probleme = new Probleme();
            probleme.setId(rs.getInt("id"));
            probleme.setTypeOptimisation(rs.getString("typeOptimisation"));
            probleme.setNbVariables(rs.getInt("nbVariables"));
            probleme.setNbContraintes(rs.getInt("nbContraintes"));

            Timestamp dateCreation = rs.getTimestamp("dateCreation");
            if (dateCreation != null) {
                probleme.setDateCreation(dateCreation.toLocalDateTime());
            }

            liste.add(probleme);
        }

        rs.close();
        st.close();

        return liste;
    }

    // ======================
    // UPDATE
    // ======================
    public void update(Probleme probleme) throws Exception {
        String sql = "UPDATE problemes SET typeOptimisation = ?, nbVariables = ?, nbContraintes = ? WHERE id = ?";

        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setString(1, probleme.getTypeOptimisation());
        ps.setInt(2, probleme.getNbVariables());
        ps.setInt(3, probleme.getNbContraintes());
        ps.setInt(4, probleme.getId());

        ps.executeUpdate();
        ps.close();
    }

    // ======================
    // DELETE
    // ======================
    public void delete(int id) throws Exception {
        String sql = "DELETE FROM problemes WHERE id = ?";

        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, id);

        ps.executeUpdate();
        ps.close();
    }
}