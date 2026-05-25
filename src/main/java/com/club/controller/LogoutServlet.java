package com.club.controller;

import java.io.IOException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet(name = "LogoutServlet", urlPatterns = "/logout")
/**
 * 中文：处理退出登录，请求到达时销毁会话并跳转到登录页。
 * Francais : Gere la deconnexion, invalide la session puis redirige vers la page de connexion.
 */
public class LogoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        // 中文：若会话存在则清理，避免残留登录状态。/ Francais : Invalide la session existante pour supprimer l'etat connecte.
        HttpSession s = req.getSession(false);
        if (s != null) {
            s.invalidate();
        }
        resp.sendRedirect(req.getContextPath() + "/login");
    }
}
