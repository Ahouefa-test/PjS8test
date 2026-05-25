package com.club.controller;

import com.club.dao.ClassementDAO;
import com.club.model.ClassementStat;
import com.club.util.DbUtil;

import java.io.IOException;
import java.sql.Connection;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "ClassementServlet", urlPatterns = "/classement")
public class ClassementServlet extends HttpServlet {

    private static final String VIEW_CLASSEMENT = "/WEB-INF/views/classement.jsp";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try (Connection connection = DbUtil.getConnection()) {

            ClassementDAO dao = new ClassementDAO(connection);

            List<ClassementStat> classement = dao.getClassementCommunes();

            req.setAttribute("classement", classement);

            req.getRequestDispatcher(VIEW_CLASSEMENT)
                    .forward(req, resp);

        } catch (Exception e) {

            e.printStackTrace();

            req.setAttribute("error",
                    "Erreur lors du chargement du classement.");

            req.getRequestDispatcher(VIEW_CLASSEMENT)
                    .forward(req, resp);
        }
    }
}