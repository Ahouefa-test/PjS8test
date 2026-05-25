package com.club.admin;

import com.club.dao.UserDao;
import com.club.service.AuthService;
import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class AddUserHandler {
    private final AdminDashboardForm form;
    private final UserDao userDao;

    public AddUserHandler(AdminDashboardForm form, UserDao userDao) {
        this.form = form;
        this.userDao = userDao;
    }

    /**
     * 校验密码强度：12+ 字符, 1 大写, 1 数字, 1 特殊字符
     */
    public boolean validatePassword(String password) {
        String regex = "^(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{12,}$";
        return password.matches(regex);
    }

    public void executeAddUser(String email, String password, String role) {
        // 1. 基础校验
        if (email.isEmpty() || email.equals("xx@example.com") || password.isEmpty()) {
            JOptionPane.showMessageDialog(form, "Veuillez remplir tous les champs.");
            return;
        }
        // 2. 强度校验 (这是组员没写的，你得补上)
        if (!validatePassword(password)) {
            JOptionPane.showMessageDialog(form, "Le mot de passe doit contenir 12+ car., 1 Maj, 1 Chiffre, 1 Spécial.");
            return;
        }

        try {
            // 3. 检查用户是否已存在
            if (userDao.findByIdentifier(email).isPresent()) {
                JOptionPane.showMessageDialog(form, "Cet utilisateur existe déjà.");
                return;
            }

            // 4. 使用组员的 AuthService 进行加密并存库
            String hashedPassword = AuthService.hashPassword(password);
            String normalizedRole = AuthService.normalizeRole(role);

            userDao.insert(email, hashedPassword, normalizedRole);

            JOptionPane.showMessageDialog(form, "Utilisateur ajouté avec succès !");
            form.switchBackToUserList(); // 自定义方法回跳
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(form, "Erreur SQL : " + e.getMessage());
        }
    }
}
