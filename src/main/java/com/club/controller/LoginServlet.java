package com.club.controller;

import java.io.IOException;
import java.util.Optional;

import com.club.dao.JournauxAccesDao;
import com.club.model.User;
import com.club.service.AuthService;
import com.club.util.ClientIpUtil;
import com.club.util.JournalDetailsUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet(name = "LoginServlet", urlPatterns = "/login")
/**
 * 中文：处理登录请求，校验凭据后写入会话并记录访问日志。
 * Francais : Traite la connexion, verifie les identifiants, cree la session et
 * journalise l'acces.
 */
public class LoginServlet extends HttpServlet {

    private final AuthService authService = new AuthService();
    private final JournauxAccesDao journauxAccesDao = new JournauxAccesDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.sendRedirect(req.getContextPath() + "/connexion.html");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 中文：读取登录参数并解析客户端 IP。/ Francais : Lit les parametres de connexion et resolve
        // l'IP cliente.
        req.setCharacterEncoding("UTF-8");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String ip = ClientIpUtil.resolve(req);
        String identifiantPourJournal = email == null ? null : email.trim();

        try {
            Optional<User> user = authService.login(email, password);
            if (!user.isPresent()) {
                // 中文：登录失败也写入访问日志（ECHEC）。/ Francais : En cas d'echec, ecrit aussi un log d'acces
                // (ECHEC).
                journaliserConnexion(ip, identifiantPourJournal, "ECHEC", null);
                resp.sendRedirect(req.getContextPath() + "/connexion.html?error=1");
                return;
            }
            User authenticated = user.get();
            // 中文：登录成功写入访问日志（SUCCES）。/ Francais : En cas de succes, journalise l'acces
            // (SUCCES).
            journaliserConnexion(ip, identifiantPourJournal, "SUCCES", null);
            User sessionUser = new User(authenticated.getId(), authenticated.getEmail(), null,
                    authenticated.getUserType());
            HttpSession session = req.getSession(true);
            session.setAttribute("currentUser", sessionUser);
            resp.sendRedirect(req.getContextPath() + resolveTargetByUserType(authenticated.getUserType()));
        } catch (Exception e) {
            try {
                // 中文：异常分支同样写日志，details 记录错误摘要。/ Francais : Branche d'exception aussi
                // journalisee avec un resume d'erreur.
                journaliserConnexion(ip, identifiantPourJournal, "ECHEC", JournalDetailsUtil.resumeErreur(e));
            } catch (Exception logEx) {
                log("journaux_acces ECHEC + erreur journal", logEx);
            }
            throw new ServletException("Erreur d'authentification", e);
        }
    }

    private void journaliserConnexion(String ip, String identifiant, String statut, String details) {
        try {
            // 中文：最终落库到 journaux_acces。/ Francais : Ecriture finale en base dans
            // journaux_acces.
            journauxAccesDao.enregistrerConnexion(ip, identifiant, statut, details);
        } catch (Exception e) {
            log("Impossible d'écrire dans journaux_acces", e);
        }
    }

    private String resolveTargetByUserType(String userType) {
        String role = AuthService.normalizeRole(userType);
        if ("ADMIN".equals(role)) {
            return "/admin.html";
        }
        if ("ELU".equals(role)) {
            return "/elu.html";
        }
        if ("RESPONSABLE_CLUB".equals(role)) {
            return "/rep_club.html";
        }
        return "/public.html";
    }
}
