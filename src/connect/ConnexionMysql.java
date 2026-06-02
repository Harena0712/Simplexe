package connect;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnexionMysql {

    private static final String HOST = "localhost";
    private static final int PORT = 3306;
    private static final String DBNAME = "simplexe";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    private static Connection conn = null;

    public static synchronized Connection getConnection() throws SQLException {

        try {
            // Chargement du driver MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");
            if (conn == null || conn.isClosed()) {
                String url = "jdbc:mysql://" + HOST + ":" + PORT + "/" + DBNAME + "?useSSL=false" + "&serverTimezone=UTC";
                conn = DriverManager.getConnection(url, USER, PASSWORD);
            }

            return conn;
        } catch (ClassNotFoundException e) {
            System.err.println("❌ Driver MySQL introuvable !");
            e.printStackTrace();
            return null;

        } catch (SQLException e) {
            System.err.println("❌ Erreur de connexion MySQL !");
            throw e;
        }
    }

    public static synchronized void fermerConnexion() {
        if (conn != null) {
            try {
                conn.close();
                conn = null;
            } catch (SQLException e) {
                System.err.println("Erreur lors de la fermeture : " + e.getMessage());
            }
        }
    }
}