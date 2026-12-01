package sn.isep.isepcash;

import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {

        GestionComptes gestion = new GestionComptes();

        try {
            gestion.supprimerCompte("CPT000001");

            System.out.println("Compte supprimé avec succès !");

            System.out.println("\nListe des comptes :");
            gestion.afficherComptes();

        } catch (SQLException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}