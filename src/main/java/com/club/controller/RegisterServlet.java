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


@WebServlet(name = "RegisterServlet", urlPatterns = "/register")
/**
 * 中文：处理注册请求，执行基础校验、创建账户并记录审计日志。
 * Francais : Gere l'inscription, applique les validations, cree le compte et journalise l'action.
 */
public class RegisterServlet extends HttpServlet {

    private final AuthService authService = new AuthService();
    private final JournauxAccesDao journauxAccesDao = new JournauxAccesDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.sendRedirect(req.getContextPath() + "/inscription.html");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 中文：读取注册表单并准备审计字段。/ Francais : Lit le formulaire d'inscription et prepare les champs d'audit.
        req.setCharacterEncoding("UTF-8");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String confirmPassword = req.getParameter("confirmPassword");
        String userType = req.getParameter("userType");
        String ip = ClientIpUtil.resolve(req);
        String identifiantPourJournal = email == null ? null : email.trim();

        try {
            if (!"1".equals(req.getParameter("acceptLegal"))) {
                // 中文：校验失败时写注册访问日志（ECHEC）。/ Francais : En cas d'echec de validation, journalise l'inscription (ECHEC).
                journaliserInscription(ip, identifiantPourJournal, "ECHEC", "CONSENTEMENT_NON_ACCEPTE");
                resp.sendRedirect(req.getContextPath() + "/inscription.html?error=legal");
                return;
            }
            if (password == null || !password.equals(confirmPassword)) {
                journaliserInscription(ip, identifiantPourJournal, "ECHEC", "MOTS_DE_PASSE_DIFFERENTS");
                resp.sendRedirect(req.getContextPath() + "/inscription.html?error=pwd");
                return;
            }
            String normalized = AuthService.normalizeRole(userType);
            if ("LICENCIE".equals(normalized) || "ADMIN".equals(normalized)) {
                journaliserInscription(ip, identifiantPourJournal, "ECHEC", "TYPE_GRAND_PUBLIC");
                resp.sendRedirect(req.getContextPath() + "/inscription.html?error=public");
                return;
            }
            Optional<User> created = authService.register(email, password, userType);
            if (!created.isPresent()) {
                // 中文：注册未创建成功时记录失败日志。/ Francais : Si le compte n'est pas cree, enregistre un log d'echec.
                journaliserInscription(ip, identifiantPourJournal, "ECHEC", "INSCRIPTION_INVALIDE");
                resp.sendRedirect(req.getContextPath() + "/inscription.html?error=invalid");
                return;
            }
            // 中文：注册成功后记录访问日志（SUCCES）。/ Francais : Apres creation du compte, journalise le succes.
            journaliserInscription(ip, identifiantPourJournal, "SUCCES", null);
            HttpSession session = req.getSession(true);
            session.setAttribute("currentUser", created.get());
            resp.sendRedirect(req.getContextPath() + resolveTargetByUserType(created.get().getUserType()));
        } catch (Exception e) {
            try {
                // 中文：异常路径也写日志并附错误摘要。/ Francais : La voie d'exception est aussi journalisee avec le resume d'erreur.
                journaliserInscription(ip, identifiantPourJournal, "ECHEC", JournalDetailsUtil.resumeErreur(e));
            } catch (Exception logEx) {
                log("journaux_acces inscription ECHEC + erreur journal", logEx);
            }
            throw new ServletException("Erreur d'inscription", e);
        }
    }

    private void journaliserInscription(String ip, String identifiant, String statut, String details) {
        try {
            // 中文：最终落库到 journaux_acces（type_action = INSCRIPTION）。/ Francais : Ecriture finale dans journaux_acces (type_action = INSCRIPTION).
            journauxAccesDao.enregistrer(ip, identifiant, "INSCRIPTION", statut, details);
        } catch (Exception e) {
            log("Impossible d'écrire dans journaux_acces (inscription)", e);
        }
    }

    private String resolveTargetByUserType(String userType) {
        // 中文：注册成功后按角色重定向。/ Francais : Redirige apres inscription selon le role.
        String role = AuthService.normalizeRole(userType);
        if ("ELU".equals(role)) {
            return "/elu.html";
        }
        if ("RESPONSABLE_CLUB".equals(role)) {
            return "/rep_club.html";
        }
        return "/public.html";
    }
}

