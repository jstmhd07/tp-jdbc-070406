
package sn.isep.isepcash;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class ConnexionBD {

    public static Connection obtenirConnexion() throws SQLException {
        ResourceBundle config = ResourceBundle.getBundle("db");

        String url = config.getString("db.url");
        String utilisateur = config.getString("db.user");
        String motDePasse = config.getString("db.password");

        return DriverManager.getConnection(url, utilisateur, motDePasse);
    }
}
