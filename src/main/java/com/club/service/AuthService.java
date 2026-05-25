package com.club.service;

import java.sql.SQLException;
import java.util.Locale;
import java.util.Optional;

import org.mindrot.jbcrypt.BCrypt;

import com.club.dao.UserDao;
import com.club.model.User;

public class AuthService {

    private final UserDao userDao = new UserDao();

    public Optional<User> login(String email, String plainPassword) throws SQLException {
        if (email == null || plainPassword == null) {
            return Optional.empty();
        }
        String identifier = email.trim();
        if (identifier.isEmpty()) {
            return Optional.empty();
        }
        Optional<User> row = userDao.findByIdentifier(identifier);
        if (!row.isPresent()) {
            return Optional.empty();
        }
        User u = row.get();
        String storedPassword = u.getPasswordHash();
        if (storedPassword == null || storedPassword.isEmpty() || !isBcryptHash(storedPassword)) {
            return Optional.empty();
        }
        if (!BCrypt.checkpw(plainPassword, storedPassword)) {
            return Optional.empty();
        }
        return Optional.of(u);
    }

    /**
     * Pour inscription ou changement de mot de passe : stocker uniquement le hash.
     */
    public static String hashPassword(String plain) {
        return BCrypt.hashpw(plain, BCrypt.gensalt());
    }

    public Optional<User> register(String email, String plainPassword, String userType) throws SQLException {
        if (email == null || plainPassword == null || userType == null) {
            return Optional.empty();
        }
        String e = email.trim();
        String t = normalizeRole(userType);
        if (e.isEmpty() || plainPassword.isEmpty() || t.isEmpty()) {
            return Optional.empty();
        }
        if ("LICENCIE".equals(t) || "ADMIN".equals(t)) {
            return Optional.empty();
        }
        if (!("ELU".equals(t) || "RESPONSABLE_CLUB".equals(t))) {
            return Optional.empty();
        }
        if (userDao.findByIdentifier(e).isPresent()) {
            return Optional.empty();
        }
        String hash = hashPassword(plainPassword);
        long id = userDao.insert(e, hash, t);
        return Optional.of(new User(id, e, null, t));
    }

    public static String normalizeRole(String roleInput) {
        if (roleInput == null) {
            return "";
        }
        String normalized = roleInput.trim().toUpperCase(Locale.ROOT);
        if (normalized.isEmpty()) {
            return "";
        }
        switch (normalized) {
            case "ADMIN":
                return "ADMIN";
            case "ELU":
            case "OFFICIEL":
            case "GOUVERNEMENT":
            case "GOUV":
                return "ELU";
            case "RESPONSABLE_CLUB":
            case "CLUB":
            case "RESPONSABLE":
                return "RESPONSABLE_CLUB";
            case "LICENCIE":
            case "PUBLIC":
            case "PUBLIQUE":
            case "GRAND_PUBLIC":
                return "LICENCIE";
            default:
                return "";
        }
    }

    private static boolean isBcryptHash(String s) {
        return s.length() >= 4 && s.startsWith("$2");
    }
}
