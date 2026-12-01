
package sn.isep.isepcash;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;

public class GestionComptes {

    public void ajouterCompte(Compte compte) throws SQLException {
        Connection connexion = ConnexionBD.obtenirConnexion();
        Statement statement = connexion.createStatement();

        String sql = "INSERT INTO compte VALUES ('"
                + compte.getNumero() + "', '"
                + compte.getTitulaire() + "', '"
                + compte.getType() + "', "
                + compte.getSolde() + ")";

        statement.executeUpdate(sql);

        statement.close();
        connexion.close();
    }

    public void afficherComptes() throws SQLException {
        Connection connexion = ConnexionBD.obtenirConnexion();
        Statement statement = connexion.createStatement();

        ResultSet resultat = statement.executeQuery("SELECT * FROM compte");

        while (resultat.next()) {
            System.out.println(
                resultat.getString("numero") + " | "
                + resultat.getString("titulaire") + " | "
                + resultat.getString("type") + " | "
                + resultat.getLong("solde")
            );
        }

        resultat.close();
        statement.close();
        connexion.close();
    }

    public void modifierSolde(String numero, long nouveauSolde) throws SQLException {
        Connection connexion = ConnexionBD.obtenirConnexion();
        Statement statement = connexion.createStatement();

        String sql = "UPDATE compte SET solde = "
                + nouveauSolde + " WHERE numero = '" + numero + "'";

        statement.executeUpdate(sql);

        statement.close();
        connexion.close();
    }

    public void supprimerCompte(String numero) throws SQLException {
        Connection connexion = ConnexionBD.obtenirConnexion();
        Statement statement = connexion.createStatement();

        String sql = "DELETE FROM compte WHERE numero = '" + numero + "'";

        statement.executeUpdate(sql);

        statement.close();
        connexion.close();
    }
}
