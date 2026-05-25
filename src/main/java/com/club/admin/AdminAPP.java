package com.club.admin;
import java.util.Optional;

import javax.swing.SwingUtilities;

import com.club.dao.UserDao;
import com.club.model.User;

public class AdminAPP {
    public static void main(String[] args) {
        System.out.println("--- Démarrage du Client Lourd Administrateur ---");
        
        // Tester la connexion à la base de données
        UserDao userDao = new UserDao();
        try {
            Optional<User> admin = userDao.findByIdentifier("admin@club.test");
            
            if (admin.isPresent()) {
                System.out.println("Connexion réussie ! Role : " + admin.get().getUserType());
                //Basculer vers le thread UI pour lancer la fenêtre
                SwingUtilities.invokeLater(() -> {
                    // Créer une instance du formulaire et passer l'e-mail de l'administrateur.
                    AdminDashboardForm dashboard = new AdminDashboardForm(admin.get().getEmail());
                    dashboard.setVisible(true);
                });
            } else {
                System.out.println("Utilisateur non trouvé.");
            }
        } catch (Exception e) {
            System.err.println("Erreur de connexion SQL : " + e.getMessage());
            System.err.println("Assurez-vous que le conteneur MySQL est bien lancé sur le port 3307.");
        }
    }
    
}
