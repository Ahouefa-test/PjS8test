/*package com.club.controller;

import com.club.dao.EluDAO;
import com.club.model.Elu;
import com.club.model.User;
import com.club.util.DbUtil;

import java.io.IOException;
import java.sql.Connection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet(name = "EluServlet", urlPatterns = "/elu")
public class EluServlet extends HttpServlet {

    private static final String VIEW_ELU = "/WEB-INF/views/Elu.jsp";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

         if (session == null || session.getAttribute("currentUser") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        User user = (User) session.getAttribute("currentUser");

        try (Connection connection = DbUtil.getConnection()) {

            EluDAO eluDAO = new EluDAO(connection);

            Elu elu = eluDAO.getEluByUtilisateurId((int) user.getId());

            if (elu == null) {
                resp.sendRedirect(req.getContextPath() + "/home");
                return;
            }

            req.setAttribute("elu", elu);
            req.setAttribute("user", user);

            req.getRequestDispatcher(VIEW_ELU).forward(req, resp);

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Erreur lors du chargement de l'espace élu.");
            req.getRequestDispatcher(VIEW_ELU).forward(req, resp);
        }
    }
}*/
package com.club.controller;

import com.club.dao.EluDAO;
import com.club.model.Elu;
import com.club.util.DbUtil;

import java.io.IOException;
import java.sql.Connection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "EluServlet", urlPatterns = "/elu")
public class EluServlet extends HttpServlet {

    private static final String VIEW_ELU = "/WEB-INF/views/Elu.jsp";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try (Connection connection = DbUtil.getConnection()) {

            EluDAO eluDAO = new EluDAO(connection);

            Elu elu = eluDAO.getEluByUtilisateurId(1);

            req.setAttribute("elu", elu);

            req.getRequestDispatcher(VIEW_ELU).forward(req, resp);

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Erreur lors du chargement de l'espace élu.");
            req.getRequestDispatcher(VIEW_ELU).forward(req, resp);
        }
    }
}