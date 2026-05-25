package com.club.admin;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.*;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import javax.swing.table.DefaultTableModel;

import com.club.dao.*;
import com.club.model.DashboardEluData;
import com.club.model.User;
import com.club.service.AuthService;
import com.club.util.DbUtil;
import com.intellij.uiDesigner.core.GridConstraints;
import com.intellij.uiDesigner.core.GridLayoutManager;
import com.intellij.uiDesigner.core.Spacer;

public class AdminDashboardForm extends JFrame {
    // region UI Components
    private JLabel welcomeLabel;
    private JPanel rootPanel;
    private JLabel lblBienvenue;
    private JLabel lblAdminName;
    private JButton btnDeconnexion;
    private JButton btnGestionUtilisateurs;
    private JButton btnConsulterLogs;
    private JButton btnVoirStatistiques;
    private JPanel pnlNavigation;
    private JPanel pnlEtat;
    private JPanel pnlContenu;
    private JPanel pnlUsers;
    private JPanel pnlLogs;
    private JPanel pnlStats;
    private JPanel pnlBottomRow;
    private JLabel lblDateCourante;
    private JPanel pnlTopRow;
    private JPanel pnlUsersTop;
    private JPanel pnlRechercheUser;
    private JTextField txtRechercheUser;
    private JButton btnRechercher;
    private JLabel lblFiltreRole;
    private JComboBox cbRoleFiltre;
    private JButton btnAppliquerFiltre;
    private JScrollPane spUsers;
    private JTable tblUsers;
    private JPanel pnlUsersBottom;
    private JButton btnModifierUser;
    private JButton btnSupprimerUser;
    private JPanel pnlAddUser;
    private JLabel lblIdentifiant;
    private JLabel lblMDP;
    private JLabel lblRole;
    private JPasswordField txtMDP;
    private JTextField txtIdentifiant;
    private JComboBox cbRole;
    private JButton btnEnregistrer;
    private JButton btnAnnuler;
    private JPanel pnlLogsFilter;
    private JTextField txtDate;
    private JButton btnFiltrerDate;
    private JTextField txtIP;
    private JButton btnRechercherIP;
    private JLabel lblDateRecherche;
    private JLabel lblIP;
    private JScrollPane spLogs;
    private JPanel pnlPagination;
    private JTable table1;
    private JButton btnPrecedentLogs;
    private JButton btnSuivantLogs;
    private JComboBox cbLignesParPageLogs;
    private JLabel lblPageInfoLogs;
    private JLabel lblRechercherUser;
    private JPanel pnlPaginationUser;
    private JPanel pnlCRUDUser;
    private JButton btnPrecedentUser;
    private JLabel lblPageInfoUser;
    private JButton btnSuivantUser;
    private JComboBox cbLignesParPageUser;
    private JButton btnAppliquerPageLogs;
    private JButton btnAppliquerPageUser;
    private JButton btnAjouterUser;
    private JButton btnTogglePassword;
    private JPanel pnlIdentifiant;
    private JPanel pnlMDP;
    private JPanel pnlRole;
    private JPanel pnlAddUserButtom;
    private JButton btnImportCSV;
    private JPanel pnlImportCSV;
    private JButton btnManageActivities;
    private JPanel pnlActivities;
    private JButton btnGestionInscriptions;
    private JPanel pnlStatsFilters;
    private JComboBox cbRegion;
    private JComboBox cbCommune;
    private JComboBox cbFederation;
    private JComboBox cbGenre;
    private JTabbedPane pnlStatsTabs;
    private JPanel pnlStatsKPIs;
    private JLabel lblRegionFiltre;
    private JLabel lblCommnueFiltre;
    private JLabel lblFederationFiltre;
    private JLabel lblGenreFiltre;
    private JPanel pnlStatsKPIsTop;
    private JPanel pnlStatsKPIsButtom;
    private JLabel lblTotLic;
    private JLabel lblTotLicChiffre;
    private JLabel lblHomme;
    private JLabel lblHommeChiffre;
    private JLabel lblFemme;
    private JLabel lblFemmeChiffre;
    private JLabel lblCommune;
    private JLabel lblCommnueChiffre;
    private JLabel lblFederation;
    private JLabel lblFederationChiffre;
    private JLabel lblAgeDom;
    private JLabel lblAgeDomChiffre;
    private JPanel pnlTopCommune;
    private JPanel pnlTopFederation;
    private JPanel pnlRepartitionAge;
    private JTable tblTopCommune;
    private JTable tblTopFederation;
    private JTable tblRepartitionAge;
    private JScrollPane spTopCommune;
    private JScrollPane spTopFederation;
    private JScrollPane spRepartitionAge;
    private JPanel pnlStatsButtom;
    private JPanel pnlRegionFiltre;
    private JPanel pnlCommuneFiltre;
    private JPanel pnlFederationFiltre;
    private JLabel lblIdentifiantFiltreLog;
    private JTextField txtIdentifiantFiltreLog;
    private JButton btnRechercherIdentifiant;
    private JButton btnGestionClub;
    private JPanel pnlGestionClub;
    private JPanel pnlClubFiltrer;
    private JLabel lblRegionClubFiltre;
    private JLabel lblVilleClubFiltre;
    private JLabel lblFederationClubFiltre;
    private JTextField txtNomClubRecherche;
    private JComboBox cbRegionClubFiltre;
    private JComboBox cbVilleClubRecherche;
    private JComboBox cbFederationClubFiltre;
    private JButton btnVilleClubFiltre;
    private JButton btnFederationClubFiltre;
    private JLabel lblNomClubRecherche;
    private JButton btnNomClubRecherche;
    private JButton btnRegionClubFiltre;
    private JButton btnPrecedentClub;
    private JLabel lblPageInfoClub;
    private JButton btnSuivantClub;
    private JComboBox cbLignesParPageClub;
    private JButton btnAppliquerPageClub;
    private JScrollPane spClub;
    private JTable tableClub;
    private JPanel pnlClubBotton;
    private JPanel pnlPaginationClub;
    private JPanel pnlCRUDClub;
    private JButton btnAjouterClub;
    private JButton btnSupprimerClub;
    private JButton btnModifierClub;
    private JPanel pnlAddClub;
    private JTextField txtAddCodeClub;
    private JLabel lblAddCodeClub;
    private JLabel lblAddNomClub;
    private JTextField txtAddNomClub;
    private JLabel lblAddTelephoneClub;
    private JTextField txtAddTelephoneClub;
    private JLabel lblAddCodeCommuneClub;
    private JComboBox cbAddCodeCommuneClub;
    private JLabel lblAddFederationClub;
    private JComboBox cbAddFederationClub;
    private JLabel lblAddSiteClub;
    private JTextField txtAddSiteClub;
    private JPanel pnlAddInfoClub;
    private JPanel pnlAddClubBouttons;
    private JButton btnEnregistrerClub;
    private JButton btnAnnulerClub;
    private JLabel lblImportTitle;
    private JPanel pnlSlot;
    private JLabel lblSlotClub;
    private JTextField txtFilePathClub;
    private JButton btnBrowseClub;
    private JLabel lblSlotLicence;
    private JTextField txtFilePathLicence;
    private JButton btnBrowseLicence;
    private JLabel lblSlotFederation;
    private JTextField txtFilePathFederation;
    private JButton btnBrowseFederation;
    private JButton btnExecuteImport;
    // endregion
    // region Logic & State Variables
    private int logPageCourante = 1;
    private int logTaillePage = 30; // Par défaut, 30 lignes par page.
    private LogDao logDao = new LogDao();
    private UserDao userDao = new UserDao();
    private final JournauxAccesDao jAccesDao = new JournauxAccesDao();// 声明日志 DAO 实例
    private final String currentAdminEmail;// 用于记录当前成功登录的管理员账号
    private int userPageCourante = 1;// enregistrer le numéro de page de l'utilisateur actuel, afficher la page 1 par
                                     // défaut.
    private Long currentEditingUserId = null; // null 表示新增，有值表示修改
    private ImageIcon rawIconOpen = new ImageIcon(getClass().getResource("/icons/eye.png"));
    private ImageIcon rawIconClose = new ImageIcon(getClass().getResource("/icons/eye-close.png"));
    private DashboardEluDAO dashboardEluDao;
    private boolean isSuppressingEvents = false; // 核心状态锁：防止下拉框重填时触发二次刷新
    private int clubPageCourante = 1;
    private int clubTaillePage = 30; // Par défaut, 30 lignes par page.
    private ClubDao clubDao = new ClubDao();
    private Long currentEditingClubId = null; // null 表示新增，有值表示正在修改对应 ID 的俱乐部
    // endregion

    public AdminDashboardForm(String adminEmail) {
        $$$setupUI$$$();
        setTitle("Tableau de Bord Administrateur");
        setContentPane(rootPanel);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        lblAdminName.setText(adminEmail);
        lblBienvenue.setText("Bienvenue, Administrateur");
        lblDateCourante.setText(new SimpleDateFormat("dd/MM/yyyy").format(new Date()));
        this.currentAdminEmail = adminEmail; // 保存当前管理员账号，供写日志时使用

        // Initialiser dashboardEluDao
        try {
            this.dashboardEluDao = new DashboardEluDAO(DbUtil.getConnection());
        } catch (SQLException e) {
            e.printStackTrace();
            showError("Erreur de connexion à la base de données");
        }

        CardLayout cl = (CardLayout) pnlContenu.getLayout();
        // region ---------boutons dans pnlNavigation-----------
        btnConsulterLogs.addActionListener(e -> {
            cl.show(pnlContenu, "Card2"); // Correspond à pnlLogs.
            rafraichirLogs();
        });

        btnGestionUtilisateurs.addActionListener(e -> {
            cl.show(pnlContenu, "Card1"); // Correspond à pnlUsers
            rafraichirUsers();
        });

        btnVoirStatistiques.addActionListener(e -> {
            cl.show(pnlContenu, "Card3"); // Correspond à pnlStats
            lblTotLicChiffre.setText("Chargement...");
            lblHommeChiffre.setText("Chargement...");
            lblFemmeChiffre.setText("Chargement...");
            lblCommnueChiffre.setText("Chargement...");
            lblFederationChiffre.setText("Chargement...");
            SwingWorker<DashboardEluData, Void> worker = new SwingWorker<>() {
                @Override
                protected DashboardEluData doInBackground() throws Exception {
                    // 首次进入传入四个 null，获取全国数据
                    return dashboardEluDao.getDashboardData(null, null, null, null);
                }

                @Override
                protected void done() {
                    // 这个方法在后台执行完毕后，自动回到主 UI 线程运行
                    try {
                        DashboardEluData data = get(); // 获取后台线程查出来的完整 DTO 数据

                        // 开启保护状态锁，装填 UI 组件
                        isSuppressingEvents = true;

                        // 初始化大区、市镇、联合会下拉框
                        updateComboBoxItems(cbRegion, data.getRegionsDisponibles(), null);
                        updateComboBoxItems(cbCommune, data.getCommunesDisponibles(), null);
                        updateComboBoxItems(cbFederation, data.getFederationsDisponibles(), null);

                        // 填充 6 个核心指标看板文字
                        lblTotLicChiffre.setText(String.valueOf(data.getTotalLicencies()));
                        lblHommeChiffre.setText(String.valueOf(data.getTotalHommes()));
                        lblFemmeChiffre.setText(String.valueOf(data.getTotalFemmes()));
                        lblCommnueChiffre.setText(String.valueOf(data.getNombreCommunes()));
                        lblFederationChiffre.setText(String.valueOf(data.getNombreFederations()));
                        lblAgeDomChiffre
                                .setText(data.getTrancheAgeDominante() != null ? data.getTrancheAgeDominante() : "N/A");

                        // 填充三张 Table数据报表
                        remplirJTableData(tblTopCommune, data.getTopCommunes(), "Commune");
                        remplirJTableData(tblTopFederation, data.getTopFederations(), "Fédération");
                        remplirJTableData(tblRepartitionAge, data.getRepartitionAges(), "Tranche d'âge");

                        isSuppressingEvents = false;

                    } catch (Exception ex) {
                        isSuppressingEvents = false;
                        ex.printStackTrace();
                        showError("Erreur lors du chargement initial du tableau de bord : " + ex.getMessage());
                    }
                }
            };
            // 正式让这个后台工作线程开始工作
            worker.execute();
        });

        // btnImportCSV et btnManageActivities ne sont pas définis dans le .form
        if (btnImportCSV != null) {
            btnImportCSV.addActionListener(e -> {
                cl.show(pnlContenu, "Card5"); // Correspond à pnlImportCSV
            });
        }

        if (btnManageActivities != null) {
            btnManageActivities.addActionListener(e -> {
                cl.show(pnlContenu, "Card6"); // Correspond à pnlActivities
            });
        }

        btnGestionClub.addActionListener(e -> {
            cl.show(pnlContenu, "Card8"); // Correspond à pnlGestionClub
            clubPageCourante = 1; // 每次切换回来默认回到第一页
            chargerFiltresRechercheClub();
            rafraichirClubs();
        });
        // endregion

        // region ----------partie de logs(card2)----------
        // écoute de la pagination des logs
        btnSuivantLogs.addActionListener(e -> {
            logPageCourante++;
            rafraichirLogs();
        });

        btnPrecedentLogs.addActionListener(e -> {
            if (logPageCourante > 1) {
                logPageCourante--;
                rafraichirLogs();
            }
        });

        setupPlaceholder(txtDate, "ex:2026-05-06");

        // 日期过滤按钮的逻辑保持不变，但判断条件依然要和占位符一致
        btnFiltrerDate.addActionListener(e -> {
            String dateSaisie = txtDate.getText().trim();
            String placeholder = "ex:2026-05-06"; // 建议定义成常量

            if (dateSaisie.isEmpty() || dateSaisie.equals(placeholder)) {
                logPageCourante = 1;
                rafraichirLogs();
            } else {
                try {
                    // 调用 DAO 层的日期搜索方法
                    Vector<Vector<Object>> data = logDao.searchByDate(dateSaisie);

                    if (data.isEmpty()) {
                        // 如果没有找到数据，弹出提示并保持当前页面
                        JOptionPane.showMessageDialog(this, "Aucun log trouvé pour cette date.");
                    } else {
                        // 更新表格内容并锁定分页按钮（因为搜索结果通常不进行默认分页）
                        updateTableLogs(data);
                        lblPageInfoLogs.setText("Filtre Date : " + dateSaisie);

                        // 搜索模式下，通常禁用上一页/下一页，除非你实现了搜索结果的二次分页
                        btnPrecedentLogs.setEnabled(false);
                        btnSuivantLogs.setEnabled(false);
                    }
                } catch (SQLException ex) {
                    // 捕获 SQL 异常，通常是因为日期格式不符合数据库要求（YYYY-MM-DD）
                    showError("Format de date invalide (Attendu: YYYY-MM-DD)");
                }
            }
        });

        // Fonction de recherche des logs par adresse IP
        btnRechercherIP.addActionListener(e -> {
            String ip = txtIP.getText().trim();
            if (ip.isEmpty()) {
                logPageCourante = 1;
                rafraichirLogs();
            } else {
                try {
                    updateTableLogs(logDao.searchByIp(ip));
                    lblPageInfoLogs.setText("Résultats de recherche");
                } catch (SQLException ex) {
                    showError(ex.getMessage());
                }
            }
        });

        setupPlaceholder(txtIdentifiantFiltreLog, "xx@example.com");
        btnRechercherIdentifiant.addActionListener(e -> {
            String identifiantSaisi = txtIdentifiantFiltreLog.getText().trim();
            // 如果输入为空，则视为清除过滤器，直接恢复默认的第一页分页显示
            if (identifiantSaisi.isEmpty()) {
                logPageCourante = 1;
                rafraichirLogs();
            } else {
                try {
                    // 调用 DAO 层新增的根据标识查询方法
                    Vector<Vector<Object>> data = logDao.searchByIdentifiant(identifiantSaisi);

                    if (data.isEmpty()) {
                        JOptionPane.showMessageDialog(this, "Aucun log trouvé pour cet identifiant.");
                    } else {
                        // 更新表格内容并锁定分页按钮
                        updateTableLogs(data);
                        lblPageInfoLogs.setText("Filtre Identifiant : " + identifiantSaisi);
                    }
                } catch (SQLException ex) {
                    showError("Erreur lors de la recherche par identifiant : " + ex.getMessage());
                }
            }
        });
        // endregion

        // region ----------partie de gestion d'utilisateurs(card1)----------
        // Fonction de filtrage par rôle utilisateur
        cbRoleFiltre.addItem("ADMIN");
        cbRoleFiltre.addItem("ELU");
        cbRoleFiltre.addItem("RESPONSABLE_CLUB");
        cbRoleFiltre.addItem("LICENCIE");
        btnAppliquerFiltre.addActionListener(e -> appliquerFiltreRole());

        // Boutons de sélection de la page pour les utilisateurs
        btnAppliquerPageUser.addActionListener(e -> {
            Integer pageSelectionnee = (Integer) cbLignesParPageUser.getSelectedItem();
            if (pageSelectionnee != null) {
                userPageCourante = pageSelectionnee; // Mettre à jour la variable de la page courante
                rafraichirUsers();
            }
        });

        // 删除选中用户
        btnSupprimerUser.addActionListener(e -> {
            // 获取选中的行索引
            int selectedRow = tblUsers.getSelectedRow();

            // 检查是否选中了行
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Veuillez sélectionner un utilisateur à supprimer.");
                return;
            }
            // 3. 获取选中用户的 ID
            Object idObj = tblUsers.getValueAt(selectedRow, 0);
            long userId = Long.parseLong(idObj.toString());
            String userEmail = tblUsers.getValueAt(selectedRow, 1).toString();
            // 二次确认对话框
            int confirmation = JOptionPane.showConfirmDialog(
                    this,
                    "Êtes-vous sûr de vouloir supprimer l'utilisateur : " + userEmail + " ?",
                    "Confirmation de suppression",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);
            // 执行删除
            if (confirmation == JOptionPane.YES_OPTION) {
                try {
                    userDao.delete(userId);
                    JOptionPane.showMessageDialog(this, "Utilisateur supprimé avec succès.");
                    // 记录管理员成功删除了某个用户
                    journaliserAction("SUPPRESSION", "SUCCES",
                            "Suppression de l'utilisateur: " + userEmail + " (ID: " + userId + ")");
                    rafraichirUsers();// 刷新界面
                } catch (SQLException ex) {
                    showError("Erreur lors de la suppression : " + ex.getMessage());
                    // 记录删除失败的原因
                    journaliserAction("SUPPRESSION", "ECHEC",
                            "Échec de suppression de " + userEmail + " : " + ex.getMessage());
                }
            }
        });
        // 添加用户按钮，跳转到添加用户页面。
        btnAjouterUser.addActionListener(e -> {
            currentEditingUserId = null; // 重置 ID 为空，代表新增
            lblMDP.setText("Mot de passe :"); // 恢复标签
            setupPlaceholder(txtIdentifiant, "xx@example.com"); // 恢复占位符
            setupPlaceholder(txtMDP, "Mot de passe (12+ car., 1 Maj, 1 Chiffre, 1 Spécial)");

            cl.show(pnlContenu, "Card4");
        });
        AddUserHandler handler = new AddUserHandler(this, userDao);
        // endregion

        // region----------partie d'ajout d'un utilisateur(card4)----------
        btnAnnuler.addActionListener(e -> {// 返回到用户列表界面
            cl.show(pnlContenu, "Card1");
        });

        // 占位符设置 (Identifiant & Password)
        setupPlaceholder(txtIdentifiant, "xx@example.com");
        setupPlaceholder(txtMDP, "Mot de passe (12+ car., 1 Maj, 1 Chiffre, 1 Spécial)");

        ImageIcon iconOpen = new ImageIcon(rawIconOpen.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH));
        ImageIcon iconClose = new ImageIcon(rawIconClose.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH));
        btnTogglePassword.setIcon(iconClose);
        btnTogglePassword.setText(""); // 清空文字
        btnTogglePassword.setBorderPainted(false); // 去掉边框
        btnTogglePassword.setContentAreaFilled(false); // 去掉背景色
        btnTogglePassword.addActionListener(e -> {
            String currentText = new String(txtMDP.getPassword());
            String placeholder = "Mot de passe (12+ car., 1 Maj, 1 Chiffre, 1 Spécial)";
            // 如果当前内容是占位符，或者内容为空，点击无效
            if (currentText.equals(placeholder) || currentText.isEmpty()) {
                return;
            }

            // 正常的明文/密文切换
            if (txtMDP.getEchoChar() == (char) 0) {
                txtMDP.setEchoChar('*');
                btnTogglePassword.setIcon(iconClose); // 切换到闭眼状态
            } else {
                txtMDP.setEchoChar((char) 0);
                btnTogglePassword.setIcon(iconOpen); // 切换到睁眼状态
            }
        });

        // 下拉框角色
        cbRole.removeAllItems();
        cbRole.addItem("ADMIN");
        cbRole.addItem("ELU");
        cbRole.addItem("RESPONSABLE_CLUB");
        cbRole.addItem("LICENCIE");

        // 保存按钮调用 Handler
        btnEnregistrer.addActionListener(e -> {
            String email = txtIdentifiant.getText();
            String pwd = new String(txtMDP.getPassword());
            String role = (String) cbRole.getSelectedItem();
            String pwdPlaceholder = "Mot de passe (12+ car., 1 Maj, 1 Chiffre, 1 Spécial)";

            try {
                if (currentEditingUserId == null) {
                    handler.executeAddUser(email, pwd, role);// 执行新增逻辑
                    // 管理员成功创建了新用户，记录其账号和角色
                    journaliserAction("INSCRIPTION", "SUCCES",
                            "Création de l'utilisateur : " + email + " avec le rôle : " + role);
                } else {
                    userDao.update(currentEditingUserId, email, role);// 执行修改逻辑
                    // 如果用户填了新密码，则更新密码（哈希处理）
                    if (!pwd.isEmpty() && !pwd.equals(pwdPlaceholder)) {
                        if (handler.validatePassword(pwd)) {
                            String newHash = AuthService.hashPassword(pwd);
                            // 需要在 UserDao 补一个 updatePassword 方法
                        } else {
                            JOptionPane.showMessageDialog(this, "Mot de passe invalide.");
                            // 记录因密码不合规导致的修改失败
                            journaliserAction("MODIFICATION", "ECHEC", "Échec de modification de l'ID "
                                    + currentEditingUserId + " : Format du nouveau mot de passe invalide");
                            return;
                        }
                    }
                    JOptionPane.showMessageDialog(this, "Utilisateur mis à jour !");
                    // 记录管理员成功修改用户信息
                    journaliserAction("MODIFICATION", "SUCCES", "Modification de l'ID " + currentEditingUserId);
                    switchBackToUserList();
                }
            } catch (SQLException ex) {
                showError(ex.getMessage());
                // 记录因数据库异常导致的操作失败
                if (currentEditingUserId == null) {
                    journaliserAction("INSCRIPTION", "ECHEC",
                            "Échec de création de " + email + " : " + ex.getMessage());
                } else {
                    journaliserAction("MODIFICATION", "ECHEC",
                            "Échec de modification de l'ID " + currentEditingUserId + " : " + ex.getMessage());
                }
            }
        });
        // endregion

        // region ----------partie de modification d'un utilisateur(card4)----------
        // 修改用户按钮逻辑
        btnModifierUser.addActionListener(e -> {
            int selectedRow = tblUsers.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Veuillez sélectionner un utilisateur à modifier.");
                return;
            }

            // 获取选中行数据并记录 ID
            currentEditingUserId = Long.parseLong(tblUsers.getValueAt(selectedRow, 0).toString());
            String email = tblUsers.getValueAt(selectedRow, 1).toString();
            String role = tblUsers.getValueAt(selectedRow, 2).toString();

            // 数据回显到表单
            txtIdentifiant.setText(email);
            txtIdentifiant.setForeground(Color.BLACK); // 取消占位符颜色
            cbRole.setSelectedItem(role);

            // 提示密码为可选
            lblMDP.setText("Nouveau MDP (Optionnel) :");
            txtMDP.setText(""); // 修改时密码框留空
            txtMDP.setEchoChar('*'); // 修改模式直接开启星号模式

            // 跳转到 Card4 (pnlAddUser)
            cl.show(pnlContenu, "Card4");
        });
        // endregion

        // region ----------partie de statistiques(card3)----------
        // 使用 try-catch 包裹获取连接的过程
        try {
            Connection conn = DbUtil.getConnection();
            this.dashboardEluDao = new DashboardEluDAO(conn);
        } catch (SQLException e) {
            e.printStackTrace();
            showError("Erreur de connexion à la base de données : " + e.getMessage());
        }
        cbGenre.removeAllItems();
        cbGenre.addItem("");
        cbGenre.addItem("H");
        cbGenre.addItem("F");

        cbRegion.addActionListener(e -> {
            if (isSuppressingEvents)
                return;
            // 当大区改变时，市镇和联合会需要重新筛选，所以后两个允许联动刷新（传入 true）
            String r = getSelectedValue(cbRegion);
            executerMiseAjourStats(r, null, null, getSelectedValue(cbGenre), true, true, false);
        });

        cbCommune.addActionListener(e -> {
            if (isSuppressingEvents)
                return;
            // 当市镇改变时，大区固定不变，联合会需要联动重新计算
            String r = getSelectedValue(cbRegion);
            String c = getSelectedValue(cbCommune);
            executerMiseAjourStats(r, c, null, getSelectedValue(cbGenre), false, true, false);
        });

        cbFederation.addActionListener(e -> {
            if (isSuppressingEvents)
                return;
            // 联合会或性别改变时，不再去重构地理下拉框的选项，只刷新底层的数据流
            declencherFiltreSimple();
        });

        cbGenre.addActionListener(e -> {
            if (isSuppressingEvents)
                return;
            declencherFiltreSimple();
        });

        // endregion

        // region ----------partie de activites (card6)----------

        // endregion

        // region ----------partie de Clubs (card8)----------

        // 文本模糊搜索按钮
        btnNomClubRecherche.addActionListener(e -> {
            clubPageCourante = 1; // 触发搜索时重置回第一页
            rafraichirClubs();
        });

        // 地理位置（大区/城市）与联合会过滤按钮
        btnRegionClubFiltre.addActionListener(e -> {
            clubPageCourante = 1;
            rafraichirClubs();
        });

        btnVilleClubFiltre.addActionListener(e -> {
            clubPageCourante = 1;
            rafraichirClubs();
        });

        btnFederationClubFiltre.addActionListener(e -> {
            clubPageCourante = 1;
            rafraichirClubs();
        });

        // 分页行数应用按钮
        btnAppliquerPageClub.addActionListener(e -> {
            Integer tailleSelectionnee = (Integer) cbLignesParPageClub.getSelectedItem();
            if (tailleSelectionnee != null) {
                clubTaillePage = tailleSelectionnee;
                clubPageCourante = 1; // 改变每页行数后重置回第一页
                rafraichirClubs();
            }
        });

        // 上一页与下一页控制
        btnPrecedentClub.addActionListener(e -> {
            if (clubPageCourante > 1) {
                clubPageCourante--;
                rafraichirClubs();
            }
        });

        btnSuivantClub.addActionListener(e -> {
            clubPageCourante++;
            rafraichirClubs();
        });

        // 点击“Ajouter”按钮：初始化空表单，提供新增上下文环境
        btnAjouterClub.addActionListener(e -> {
            currentEditingClubId = null; // 显式标记为新增模式

            // 清空表单组件内容
            txtAddNomClub.setText("");
            txtAddTelephoneClub.setText("");
            txtAddSiteClub.setText("");

            // 联动填充地理信息和联合会下拉列表（从现有数据库字典加载）
            chargerOptionsFormulaireClub();

            // 切入新添加的专用表单 Card（Card7）
            cl.show(pnlContenu, "Card7");
        });

        // 点击“Modifier”按钮：获取选中行，执行数据回显
        btnModifierClub.addActionListener(e -> {
            int selectedRow = tableClub.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Veuillez sélectionner un club à modifier.");
                return;
            }

            // 从表格模型（DefaultTableModel）中拉取关键标识数据
            currentEditingClubId = Long.parseLong(tableClub.getValueAt(selectedRow, 0).toString());
            String nomOfficiel = tableClub.getValueAt(selectedRow, 1).toString();
            String codeCommune = tableClub.getValueAt(selectedRow, 2).toString();
            String codeFederation = tableClub.getValueAt(selectedRow, 3).toString();

            // 数据填充
            txtAddNomClub.setText(nomOfficiel);

            // 联动填充下拉列表后再执行选中
            chargerOptionsFormulaireClub();
            cbAddCodeCommuneClub.setSelectedItem(codeCommune);
            cbAddFederationClub.setSelectedItem(codeFederation);

            // JTable 默认未展示电话与网址，留空供管理员选择性重写
            txtAddTelephoneClub.setText("");
            txtAddSiteClub.setText("");

            // 切入新添加的专用表单 Card（Card7）
            cl.show(pnlContenu, "Card7");
        });
        // endregion

        // region----------partie d'ajout et modification d'un club(card7)----------
        // 点击取消按钮：清空当前状态指针，直接切回俱乐部列表主页
        btnAnnulerClub.addActionListener(e -> {
            currentEditingClubId = null;
            cl.show(pnlContenu, "Card8");
        });

        // 点击保存按钮：执行数据持久化
        btnEnregistrerClub.addActionListener(e -> {
            String nom = txtAddNomClub.getText().trim();
            String tel = txtAddTelephoneClub.getText().trim();
            String site = txtAddSiteClub.getText().trim();

            // 安全获取下拉框中选中的项目（假设下拉框存储的是对象或直接是 Code 字符串）
            String selectedCommuneRaw = (cbAddCodeCommuneClub.getSelectedItem() != null)
                    ? cbAddCodeCommuneClub.getSelectedItem().toString()
                    : "";
            String selectedFedRaw = (cbAddFederationClub.getSelectedItem() != null)
                    ? cbAddFederationClub.getSelectedItem().toString()
                    : "";
            String commune = selectedCommuneRaw.contains(" - ") ? selectedCommuneRaw.split(" - ")[0].trim()
                    : selectedCommuneRaw.trim();
            // 切割字符串，提取出前头的纯内码 (例如 "76540 - ROUEN" -> "76540")
            String codeCommuneCible = selectedCommuneRaw.contains(" - ") ? selectedCommuneRaw.split(" - ")[0].trim()
                    : selectedCommuneRaw.trim();
            String fed = selectedFedRaw.contains(" - ") ? selectedFedRaw.split(" - ")[0].trim() : selectedFedRaw.trim();
            // 基础非空校验
            if (nom.isEmpty() || commune.isEmpty() || fed.isEmpty()) {
                showError("Les champs Nom Officiel, Code Commune et Fédération sont requis.");
                return;
            }

            try {
                if (currentEditingClubId == null) {
                    // 新增俱乐部逻辑
                    String slug = nom.toLowerCase(Locale.ROOT)
                            .replace(' ', '-')
                            .replaceAll("[^a-z0-9-]+", "-")
                            .replaceAll("-+", "-")
                            .replaceAll("^-|-$", "");
                    if (slug.isEmpty()) {
                        slug = "club-auto";
                    }

                    // 传入改名后的新变量
                    clubDao.insertNewClubByAdmin(nom, tel, site, codeCommuneCible, fed, slug);
                    JOptionPane.showMessageDialog(this, "Club créé avec succès !");
                    journaliserAction("CREATION_CLUB", "SUCCES", "Création du club : " + nom);
                } else {
                    // 修改现有俱乐部逻辑，传入改名后的新变量
                    clubDao.updateClubProfileByAdmin(currentEditingClubId, nom, tel, site, codeCommuneCible, fed);
                    JOptionPane.showMessageDialog(this, "Club mis à jour !");
                    journaliserAction("MODIFICATION_CLUB", "SUCCES",
                            "Modification du club ID : " + currentEditingClubId);
                }

                // 返回主列表并刷新
                cl.show(pnlContenu, "Card8");
                rafraichirClubs();

            } catch (SQLException ex) {
                showError("Erreur lors de l'enregistrement : " + ex.getMessage());
                if (currentEditingClubId == null) {
                    journaliserAction("CREATION_CLUB", "ECHEC",
                            "Échec création club : " + nom + " | " + ex.getMessage());
                } else {
                    journaliserAction("MODIFICATION_CLUB", "ECHEC",
                            "Échec modification ID : " + currentEditingClubId + " | " + ex.getMessage());
                }
            }
        });
        // endregion

        // Fonction de déconnexion
        btnDeconnexion.addActionListener(e -> {
            this.dispose();
            SwingUtilities.invokeLater(() -> {
                new LoginForm().setVisible(true);
            });
            // 记录管理员主动退出登录
            journaliserAction("DECONNEXION", "SUCCES", "Déconnexion volontaire de l'administrateur");
        });

        // Paramètres de démarrage
        pack();
        setSize(1000, 700);
        setLocationRelativeTo(null);
    }

    // region ---------méthodes pour logs----------

    /**
     * Actualiser les données du tableau des logs
     */
    private void rafraichirLogs() {
        try {
            // Récupérer les données
            Vector<Vector<Object>> data = logDao.getLogsParPage(logPageCourante, logTaillePage);
            updateTableLogs(data);

            // Mettre à jour les informations de page
            int total = logDao.getTotalCount();
            int totalPages = (int) Math.ceil((double) total / logTaillePage);
            lblPageInfoLogs.setText("Page " + logPageCourante + " / " + totalPages);

            // Contrôler l'état des boutons de pagination
            btnPrecedentLogs.setEnabled(logPageCourante > 1);
            btnSuivantLogs.setEnabled(logPageCourante < totalPages);

        } catch (SQLException e) {
            showError("Erreur SQL : " + e.getMessage());
        }
    }

    /**
     * Définirles en-têtes des logs et mettre à jour le modèle du tableau
     */
    private void updateTableLogs(Vector<Vector<Object>> data) {
        Vector<String> headers = new Vector<>();
        headers.add("Horodatage");
        headers.add("Adresse IP");
        headers.add("Utilisateur");
        headers.add("Action");
        headers.add("Statut");
        table1.setModel(new DefaultTableModel(data, headers));
    }

    private void journaliserAction(String typeAction, String statut, String details) {
        String ip = "127.0.0.1"; // 默认缺省 IP
        try {
            // 遍历容器内的所有网络接口
            Enumeration<NetworkInterface> interfaces = NetworkInterface
                    .getNetworkInterfaces();
            while (interfaces.hasMoreElements()) {
                NetworkInterface iface = interfaces.nextElement();
                // 过滤掉未启动的网卡和回环网卡(loopback)
                if (!iface.isUp() || iface.isLoopback()) {
                    continue;
                }
                // 在 Docker 容器中，主网卡名称通常包含 "eth"
                if (iface.getName().contains("eth") || iface.getName().contains("wlan")
                        || iface.getName().contains("en")) {
                    Enumeration<InetAddress> addresses = iface.getInetAddresses();
                    while (addresses.hasMoreElements()) {
                        InetAddress addr = addresses.nextElement();
                        // 只需要 IPv4 地址 (过滤掉 IPv6)
                        if (addr instanceof Inet4Address) {
                            ip = addr.getHostAddress();
                            break;
                        }
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Impossible de résoudre l'IP du conteneur Docker, utilisation de l'IP par défaut.");
        }
        // 执行落库
        try {
            jAccesDao.enregistrer(ip, this.currentAdminEmail, typeAction, statut, details);
        } catch (Exception e) {
            System.err.println("Impossible d'écrire dans journaux_acces depuis AdminDashboardForm");
            e.printStackTrace();
        }
    }

    // endregion

    // region ---------méthodes pour Users----------
    private void rafraichirUsers() {
        try {
            // Obtenir les données paginées depuis le DAO
            List<User> users = userDao.findUsersByPage(userPageCourante, logTaillePage);
            updateTableUsers(users);
            // Traiter l'étiquette du numéro de page lblPageInfoUser
            int totalUsers = userDao.countTotalUsers();
            int totalPages = (int) Math.ceil((double) totalUsers / logTaillePage);
            if (totalPages == 0)
                totalPages = 1;
            lblPageInfoUser.setText(userPageCourante + " / " + totalPages);
            initialiserComboBoxPages();

        } catch (SQLException e) {
            showError("Erreur lors du chargement des utilisateurs : " + e.getMessage());
        }
    }

    /**
     * Actualiser les données du tableau des utilisateurs
     */
    private void updateTableUsers(List<User> users) {
        // Définir les en-têtes
        Vector<String> headers = new Vector<>();
        headers.add("ID");
        headers.add("Identifiant (Email)");
        headers.add("Rôle");
        // Construire les lignes de données
        Vector<Vector<Object>> data = new Vector<>();
        for (User u : users) {
            Vector<Object> row = new Vector<>();
            row.add(u.getId());
            row.add(u.getEmail()); // Correspond à l'identifiant dans la base de données
            row.add(u.getUserType()); // Correspond au rôle dans la base de données
            data.add(row);
        }
        // Définir le nouveau modèle,
        // le tableau sera automatiquement redessiné
        // et affichera les nouvelles données
        tblUsers.setModel(new DefaultTableModel(data, headers));

    }

    private void appliquerFiltreRole() {
        String roleSelectionne = (String) cbRoleFiltre.getSelectedItem();
        if (roleSelectionne == null)
            return;

        try {
            List<User> filteredUsers = userDao.findUsersByRole(roleSelectionne);

            // Convertir les données en Vector pour adapter au JTable
            Vector<Vector<Object>> data = new Vector<>();
            for (User u : filteredUsers) {
                Vector<Object> row = new Vector<>();
                row.add(u.getId());
                row.add(u.getEmail());
                row.add(u.getUserType());
                data.add(row);
            }

            Vector<String> headers = new Vector<>();
            headers.add("ID");
            headers.add("Identifiant");
            headers.add("Rôle");

            tblUsers.setModel(new DefaultTableModel(data, headers));

        } catch (SQLException ex) {
            showError("Erreur de filtrage : " + ex.getMessage());
        }
    }

    private void initialiserComboBoxPages() {
        try {
            int totalUsers = userDao.countTotalUsers();
            // Calculer le nombre total de pages : total / taille par page, arrondi à
            // l'entier supérieur.
            int totalPages = (int) Math.ceil((double) totalUsers / logTaillePage);

            cbLignesParPageUser.removeAllItems(); // Effacer les anciennes options
            for (int i = 1; i <= totalPages; i++) {
                cbLignesParPageUser.addItem(i);
            }

            // 默认选中当前页
            cbLignesParPageUser.setSelectedItem(userPageCourante);

        } catch (SQLException e) {
            showError("Erreur lors du calcul des pages : " + e.getMessage());
        }
    }

    private void setupPlaceholder(JTextField textField, String placeholder) {
        textField.setText(placeholder);
        textField.setForeground(Color.GRAY);

        // 如果是密码框，初始不显示星号
        if (textField instanceof JPasswordField) {
            ((JPasswordField) textField).setEchoChar((char) 0);
        }

        textField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (textField.getText().equals(placeholder)) {
                    textField.setText("");
                    textField.setForeground(Color.BLACK);
                    // 确保字体恢复正常（针对 txtDate 之前的 setFont 逻辑）
                    textField.setFont(
                            new Font(textField.getFont().getName(), Font.PLAIN, textField.getFont().getSize()));

                    if (textField instanceof JPasswordField) {
                        ((JPasswordField) textField).setEchoChar('*');
                    }
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (textField.getText().isEmpty()) {
                    textField.setText(placeholder);
                    textField.setForeground(Color.GRAY);
                    if (textField instanceof JPasswordField) {
                        ((JPasswordField) textField).setEchoChar((char) 0);
                    }
                }
            }
        });
    }

    public void switchBackToUserList() {
        CardLayout cl = (CardLayout) pnlContenu.getLayout();
        cl.show(pnlContenu, "Card1");
        rafraichirUsers(); // 刷新一下列表，看到新加的用户
    }
    // endregion

    // region ---------méthodes pour Stats----------

    /**
     * 辅助方法：快速捕获当前界面上的四项条件并执行数据刷新
     */
    private void declencherFiltreSimple() {
        String r = getSelectedValue(cbRegion);
        String c = getSelectedValue(cbCommune);
        String f = getSelectedValue(cbFederation);
        String g = getSelectedValue(cbGenre);
        executerMiseAjourStats(r, c, f, g, false, false, false);
    }

    /**
     * 核心刷新方法：执行多维统计透视并装填 UI 组件
     * * @param updateRegion 是否需要重新填充大区下拉框
     *
     * @param updateCommune 是否需要重新填充市镇下拉框
     * @param updateFed     是否需要重新填充联合会下拉框
     */
    private void executerMiseAjourStats(String region, String commune, String federation, String genre,
            boolean updateRegion, boolean updateCommune, boolean updateFed) {
        // 开启状态锁，防止 removeAllItems 或 addItem 时再次激活监听器造成死循环
        isSuppressingEvents = true;

        // 调用组员编写的底层大盘方法，获取完整的统计结果封装对象
        DashboardEluData data = dashboardEluDao.getDashboardData(region, commune, federation, genre);

        // 根据业务流向，安全填充和更新各个筛选下拉框的可选清单
        if (updateRegion) {
            updateComboBoxItems(cbRegion, data.getRegionsDisponibles(), region);
        }
        if (updateCommune) {
            updateComboBoxItems(cbCommune, data.getCommunesDisponibles(), commune);
        }
        if (updateFed) {
            updateComboBoxItems(cbFederation, data.getFederationsDisponibles(), federation);
        }

        // 动态刷新中间区域（pnlStatsKPIs）的所有数字指标标签
        lblTotLicChiffre.setText(String.valueOf(data.getTotalLicencies()));
        lblHommeChiffre.setText(String.valueOf(data.getTotalHommes()));
        lblFemmeChiffre.setText(String.valueOf(data.getTotalFemmes()));
        lblCommnueChiffre.setText(String.valueOf(data.getNombreCommunes()));
        lblFederationChiffre.setText(String.valueOf(data.getNombreFederations()));
        lblAgeDomChiffre.setText(data.getTrancheAgeDominante() != null ? data.getTrancheAgeDominante() : "N/A");

        // 动态刷新南部区域选项卡（pnlStatsTabs）中的三张 Top 10 数据报表
        remplirJTableData(tblTopCommune, data.getTopCommunes(), "Commune");
        remplirJTableData(tblTopFederation, data.getTopFederations(), "Fédération");
        remplirJTableData(tblRepartitionAge, data.getRepartitionAges(), "Tranche d'âge");

        // 数据装填圆满结束，解除状态锁
        isSuppressingEvents = false;
    }

    /**
     * 通用方法：安全刷新下拉框数据，并自动保持用户之前选中的项不变
     */
    private void updateComboBoxItems(JComboBox<String> comboBox, List<String> items, String currentSelectedValue) {
        comboBox.removeAllItems();
        comboBox.addItem(""); // 首项留空，代表不设限制（Tous）
        if (items != null) {
            for (String item : items) {
                comboBox.addItem(item);
            }
        }
        comboBox.setSelectedItem(currentSelectedValue != null ? currentSelectedValue : "");
    }

    /**
     * 通用方法：将 List<TopItem> 转换为表格的 DefaultTableModel，注入数据并自动刷新表头
     */
    private void remplirJTableData(JTable table, List<DashboardEluData.TopItem> topItems, String labelHeader) {
        Vector<Vector<Object>> rowData = new Vector<>();
        if (topItems != null) {
            for (DashboardEluData.TopItem item : topItems) {
                Vector<Object> row = new Vector<>();
                row.add(item.getLabel());
                row.add(item.getValue());
                rowData.add(row);
            }
        }

        // 生成对齐项目业务的法文表头
        Vector<String> columnHeaders = new Vector<>();
        columnHeaders.add(labelHeader);
        columnHeaders.add("Nombre de licenciés");

        // 覆盖原表格模型，触发 Swing 自动重绘 UI
        table.setModel(new DefaultTableModel(rowData, columnHeaders));
    }

    /**
     * 工具方法：安全获取下拉框被选中的文本去除前后空格，若为空白则返回 null
     */
    private String getSelectedValue(JComboBox<String> comboBox) {
        String value = (String) comboBox.getSelectedItem();
        return (value == null || value.trim().isEmpty()) ? null : value.trim();
    }
    // endregion

    // region ---------méthodes pour activites----------

    // endregion

    // region ---------méthodes pour clubs----------

    /**
     * 俱乐部核心分页与多条件混合过滤刷新方法
     */
    private void rafraichirClubs() {
        try {
            // 安全提取四个过滤器的当前输入值
            String nomSaisi = txtNomClubRecherche.getText().trim();
            String regionSaisie = getSelectedValue(cbRegionClubFiltre);
            String villeSaisie = getSelectedValue(cbVilleClubRecherche);
            String fedSaisie = getSelectedValue(cbFederationClubFiltre);

            // 从 DAO 获取符合过滤条件的分页数据集
            Vector<Vector<Object>> data = clubDao.getClubsParPage(
                    clubPageCourante,
                    clubTaillePage,
                    nomSaisi.isEmpty() ? null : nomSaisi,
                    regionSaisie,
                    villeSaisie,
                    fedSaisie);

            // 装填中间的 JTable
            updateTableClubs(data);

            // 处理南部翻页栏的状态展示（lblPageInfoClub）
            int totalClubs = clubDao.getTotalCount(
                    nomSaisi.isEmpty() ? null : nomSaisi,
                    regionSaisie,
                    villeSaisie,
                    fedSaisie);
            int totalPages = (int) Math.ceil((double) totalClubs / clubTaillePage);
            if (totalPages == 0)
                totalPages = 1;

            lblPageInfoClub.setText("Page " + clubPageCourante + " / " + totalPages);

            // 控制翻页激活状态
            btnPrecedentClub.setEnabled(clubPageCourante > 1);
            btnSuivantClub.setEnabled(clubPageCourante < totalPages);

            // 联动初始化每页显示行数的下拉框选项（仿照日志和用户规范）
            initialiserComboBoxTailleClub(totalPages);

        } catch (SQLException e) {
            showError("Erreur lors du chargement des clubs : " + e.getMessage());
        }
    }

    /**
     * 动态生成并覆盖原有的俱乐部表格模型，刷新表头与视图
     */
    private void updateTableClubs(Vector<Vector<Object>> data) {
        Vector<String> headers = new Vector<>();
        headers.add("ID");
        headers.add("Nom Officiel");
        headers.add("Ville");
        headers.add("Code Fédération");
        headers.add("Fiche Complète");

        tableClub.setModel(new DefaultTableModel(data, headers));
    }

    /**
     * 初始化或更新俱乐部专属的分页行数选择组件
     */
    private void initialiserComboBoxTailleClub(int totalPages) {
        // 暂时移除监听，防止重填引起死循环
        isSuppressingEvents = true;

        cbLignesParPageClub.removeAllItems();
        cbLignesParPageClub.addItem(10);
        cbLignesParPageClub.addItem(30);
        cbLignesParPageClub.addItem(50);
        cbLignesParPageClub.addItem(100);

        // 维持当前管理员设定的每页行数
        cbLignesParPageClub.setSelectedItem(clubTaillePage);

        isSuppressingEvents = false;
    }

    /**
     * 辅助方法：动态加载表单所需的有效城市编码与运动项目联合会全称
     */
    private void chargerOptionsFormulaireClub() {
        try {
            isSuppressingEvents = true; // 锁定状态，避免重填组件触发多余监听

            cbAddFederationClub.removeAllItems();
            cbAddCodeCommuneClub.removeAllItems();

            // 1. 加载联合会：复用组员实现的 listerFederations 方法（返回的是 code 和 libelle）
            List<String[]> feds = clubDao.listerFederations();
            for (String[] f : feds) {
                // 拼接成 "代码 - 名称" 格式（例如: "F01 - Fédération Française de Football"）
                // 这样管理员既能看懂名字，后端也极易解析
                cbAddFederationClub.addItem(f[0] + " - " + f[1]);
            }

            // 2. 加载城市：从数据库中的 geographies 表动态获取所有有效城市
            // 为了不阻塞主线程，这里使用最基础的 JDBC 现场查询（如果嫌多可以加 LIMIT 或只查特定大区）
            String sqlCommunes = "SELECT code_commune, commune FROM geographies ORDER BY commune ASC";
            try (Connection conn = DbUtil.getConnection();
                    PreparedStatement ps = conn.prepareStatement(sqlCommunes);
                    ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    String code = rs.getString("code_commune");
                    String nomVille = rs.getString("commune");
                    // 拼接成 "邮编/内码 - 城市名" 格式（例如: "76540 - ROUEN"）
                    cbAddCodeCommuneClub.addItem(code + " - " + nomVille);
                }
            }

            isSuppressingEvents = false;
        } catch (Exception ex) {
            isSuppressingEvents = false;
            ex.printStackTrace();
            showError("Impossible de charger les dictionnaires du formulaire : " + ex.getMessage());
        }
    }

    /**
     * 核心补全：动态加载俱乐部主界面（Card8）的所有过滤器下拉框选项
     */
    private void chargerFiltresRechercheClub() {
        try {
            // 开启保护状态锁，防止 removeAllItems 或 addItem 时再次激活监听器造成死循环
            isSuppressingEvents = true;

            cbRegionClubFiltre.removeAllItems();
            cbVilleClubRecherche.removeAllItems();
            cbFederationClubFiltre.removeAllItems();

            // 默认第一项留空，代表不设限制（Tous）
            cbRegionClubFiltre.addItem("");
            cbVilleClubRecherche.addItem("");
            cbFederationClubFiltre.addItem("");

            // 1. 装填大区下拉框 (根据业务字典或组员提供的硬编码，注入常用大区)
            cbRegionClubFiltre.addItem("Normandie");
            cbRegionClubFiltre.addItem("Île-de-France");
            cbRegionClubFiltre.addItem("Bretagne");

            // 2. 装填城市模糊筛选下拉框 (从数据库的 geographies 表捞取有统计的城市名字)
            String sqlVilles = "SELECT DISTINCT commune FROM geographies ORDER BY commune ASC";
            try (Connection conn = DbUtil.getConnection();
                    PreparedStatement ps = conn.prepareStatement(sqlVilles);
                    ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String cityName = rs.getString("commune");
                    if (cityName != null && !cityName.isBlank()) {
                        cbVilleClubRecherche.addItem(cityName);
                    }
                }
            }

            // 3. 装填联合会下拉框 (复用已有的 listerFederations 方法)
            List<String[]> feds = clubDao.listerFederations();
            for (String[] f : feds) {
                // 下拉框需要展示人类可读的 libelle_federation 名字
                cbFederationClubFiltre.addItem(f[1]);
            }

            isSuppressingEvents = false;
        } catch (Exception ex) {
            isSuppressingEvents = false;
            ex.printStackTrace();
            System.err.println("Erreur lors du chargement des filtres du club : " + ex.getMessage());
        }
    }
    // endregion

    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Erreur", JOptionPane.ERROR_MESSAGE);
    }

    /**
     * Method generated by IntelliJ IDEA GUI Designer
     * >>> IMPORTANT!! <<<
     * DO NOT edit this method OR call it in your code!
     *
     * @noinspection ALL
     */
    private void $$$setupUI$$$() {
        final JPanel panel1 = new JPanel();
        panel1.setLayout(new GridLayoutManager(1, 1, new Insets(0, 0, 0, 0), -1, -1));
        rootPanel = new JPanel();
        rootPanel.setLayout(new BorderLayout(0, 0));
        panel1.add(rootPanel,
                new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null,
                        0, true));
        pnlNavigation = new JPanel();
        pnlNavigation.setLayout(new GridLayoutManager(6, 1, new Insets(0, 0, 0, 0), -1, -1, false, true));
        rootPanel.add(pnlNavigation, BorderLayout.WEST);
        btnGestionUtilisateurs = new JButton();
        btnGestionUtilisateurs.setHorizontalAlignment(0);
        btnGestionUtilisateurs.setLabel("<html><center>Gestion des<br>Utilisateurs</center></html>");
        btnGestionUtilisateurs.setText("<html><center>Gestion des<br>Utilisateurs</center></html>");
        btnGestionUtilisateurs.setVerticalAlignment(0);
        pnlNavigation.add(btnGestionUtilisateurs,
                new GridConstraints(2, 0, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null,
                        0, false));
        btnConsulterLogs = new JButton();
        btnConsulterLogs.setLabel("<html><center>Logs de<br>Connexion</center></html");
        btnConsulterLogs.setText("<html><center>Logs de<br>Connexion</center></html");
        pnlNavigation.add(btnConsulterLogs,
                new GridConstraints(1, 0, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null,
                        0, false));
        btnVoirStatistiques = new JButton();
        btnVoirStatistiques.setEnabled(true);
        btnVoirStatistiques.setInheritsPopupMenu(true);
        btnVoirStatistiques.setLabel("<html><center>Voir les<br>Statistiques</center></html>");
        btnVoirStatistiques.setText("<html><center>Voir les<br>Statistiques</center></html>");
        pnlNavigation.add(btnVoirStatistiques,
                new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null,
                        new Dimension(104, 40), null, 0, false));
        btnImportCSV = new JButton();
        btnImportCSV.setText("<html><center>Importer<br>via CSV</center></html>");
        pnlNavigation.add(btnImportCSV,
                new GridConstraints(3, 0, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null,
                        0, false));
        btnManageActivities = new JButton();
        btnManageActivities.setText("<html><center>Gestion des<br>Activités</center></html>");
        pnlNavigation.add(btnManageActivities,
                new GridConstraints(4, 0, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null,
                        0, false));
        btnGestionClub = new JButton();
        btnGestionClub.setText("<html><center>Gestion<br>des clubs</center></html>");
        pnlNavigation.add(btnGestionClub,
                new GridConstraints(5, 0, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null,
                        0, false));
        pnlEtat = new JPanel();
        pnlEtat.setLayout(new GridLayoutManager(2, 1, new Insets(0, 0, 0, 0), -1, -1));
        rootPanel.add(pnlEtat, BorderLayout.NORTH);
        pnlTopRow = new JPanel();
        pnlTopRow.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
        pnlTopRow.setOpaque(false);
        pnlEtat.add(pnlTopRow,
                new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null,
                        0, false));
        lblBienvenue = new JLabel();
        lblBienvenue.setText("Label");
        pnlTopRow.add(lblBienvenue);
        lblAdminName = new JLabel();
        lblAdminName.setText("Label");
        pnlTopRow.add(lblAdminName);
        pnlBottomRow = new JPanel();
        pnlBottomRow.setLayout(new BorderLayout(0, 0));
        pnlBottomRow.setOpaque(false);
        pnlEtat.add(pnlBottomRow,
                new GridConstraints(1, 0, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null,
                        0, false));
        lblDateCourante = new JLabel();
        lblDateCourante.setText("Label");
        pnlBottomRow.add(lblDateCourante, BorderLayout.CENTER);
        btnDeconnexion = new JButton();
        btnDeconnexion.setLabel("Déconnexion");
        btnDeconnexion.setText("Déconnexion");
        pnlBottomRow.add(btnDeconnexion, BorderLayout.EAST);
        pnlContenu = new JPanel();
        pnlContenu.setLayout(new CardLayout(0, 0));
        rootPanel.add(pnlContenu, BorderLayout.CENTER);
        pnlLogs = new JPanel();
        pnlLogs.setLayout(new BorderLayout(0, 0));
        pnlContenu.add(pnlLogs, "Card2");
        pnlLogsFilter = new JPanel();
        pnlLogsFilter.setLayout(new GridLayoutManager(3, 3, new Insets(0, 0, 0, 0), -1, -1));
        pnlLogs.add(pnlLogsFilter, BorderLayout.NORTH);
        lblDateRecherche = new JLabel();
        lblDateRecherche.setText("Date: ");
        pnlLogsFilter.add(lblDateRecherche,
                new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0,
                        false));
        lblIP = new JLabel();
        lblIP.setText("Adresse IP :");
        pnlLogsFilter.add(lblIP, new GridConstraints(1, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        txtDate = new JTextField();
        pnlLogsFilter.add(txtDate,
                new GridConstraints(0, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_FIXED, null,
                        new Dimension(150, -1), null, 0, false));
        btnFiltrerDate = new JButton();
        btnFiltrerDate.setText("Filtrer par date");
        pnlLogsFilter.add(btnFiltrerDate,
                new GridConstraints(0, 2, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        txtIP = new JTextField();
        pnlLogsFilter.add(txtIP,
                new GridConstraints(1, 1, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_FIXED, null,
                        new Dimension(150, -1), null, 0, false));
        btnRechercherIP = new JButton();
        btnRechercherIP.setText("Rechercher");
        pnlLogsFilter.add(btnRechercherIP,
                new GridConstraints(1, 2, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        lblIdentifiantFiltreLog = new JLabel();
        lblIdentifiantFiltreLog.setText("Identifiant : ");
        pnlLogsFilter.add(lblIdentifiantFiltreLog,
                new GridConstraints(2, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0,
                        false));
        txtIdentifiantFiltreLog = new JTextField();
        pnlLogsFilter.add(txtIdentifiantFiltreLog,
                new GridConstraints(2, 1, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_FIXED, null,
                        new Dimension(150, -1), null, 0, false));
        btnRechercherIdentifiant = new JButton();
        btnRechercherIdentifiant.setText("Rechercher");
        pnlLogsFilter.add(btnRechercherIdentifiant,
                new GridConstraints(2, 2, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        spLogs = new JScrollPane();
        pnlLogs.add(spLogs, BorderLayout.CENTER);
        table1 = new JTable();
        spLogs.setViewportView(table1);
        pnlPagination = new JPanel();
        pnlPagination.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
        pnlLogs.add(pnlPagination, BorderLayout.SOUTH);
        btnPrecedentLogs = new JButton();
        btnPrecedentLogs.setText("< Précédent");
        pnlPagination.add(btnPrecedentLogs);
        lblPageInfoLogs = new JLabel();
        lblPageInfoLogs.setText("Label");
        pnlPagination.add(lblPageInfoLogs);
        btnSuivantLogs = new JButton();
        btnSuivantLogs.setText("Suivant >");
        pnlPagination.add(btnSuivantLogs);
        cbLignesParPageLogs = new JComboBox();
        cbLignesParPageLogs.setToolTipText("Lignes par page :");
        pnlPagination.add(cbLignesParPageLogs);
        btnAppliquerPageLogs = new JButton();
        btnAppliquerPageLogs.setText("Appliquer");
        pnlPagination.add(btnAppliquerPageLogs);
        pnlStats = new JPanel();
        pnlStats.setLayout(new BorderLayout(0, 0));
        pnlContenu.add(pnlStats, "Card3");
        pnlStatsTabs = new JTabbedPane();
        pnlStats.add(pnlStatsTabs, BorderLayout.CENTER);
        pnlTopCommune = new JPanel();
        pnlTopCommune.setLayout(new BorderLayout(0, 0));
        pnlStatsTabs.addTab("Top Communes", pnlTopCommune);
        spTopCommune = new JScrollPane();
        pnlTopCommune.add(spTopCommune, BorderLayout.CENTER);
        tblTopCommune = new JTable();
        spTopCommune.setViewportView(tblTopCommune);
        pnlTopFederation = new JPanel();
        pnlTopFederation.setLayout(new BorderLayout(0, 0));
        pnlStatsTabs.addTab("Top Fédérations", pnlTopFederation);
        spTopFederation = new JScrollPane();
        pnlTopFederation.add(spTopFederation, BorderLayout.CENTER);
        tblTopFederation = new JTable();
        spTopFederation.setViewportView(tblTopFederation);
        pnlRepartitionAge = new JPanel();
        pnlRepartitionAge.setLayout(new BorderLayout(0, 0));
        pnlStatsTabs.addTab("Répartition par Âge", pnlRepartitionAge);
        spRepartitionAge = new JScrollPane();
        pnlRepartitionAge.add(spRepartitionAge, BorderLayout.CENTER);
        tblRepartitionAge = new JTable();
        spRepartitionAge.setViewportView(tblRepartitionAge);
        pnlStatsButtom = new JPanel();
        pnlStatsButtom.setLayout(new BorderLayout(0, 0));
        pnlStats.add(pnlStatsButtom, BorderLayout.SOUTH);
        pnlStatsKPIs = new JPanel();
        pnlStatsKPIs.setLayout(new GridLayoutManager(2, 1, new Insets(0, 0, 0, 0), -1, -1, true, false));
        pnlStatsButtom.add(pnlStatsKPIs, BorderLayout.NORTH);
        pnlStatsKPIsTop = new JPanel();
        pnlStatsKPIsTop.setLayout(new GridLayoutManager(1, 6, new Insets(0, 0, 0, 0), -1, -1, true, false));
        pnlStatsKPIs.add(pnlStatsKPIsTop,
                new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null,
                        0, false));
        lblTotLic = new JLabel();
        lblTotLic.setText("Total Licenciés:");
        pnlStatsKPIsTop.add(lblTotLic,
                new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_EAST, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0,
                        false));
        lblTotLicChiffre = new JLabel();
        lblTotLicChiffre.setText("0");
        pnlStatsKPIsTop.add(lblTotLicChiffre,
                new GridConstraints(0, 1, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0,
                        false));
        lblHomme = new JLabel();
        lblHomme.setText("Hommes: ");
        pnlStatsKPIsTop.add(lblHomme,
                new GridConstraints(0, 2, 1, 1, GridConstraints.ANCHOR_EAST, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0,
                        false));
        lblHommeChiffre = new JLabel();
        lblHommeChiffre.setText("0");
        pnlStatsKPIsTop.add(lblHommeChiffre,
                new GridConstraints(0, 3, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0,
                        false));
        lblFemme = new JLabel();
        lblFemme.setText("Femmes: ");
        pnlStatsKPIsTop.add(lblFemme,
                new GridConstraints(0, 4, 1, 1, GridConstraints.ANCHOR_EAST, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0,
                        false));
        lblFemmeChiffre = new JLabel();
        lblFemmeChiffre.setText("0");
        pnlStatsKPIsTop.add(lblFemmeChiffre,
                new GridConstraints(0, 5, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0,
                        false));
        pnlStatsKPIsButtom = new JPanel();
        pnlStatsKPIsButtom.setLayout(new GridLayoutManager(1, 6, new Insets(0, 0, 0, 0), -1, -1, true, false));
        pnlStatsKPIs.add(pnlStatsKPIsButtom,
                new GridConstraints(1, 0, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null,
                        0, false));
        lblCommune = new JLabel();
        lblCommune.setText("Communes: ");
        pnlStatsKPIsButtom.add(lblCommune,
                new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_EAST, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0,
                        false));
        lblCommnueChiffre = new JLabel();
        lblCommnueChiffre.setText("0");
        pnlStatsKPIsButtom.add(lblCommnueChiffre,
                new GridConstraints(0, 1, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0,
                        false));
        lblFederation = new JLabel();
        lblFederation.setText("Fédérations: ");
        pnlStatsKPIsButtom.add(lblFederation,
                new GridConstraints(0, 2, 1, 1, GridConstraints.ANCHOR_EAST, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0,
                        false));
        lblFederationChiffre = new JLabel();
        lblFederationChiffre.setText("0");
        pnlStatsKPIsButtom.add(lblFederationChiffre,
                new GridConstraints(0, 3, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0,
                        false));
        lblAgeDom = new JLabel();
        lblAgeDom.setText("Âge Dominant: ");
        pnlStatsKPIsButtom.add(lblAgeDom,
                new GridConstraints(0, 4, 1, 1, GridConstraints.ANCHOR_EAST, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0,
                        false));
        lblAgeDomChiffre = new JLabel();
        lblAgeDomChiffre.setText("N/A");
        pnlStatsKPIsButtom.add(lblAgeDomChiffre,
                new GridConstraints(0, 5, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0,
                        false));
        pnlStatsFilters = new JPanel();
        pnlStatsFilters.setLayout(new GridLayoutManager(1, 4, new Insets(0, 0, 0, 0), -1, -1, true, false));
        pnlStatsButtom.add(pnlStatsFilters, BorderLayout.SOUTH);
        pnlRegionFiltre = new JPanel();
        pnlRegionFiltre.setLayout(new GridLayoutManager(1, 2, new Insets(0, 0, 0, 0), -1, -1));
        pnlStatsFilters.add(pnlRegionFiltre,
                new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null,
                        0, false));
        lblRegionFiltre = new JLabel();
        lblRegionFiltre.setText("Region: ");
        pnlRegionFiltre.add(lblRegionFiltre,
                new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_EAST, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0,
                        false));
        cbRegion = new JComboBox();
        pnlRegionFiltre.add(cbRegion,
                new GridConstraints(0, 1, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, new Dimension(110, 25),
                        new Dimension(140, 25), new Dimension(140, 25), 0, false));
        pnlCommuneFiltre = new JPanel();
        pnlCommuneFiltre.setLayout(new GridLayoutManager(1, 2, new Insets(0, 0, 0, 0), -1, -1));
        pnlStatsFilters.add(pnlCommuneFiltre,
                new GridConstraints(0, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null,
                        0, false));
        lblCommnueFiltre = new JLabel();
        lblCommnueFiltre.setText("Commune: ");
        pnlCommuneFiltre.add(lblCommnueFiltre,
                new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_EAST, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0,
                        false));
        cbCommune = new JComboBox();
        pnlCommuneFiltre.add(cbCommune,
                new GridConstraints(0, 1, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, new Dimension(110, 25),
                        new Dimension(140, 25), new Dimension(140, 25), 0, false));
        pnlFederationFiltre = new JPanel();
        pnlFederationFiltre.setLayout(new GridLayoutManager(1, 2, new Insets(0, 0, 0, 0), -1, -1));
        pnlStatsFilters.add(pnlFederationFiltre,
                new GridConstraints(0, 2, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null,
                        0, false));
        lblFederationFiltre = new JLabel();
        lblFederationFiltre.setText("Fédération: ");
        pnlFederationFiltre.add(lblFederationFiltre,
                new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_EAST, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0,
                        false));
        cbFederation = new JComboBox();
        pnlFederationFiltre.add(cbFederation,
                new GridConstraints(0, 1, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, new Dimension(110, 25),
                        new Dimension(140, 25), new Dimension(140, 25), 0, false));
        final JPanel panel2 = new JPanel();
        panel2.setLayout(new GridLayoutManager(1, 2, new Insets(0, 0, 0, 0), -1, -1));
        pnlStatsFilters.add(panel2,
                new GridConstraints(0, 3, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null,
                        0, false));
        lblGenreFiltre = new JLabel();
        lblGenreFiltre.setText("Genre: ");
        panel2.add(lblGenreFiltre,
                new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_EAST, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0,
                        false));
        cbGenre = new JComboBox();
        panel2.add(cbGenre,
                new GridConstraints(0, 1, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, new Dimension(80, 25),
                        new Dimension(100, 25), new Dimension(100, 25), 0, false));
        pnlUsers = new JPanel();
        pnlUsers.setLayout(new BorderLayout(0, 0));
        pnlContenu.add(pnlUsers, "Card1");
        pnlUsersTop = new JPanel();
        pnlUsersTop.setLayout(new GridLayoutManager(1, 1, new Insets(0, 0, 0, 0), -1, -1));
        pnlUsers.add(pnlUsersTop, BorderLayout.NORTH);
        pnlRechercheUser = new JPanel();
        pnlRechercheUser.setLayout(new GridLayoutManager(2, 3, new Insets(0, 0, 0, 0), -1, -1));
        pnlUsersTop.add(pnlRechercheUser,
                new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null,
                        0, false));
        txtRechercheUser = new JTextField();
        pnlRechercheUser.add(txtRechercheUser,
                new GridConstraints(0, 1, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_FIXED, null,
                        new Dimension(150, -1), null, 0, false));
        btnRechercher = new JButton();
        btnRechercher.setLabel("Recherche");
        btnRechercher.setText("Recherche");
        pnlRechercheUser.add(btnRechercher,
                new GridConstraints(0, 2, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        lblRechercherUser = new JLabel();
        lblRechercherUser.setText("Rechercher par l'identifiant: ");
        pnlRechercheUser.add(lblRechercherUser,
                new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0,
                        false));
        lblFiltreRole = new JLabel();
        lblFiltreRole.setText("Filtrer par le rôle: ");
        pnlRechercheUser.add(lblFiltreRole,
                new GridConstraints(1, 0, 1, 1, GridConstraints.ANCHOR_EAST, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0,
                        false));
        cbRoleFiltre = new JComboBox();
        pnlRechercheUser.add(cbRoleFiltre,
                new GridConstraints(1, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null,
                        new Dimension(468, 34), null, 0, false));
        btnAppliquerFiltre = new JButton();
        btnAppliquerFiltre.setLabel("Appliquer");
        btnAppliquerFiltre.setText("Appliquer");
        pnlRechercheUser.add(btnAppliquerFiltre,
                new GridConstraints(1, 2, 1, 1, GridConstraints.ANCHOR_EAST, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        spUsers = new JScrollPane();
        spUsers.setEnabled(true);
        spUsers.setHorizontalScrollBarPolicy(32);
        spUsers.setVerticalScrollBarPolicy(21);
        pnlUsers.add(spUsers, BorderLayout.CENTER);
        tblUsers = new JTable();
        spUsers.setViewportView(tblUsers);
        pnlUsersBottom = new JPanel();
        pnlUsersBottom.setLayout(new GridLayoutManager(2, 2, new Insets(0, 0, 0, 0), -1, -1));
        pnlUsers.add(pnlUsersBottom, BorderLayout.SOUTH);
        pnlPaginationUser = new JPanel();
        pnlPaginationUser.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
        pnlUsersBottom.add(pnlPaginationUser,
                new GridConstraints(0, 0, 1, 2, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null,
                        0, false));
        btnPrecedentUser = new JButton();
        btnPrecedentUser.setText("< Précédent");
        pnlPaginationUser.add(btnPrecedentUser);
        lblPageInfoUser = new JLabel();
        lblPageInfoUser.setText("Label");
        pnlPaginationUser.add(lblPageInfoUser);
        btnSuivantUser = new JButton();
        btnSuivantUser.setText("Suivant >");
        pnlPaginationUser.add(btnSuivantUser);
        cbLignesParPageUser = new JComboBox();
        cbLignesParPageUser.setToolTipText("Lignes par page :");
        pnlPaginationUser.add(cbLignesParPageUser);
        btnAppliquerPageUser = new JButton();
        btnAppliquerPageUser.setText("Appliquer");
        pnlPaginationUser.add(btnAppliquerPageUser);
        pnlCRUDUser = new JPanel();
        pnlCRUDUser.setLayout(new GridLayoutManager(1, 3, new Insets(0, 0, 0, 0), -1, -1));
        pnlUsersBottom.add(pnlCRUDUser,
                new GridConstraints(1, 0, 1, 2, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null,
                        0, false));
        btnModifierUser = new JButton();
        btnModifierUser.setText("Modifier");
        pnlCRUDUser.add(btnModifierUser,
                new GridConstraints(0, 2, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        btnSupprimerUser = new JButton();
        btnSupprimerUser.setText("Supprimer");
        pnlCRUDUser.add(btnSupprimerUser,
                new GridConstraints(0, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        btnAjouterUser = new JButton();
        btnAjouterUser.setText("Ajouter");
        pnlCRUDUser.add(btnAjouterUser,
                new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        pnlAddUser = new JPanel();
        pnlAddUser.setLayout(new GridLayoutManager(4, 1, new Insets(50, 50, 20, 50), -1, -1, false, true));
        pnlContenu.add(pnlAddUser, "Card4");
        pnlIdentifiant = new JPanel();
        pnlIdentifiant.setLayout(new GridLayoutManager(1, 3, new Insets(0, 0, 0, 0), -1, -1));
        pnlAddUser.add(pnlIdentifiant,
                new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        lblIdentifiant = new JLabel();
        lblIdentifiant.setHorizontalAlignment(2);
        lblIdentifiant.setHorizontalTextPosition(0);
        lblIdentifiant.setText("Identifiant: ");
        pnlIdentifiant.add(lblIdentifiant,
                new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, new Dimension(89, 17),
                        new Dimension(89, 17), new Dimension(89, 17), 0, false));
        final Spacer spacer1 = new Spacer();
        pnlIdentifiant.add(spacer1,
                new GridConstraints(0, 2, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH,
                        GridConstraints.SIZEPOLICY_CAN_GROW, 1, new Dimension(32, -1), new Dimension(32, -1),
                        new Dimension(32, -1), 0, false));
        txtIdentifiant = new JTextField();
        txtIdentifiant.setText("");
        pnlIdentifiant.add(txtIdentifiant,
                new GridConstraints(0, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_FIXED, null,
                        new Dimension(400, -1), null, 0, false));
        pnlMDP = new JPanel();
        pnlMDP.setLayout(new GridLayoutManager(1, 3, new Insets(0, 0, 0, 0), -1, -1));
        pnlAddUser.add(pnlMDP,
                new GridConstraints(1, 0, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null,
                        0, false));
        lblMDP = new JLabel();
        lblMDP.setHorizontalAlignment(2);
        lblMDP.setHorizontalTextPosition(0);
        lblMDP.setText("mot de passe: ");
        pnlMDP.add(lblMDP,
                new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, new Dimension(89, 17),
                        new Dimension(89, 17), new Dimension(89, 17), 0, false));
        txtMDP = new JPasswordField();
        pnlMDP.add(txtMDP,
                new GridConstraints(0, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_FIXED, null,
                        new Dimension(400, -1), null, 0, false));
        btnTogglePassword = new JButton();
        btnTogglePassword.setHorizontalTextPosition(0);
        btnTogglePassword.setText("Button");
        pnlMDP.add(btnTogglePassword,
                new GridConstraints(0, 2, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, new Dimension(30, 30),
                        new Dimension(30, 30), new Dimension(30, 30), 0, false));
        pnlRole = new JPanel();
        pnlRole.setLayout(new GridLayoutManager(1, 3, new Insets(0, 0, 0, 0), -1, -1));
        pnlAddUser.add(pnlRole,
                new GridConstraints(2, 0, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null,
                        0, false));
        lblRole = new JLabel();
        lblRole.setHorizontalAlignment(2);
        lblRole.setHorizontalTextPosition(0);
        lblRole.setText("Role: ");
        lblRole.setVerticalAlignment(0);
        lblRole.setVerticalTextPosition(0);
        pnlRole.add(lblRole,
                new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, new Dimension(89, 17),
                        new Dimension(89, 17), new Dimension(89, 17), 0, false));
        cbRole = new JComboBox();
        pnlRole.add(cbRole,
                new GridConstraints(0, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_FIXED, null,
                        new Dimension(400, -1), null, 0, false));
        final Spacer spacer2 = new Spacer();
        pnlRole.add(spacer2,
                new GridConstraints(0, 2, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_CAN_GROW, 1, new Dimension(32, -1), new Dimension(32, -1),
                        new Dimension(32, -1), 0, false));
        pnlAddUserButtom = new JPanel();
        pnlAddUserButtom.setLayout(new GridLayoutManager(1, 2, new Insets(0, 0, 0, 0), -1, -1));
        pnlAddUser.add(pnlAddUserButtom,
                new GridConstraints(3, 0, 1, 1, GridConstraints.ANCHOR_NORTH, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null,
                        0, false));
        btnEnregistrer = new JButton();
        btnEnregistrer.setHorizontalAlignment(0);
        btnEnregistrer.setHorizontalTextPosition(0);
        btnEnregistrer.setText("Enregistrer");
        pnlAddUserButtom.add(btnEnregistrer,
                new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_FIXED, null, new Dimension(218, 34), null, 0, false));
        btnAnnuler = new JButton();
        btnAnnuler.setText("Annuler");
        pnlAddUserButtom.add(btnAnnuler,
                new GridConstraints(0, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_FIXED, null, new Dimension(218, 34), null, 0, false));
        pnlImportCSV = new JPanel();
        pnlImportCSV.setLayout(new GridLayoutManager(2, 1, new Insets(0, 0, 0, 0), -1, -1));
        pnlContenu.add(pnlImportCSV, "Card5");
        lblImportTitle = new JLabel();
        lblImportTitle.setText("Mise à jour de la base de données");
        lblImportTitle.setVerticalTextPosition(0);
        pnlImportCSV.add(lblImportTitle,
                new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, null, null, null,
                        0, false));
        pnlSlot = new JPanel();
        pnlSlot.setLayout(new GridLayoutManager(4, 3, new Insets(50, 50, 20, 50), -1, -1));
        pnlImportCSV.add(pnlSlot,
                new GridConstraints(1, 0, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null,
                        0, false));
        lblSlotClub = new JLabel();
        lblSlotClub.setText("Données Clubs (CSV) :");
        pnlSlot.add(lblSlotClub, new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        txtFilePathClub = new JTextField();
        txtFilePathClub.setEditable(false);
        pnlSlot.add(txtFilePathClub,
                new GridConstraints(0, 1, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_FIXED, null,
                        new Dimension(150, -1), null, 0, false));
        btnBrowseClub = new JButton();
        btnBrowseClub.setText("Parcourir...");
        pnlSlot.add(btnBrowseClub,
                new GridConstraints(0, 2, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        lblSlotLicence = new JLabel();
        lblSlotLicence.setText("Données Licences (CSV) :");
        pnlSlot.add(lblSlotLicence,
                new GridConstraints(1, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0,
                        false));
        txtFilePathLicence = new JTextField();
        txtFilePathLicence.setEditable(false);
        pnlSlot.add(txtFilePathLicence,
                new GridConstraints(1, 1, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_FIXED, null,
                        new Dimension(150, -1), null, 0, false));
        btnBrowseLicence = new JButton();
        btnBrowseLicence.setText("Parcourir...");
        pnlSlot.add(btnBrowseLicence,
                new GridConstraints(1, 2, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        lblSlotFederation = new JLabel();
        lblSlotFederation.setText("Liste Fédérations (XLSX) :");
        pnlSlot.add(lblSlotFederation,
                new GridConstraints(2, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0,
                        false));
        txtFilePathFederation = new JTextField();
        txtFilePathFederation.setEditable(false);
        pnlSlot.add(txtFilePathFederation,
                new GridConstraints(2, 1, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_FIXED, null,
                        new Dimension(150, -1), null, 0, false));
        btnBrowseFederation = new JButton();
        btnBrowseFederation.setText("Parcourir...");
        pnlSlot.add(btnBrowseFederation,
                new GridConstraints(2, 2, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        btnExecuteImport = new JButton();
        btnExecuteImport.setText("Lancer la mise à jour");
        btnExecuteImport.setVerticalAlignment(0);
        pnlSlot.add(btnExecuteImport,
                new GridConstraints(3, 1, 1, 1, GridConstraints.ANCHOR_NORTH, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        pnlActivities = new JPanel();
        pnlActivities.setLayout(new GridLayoutManager(1, 1, new Insets(0, 0, 0, 0), -1, -1));
        pnlContenu.add(pnlActivities, "Card6");
        pnlGestionClub = new JPanel();
        pnlGestionClub.setLayout(new BorderLayout(0, 0));
        pnlContenu.add(pnlGestionClub, "Card8");
        pnlClubFiltrer = new JPanel();
        pnlClubFiltrer.setLayout(new GridLayoutManager(4, 3, new Insets(0, 0, 0, 0), -1, -1, false, true));
        pnlGestionClub.add(pnlClubFiltrer, BorderLayout.NORTH);
        lblRegionClubFiltre = new JLabel();
        lblRegionClubFiltre.setText("Région :");
        pnlClubFiltrer.add(lblRegionClubFiltre,
                new GridConstraints(1, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0,
                        false));
        txtNomClubRecherche = new JTextField();
        pnlClubFiltrer.add(txtNomClubRecherche,
                new GridConstraints(0, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_FIXED, null,
                        new Dimension(150, -1), null, 0, false));
        lblVilleClubFiltre = new JLabel();
        lblVilleClubFiltre.setText("Ville :");
        pnlClubFiltrer.add(lblVilleClubFiltre,
                new GridConstraints(2, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0,
                        false));
        btnVilleClubFiltre = new JButton();
        btnVilleClubFiltre.setText("Appliquer");
        pnlClubFiltrer.add(btnVilleClubFiltre,
                new GridConstraints(2, 2, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        lblFederationClubFiltre = new JLabel();
        lblFederationClubFiltre.setText("Fédération :");
        pnlClubFiltrer.add(lblFederationClubFiltre,
                new GridConstraints(3, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0,
                        false));
        btnFederationClubFiltre = new JButton();
        btnFederationClubFiltre.setText("Appliquer");
        pnlClubFiltrer.add(btnFederationClubFiltre,
                new GridConstraints(3, 2, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        cbVilleClubRecherche = new JComboBox();
        pnlClubFiltrer.add(cbVilleClubRecherche,
                new GridConstraints(2, 1, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0,
                        false));
        cbFederationClubFiltre = new JComboBox();
        pnlClubFiltrer.add(cbFederationClubFiltre,
                new GridConstraints(3, 1, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0,
                        false));
        cbRegionClubFiltre = new JComboBox();
        pnlClubFiltrer.add(cbRegionClubFiltre,
                new GridConstraints(1, 1, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0,
                        false));
        lblNomClubRecherche = new JLabel();
        lblNomClubRecherche.setText("Nom du club :");
        pnlClubFiltrer.add(lblNomClubRecherche,
                new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0,
                        false));
        btnRegionClubFiltre = new JButton();
        btnRegionClubFiltre.setText("Appliquer");
        pnlClubFiltrer.add(btnRegionClubFiltre,
                new GridConstraints(1, 2, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        btnNomClubRecherche = new JButton();
        btnNomClubRecherche.setText("Recherche");
        pnlClubFiltrer.add(btnNomClubRecherche,
                new GridConstraints(0, 2, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        spClub = new JScrollPane();
        pnlGestionClub.add(spClub, BorderLayout.CENTER);
        tableClub = new JTable();
        spClub.setViewportView(tableClub);
        pnlClubBotton = new JPanel();
        pnlClubBotton.setLayout(new GridLayoutManager(2, 1, new Insets(0, 0, 0, 0), -1, -1));
        pnlGestionClub.add(pnlClubBotton, BorderLayout.SOUTH);
        pnlPaginationClub = new JPanel();
        pnlPaginationClub.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
        pnlClubBotton.add(pnlPaginationClub,
                new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null,
                        0, false));
        btnPrecedentClub = new JButton();
        btnPrecedentClub.setText("< Précédent");
        pnlPaginationClub.add(btnPrecedentClub);
        lblPageInfoClub = new JLabel();
        lblPageInfoClub.setText("Label");
        pnlPaginationClub.add(lblPageInfoClub);
        btnSuivantClub = new JButton();
        btnSuivantClub.setText("Suivant >");
        pnlPaginationClub.add(btnSuivantClub);
        cbLignesParPageClub = new JComboBox();
        cbLignesParPageClub.setToolTipText("Lignes par page :");
        pnlPaginationClub.add(cbLignesParPageClub);
        btnAppliquerPageClub = new JButton();
        btnAppliquerPageClub.setText("Appliquer");
        pnlPaginationClub.add(btnAppliquerPageClub);
        pnlCRUDClub = new JPanel();
        pnlCRUDClub.setLayout(new GridLayoutManager(1, 3, new Insets(0, 0, 0, 0), -1, -1));
        pnlClubBotton.add(pnlCRUDClub,
                new GridConstraints(1, 0, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null,
                        0, false));
        btnSupprimerClub = new JButton();
        btnSupprimerClub.setText("Supprimer");
        pnlCRUDClub.add(btnSupprimerClub,
                new GridConstraints(0, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        btnAjouterClub = new JButton();
        btnAjouterClub.setText("Ajouter");
        pnlCRUDClub.add(btnAjouterClub,
                new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        btnModifierClub = new JButton();
        btnModifierClub.setText("Modifier");
        pnlCRUDClub.add(btnModifierClub,
                new GridConstraints(0, 2, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        pnlAddClub = new JPanel();
        pnlAddClub.setLayout(new GridLayoutManager(2, 1, new Insets(50, 50, 20, 50), -1, -1));
        pnlContenu.add(pnlAddClub, "Card7");
        pnlAddInfoClub = new JPanel();
        pnlAddInfoClub.setLayout(new GridLayoutManager(6, 2, new Insets(0, 0, 0, 0), -1, -1));
        pnlAddClub.add(pnlAddInfoClub,
                new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null,
                        0, false));
        lblAddCodeClub = new JLabel();
        lblAddCodeClub.setText("Code du club: ");
        pnlAddInfoClub.add(lblAddCodeClub,
                new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0,
                        false));
        txtAddCodeClub = new JTextField();
        pnlAddInfoClub.add(txtAddCodeClub,
                new GridConstraints(0, 1, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_FIXED, null,
                        new Dimension(150, -1), null, 0, false));
        lblAddNomClub = new JLabel();
        lblAddNomClub.setText("Nom du club: ");
        pnlAddInfoClub.add(lblAddNomClub,
                new GridConstraints(1, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0,
                        false));
        txtAddNomClub = new JTextField();
        pnlAddInfoClub.add(txtAddNomClub,
                new GridConstraints(1, 1, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_FIXED, null,
                        new Dimension(150, -1), null, 0, false));
        lblAddTelephoneClub = new JLabel();
        lblAddTelephoneClub.setText("Téléphone: ");
        pnlAddInfoClub.add(lblAddTelephoneClub,
                new GridConstraints(2, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0,
                        false));
        txtAddTelephoneClub = new JTextField();
        pnlAddInfoClub.add(txtAddTelephoneClub,
                new GridConstraints(2, 1, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_FIXED, null,
                        new Dimension(150, -1), null, 0, false));
        lblAddCodeCommuneClub = new JLabel();
        lblAddCodeCommuneClub.setText("Code Commune: ");
        pnlAddInfoClub.add(lblAddCodeCommuneClub,
                new GridConstraints(4, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0,
                        false));
        cbAddCodeCommuneClub = new JComboBox();
        pnlAddInfoClub.add(cbAddCodeCommuneClub,
                new GridConstraints(4, 1, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0,
                        false));
        lblAddFederationClub = new JLabel();
        lblAddFederationClub.setText("Fédération: ");
        pnlAddInfoClub.add(lblAddFederationClub,
                new GridConstraints(5, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0,
                        false));
        cbAddFederationClub = new JComboBox();
        pnlAddInfoClub.add(cbAddFederationClub,
                new GridConstraints(5, 1, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0,
                        false));
        lblAddSiteClub = new JLabel();
        lblAddSiteClub.setText("Site Web: ");
        pnlAddInfoClub.add(lblAddSiteClub,
                new GridConstraints(3, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0,
                        false));
        txtAddSiteClub = new JTextField();
        pnlAddInfoClub.add(txtAddSiteClub,
                new GridConstraints(3, 1, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_FIXED, null,
                        new Dimension(150, -1), null, 0, false));
        pnlAddClubBouttons = new JPanel();
        pnlAddClubBouttons.setLayout(new GridLayoutManager(1, 2, new Insets(0, 0, 0, 0), -1, -1));
        pnlAddClub.add(pnlAddClubBouttons,
                new GridConstraints(1, 0, 1, 1, GridConstraints.ANCHOR_NORTH, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null,
                        0, false));
        btnEnregistrerClub = new JButton();
        btnEnregistrerClub.setHorizontalAlignment(0);
        btnEnregistrerClub.setHorizontalTextPosition(0);
        btnEnregistrerClub.setText("Enregistrer");
        pnlAddClubBouttons.add(btnEnregistrerClub,
                new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_FIXED, null, new Dimension(218, 34), null, 0, false));
        btnAnnulerClub = new JButton();
        btnAnnulerClub.setText("Annuler");
        pnlAddClubBouttons.add(btnAnnulerClub,
                new GridConstraints(0, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_FIXED, null, new Dimension(218, 34), null, 0, false));
        lblIdentifiant.setLabelFor(txtIdentifiant);
        lblMDP.setLabelFor(txtMDP);
        lblRole.setLabelFor(cbRole);
    }

    private void createUIComponents() {
        // TODO: place custom component creation code here
    }
}
