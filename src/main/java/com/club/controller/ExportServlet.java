package com.club.controller;

import com.club.util.DbUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "ExportServlet", urlPatterns = "/export")
public class ExportServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        resp.setHeader("Content-Disposition", "attachment; filename=licence_stats.xlsx");

        try (Connection connection = DbUtil.getConnection();
                Workbook workbook = new XSSFWorkbook()) {

            Sheet sheet = workbook.createSheet("Licenciés");

            Row header = sheet.createRow(0);
            header.createCell(0).setCellValue("ID");
            header.createCell(1).setCellValue("Code commune");
            header.createCell(2).setCellValue("Code fédération");
            header.createCell(3).setCellValue("Sexe");
            header.createCell(4).setCellValue("Tranche âge");
            header.createCell(5).setCellValue("Nombre");

            String sql = """
                        SELECT id, code_commune, code_federation, sexe, tranche_age, nombre
                        FROM licence_stats
                        LIMIT 1000
                    """;

            try (PreparedStatement ps = connection.prepareStatement(sql);
                    ResultSet rs = ps.executeQuery()) {

                int rowIndex = 1;

                while (rs.next()) {
                    Row row = sheet.createRow(rowIndex++);

                    row.createCell(0).setCellValue(rs.getInt("id"));
                    row.createCell(1).setCellValue(rs.getString("code_commune"));
                    row.createCell(2).setCellValue(rs.getString("code_federation"));
                    row.createCell(3).setCellValue(rs.getString("sexe"));
                    row.createCell(4).setCellValue(rs.getString("tranche_age"));
                    row.createCell(5).setCellValue(rs.getInt("nombre"));
                }
            }

            for (int i = 0; i < 6; i++) {
                sheet.autoSizeColumn(i);
            }

            workbook.write(resp.getOutputStream());

        } catch (Exception e) {
            e.printStackTrace();
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Erreur lors de l'export XLSX");
        }
    }
}