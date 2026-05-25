package com.club.admin;

import com.club.util.DbUtil;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import javax.swing.*;
import java.io.*;
import java.sql.*;

/**
 * Handler dédié à la gestion des importations atomiques (CSV / XLSX)
 * 处理原子化全量数据导入与清洗的业务句柄
 */
public class DataImportHandler {
    private final JFrame parentFrame;

    // 构造时传入父窗体，以便在导入结束后弹出提示框，或调用主窗体的刷新方法
    public DataImportHandler(JFrame parentFrame) {
        this.parentFrame = parentFrame;
    }

    public void executeImport(String clubPath, String licPath, String fedPath, JButton triggerButton, Runnable onSuccess) {
        // 1. 锁定前端触发按钮，防止二次点击
        triggerButton.setEnabled(false);
        triggerButton.setText("Importation en cours...");

        // 2. 启动异步后台线程
        SwingWorker<Void, String> worker = new SwingWorker<Void, String>() {
            @Override
            protected Void doInBackground() throws Exception {
                Connection conn = null;
                try {
                    conn = DbUtil.getConnection();
                    conn.setAutoCommit(false); // 开启事务保护

                    // 清理旧数据：先清外键依赖表(Level 2)，再清基础表(Level 1)
                    try (Statement stmt = conn.createStatement()) {
                        stmt.executeUpdate("DELETE FROM licence_stats");
                        stmt.executeUpdate("DELETE FROM club_stats");
                        stmt.executeUpdate("DELETE FROM geographies");
                        stmt.executeUpdate("DELETE FROM federations");
                    }

                    // 导入 Fédérations (XLSX)
                    importFederations(conn, fedPath);

                    // 导入 Clubs & Geographies (CSV)
                    importClubsAndGeographies(conn, clubPath);

                    // 导入 Licences 并进行动态 Melt 清洗 (CSV)
                    importLicencesWithMelt(conn, licPath);

                    // 均未报错则提交事务
                    conn.commit();

                } catch (Exception e) {
                    if (conn != null) {
                        try {
                            conn.rollback(); // 异常回滚，确保存储安全性
                        } catch (SQLException ex) {
                            ex.printStackTrace();
                        }
                    }
                    throw e;
                } finally {
                    if (conn != null) conn.close();
                }
                return null;
            }

            @Override
            protected void done() {
                // 恢复前端按钮状态
                triggerButton.setEnabled(true);
                triggerButton.setText("Lancer la mise à jour");
                try {
                    get(); // 检查是否有异常抛出
                    JOptionPane.showMessageDialog(parentFrame,
                            "Base de données mise à jour avec succès !",
                            "Succès", JOptionPane.INFORMATION_MESSAGE);

                    if (onSuccess != null) {
                        onSuccess.run(); // 执行成功后的回调（如清空文本框）
                    }
                } catch (Exception e) {
                    Throwable cause = e.getCause() != null ? e.getCause() : e;
                    JOptionPane.showMessageDialog(parentFrame,
                            "Échec de l'importation. Les anciennes données ont été restaurées.\nErreur : " + cause.getMessage(),
                            "Erreur d'importation", JOptionPane.ERROR_MESSAGE);
                    cause.printStackTrace();
                }
            }
        };
        worker.execute();
    }

    private void importFederations(Connection conn, String fedPath) throws Exception {
        String sql = "INSERT INTO federations (code_federation, libelle_federation) VALUES (?, ?)";
        try (FileInputStream fis = new FileInputStream(new File(fedPath));
             Workbook workbook = new XSSFWorkbook(fis);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            Sheet sheet = workbook.getSheetAt(0);
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;

                Cell cellCode = row.getCell(0);
                Cell cellLibelle = row.getCell(1);

                if (cellCode != null && cellLibelle != null) {
                    pstmt.setString(1, cellCode.toString().trim());
                    pstmt.setString(2, cellLibelle.toString().trim());
                    pstmt.addBatch();
                }
            }
            pstmt.executeBatch();
        }
    }

    private void importClubsAndGeographies(Connection conn, String clubPath) throws Exception {
        String sqlGeo = "INSERT IGNORE INTO geographies (code_commune, commune, code_qpv, nom_qpv, departement, region, statut_geo) VALUES (?, ?, ?, ?, ?, ?, ?)";
        String sqlClub = "INSERT INTO club_stats (code_commune, code_federation, total_actifs, total_general) VALUES (?, ?, ?, ?)";

        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(clubPath), "UTF-8"));
             PreparedStatement pstmtGeo = conn.prepareStatement(sqlGeo);
             PreparedStatement pstmtClub = conn.prepareStatement(sqlClub)) {

            String line = br.readLine(); // 跳过表头
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length < 15) continue;

                String codeCommune = parts[0].replace("\"", "").trim();

                pstmtGeo.setString(1, codeCommune);
                pstmtGeo.setString(2, parts[1].replace("\"", "").trim());
                pstmtGeo.setString(3, parts[2].replace("\"", "").trim());
                pstmtGeo.setString(4, parts[3].replace("\"", "").trim());
                pstmtGeo.setString(5, parts[4].replace("\"", "").trim());
                pstmtGeo.setString(6, parts[5].replace("\"", "").trim());
                pstmtGeo.setString(7, parts[6].replace("\"", "").trim());
                pstmtGeo.addBatch();

                pstmtClub.setString(1, codeCommune);
                pstmtClub.setString(2, parts[7].replace("\"", "").trim()); // code_federation
                pstmtClub.setInt(3, Integer.parseInt(parts[11].trim()));   // total_actifs (对应 CSV 第11列)
                pstmtClub.setInt(4, Integer.parseInt(parts[14].trim()));   // total_general (对应 CSV 第14列)
                pstmtClub.addBatch();
            }
            pstmtGeo.executeBatch();
            pstmtClub.executeBatch();
        }
    }

    private void importLicencesWithMelt(Connection conn, String licPath) throws Exception {
        String sql = "INSERT INTO licence_stats (code_commune, code_federation, sexe, tranche_age, nombre) VALUES (?, ?, ?, ?, ?)";

        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(licPath), "UTF-8"));
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            String headerLine = br.readLine();
            if (headerLine == null) throw new IOException("Fichier licence vide");

            String[] headers = headerLine.split(";");
            for (int i = 0; i < headers.length; i++) {
                headers[i] = headers[i].replace("\"", "").trim();
            }

            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length < 45) continue;

                String codeCommune = parts[0].replace("\"", "").trim();
                String codeFederation = parts[7].replace("\"", "").trim();

                // 宽表转窄表处理
                for (int i = 9; i <= 44; i++) {
                    String valStr = parts[i].trim();
                    if (valStr.isEmpty()) continue;

                    int nombre = Integer.parseInt(valStr);
                    if (nombre <= 0) continue; // 过滤人数为0的数据

                    String colHeader = headers[i];
                    String sexe = colHeader.startsWith("F") ? "F" : "H";

                    String trancheAge = "NR";
                    java.util.regex.Matcher matcher = java.util.regex.Pattern.compile("- (.*) ans").matcher(colHeader);
                    if (matcher.find()) {
                        trancheAge = matcher.group(1);
                    }

                    pstmt.setString(1, codeCommune);
                    pstmt.setString(2, codeFederation);
                    pstmt.setString(3, sexe);
                    pstmt.setString(4, trancheAge);
                    pstmt.setInt(5, nombre);
                    pstmt.addBatch();
                }
            }
            pstmt.executeBatch();
        }
    }
}
