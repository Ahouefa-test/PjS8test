package com.club.admin;

import com.club.model.User;
import com.club.service.AuthService;
import com.intellij.uiDesigner.core.GridConstraints;
import com.intellij.uiDesigner.core.GridLayoutManager;
import com.intellij.uiDesigner.core.Spacer;

import javax.swing.*;
import javax.swing.plaf.FontUIResource;
import javax.swing.text.StyleContext;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.sql.SQLException;
import java.util.Locale;
import java.util.Optional;

public class LoginForm extends JFrame {
    private JPanel rootPanel;
    private JPanel pnlMessageLogin;
    private JPanel pnlIdentifiantLogin;
    private JPanel pnlMDPLogin;
    private JPanel pnlButtomLogin;
    private JLabel lblIdentifiant;
    private JTextField txtIdentifiant;
    private JPasswordField txtMotDePasse;
    private JButton btnTogglePassword;
    private JLabel lblMessage;
    private JButton btnLogin;
    private JButton btnQuitter;
    private JLabel lblMotDePasse;
    private JLabel lblConnexion;
    private final AuthService authService = new AuthService();
    private final com.club.dao.JournauxAccesDao jAccesDao = new com.club.dao.JournauxAccesDao();
    private ImageIcon rawIconOpen = new ImageIcon(getClass().getResource("/icons/eye.png"));
    private ImageIcon rawIconClose = new ImageIcon(getClass().getResource("/icons/eye-close.png"));

    public LoginForm() {
        $$$setupUI$$$();
        setContentPane(rootPanel);
        setTitle("Authentification - Club de Sport");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initCustomUI();

        initListeners();

        pack();
        setLocationRelativeTo(null);
    }

    private void initCustomUI() {
        // 设置标题字体
        lblConnexion.setFont(new Font("Segoe UI", Font.BOLD, 24));

        // 初始密码框状态
        // 占位符设置 (Identifiant & Password)
        setupPlaceholder(txtIdentifiant, "xx@example.com");
        setupPlaceholder(txtMotDePasse, "Mot de passe (12+ car., 1 Maj, 1 Chiffre, 1 Spécial)");
        ImageIcon iconClose = new ImageIcon(rawIconClose.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH));
        btnTogglePassword.setIcon(iconClose);
        btnTogglePassword.setText(""); // 清空文字
        btnTogglePassword.setBorderPainted(false); // 去掉边框
        btnTogglePassword.setContentAreaFilled(false); // 去掉背景色

        // 设置默认确认按钮，按回车即可登录
        getRootPane().setDefaultButton(btnLogin);
    }

    private void initListeners() {
        ImageIcon iconOpen = new ImageIcon(rawIconOpen.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH));
        ImageIcon iconClose = new ImageIcon(rawIconClose.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH));
        // 密码明文/密文切换逻辑
        btnTogglePassword.addActionListener(e -> {
            String currentText = new String(txtMotDePasse.getPassword());
            String placeholder = "Mot de passe (12+ car., 1 Maj, 1 Chiffre, 1 Spécial)";
            // 如果当前内容是占位符，或者内容为空，点击无效
            if (currentText.equals(placeholder) || currentText.isEmpty()) {
                return;
            }
            // 正常的明文/密文切换
            if (txtMotDePasse.getEchoChar() == (char) 0) {
                txtMotDePasse.setEchoChar('*');
                btnTogglePassword.setIcon(iconClose); // 切换到闭眼状态
            } else {
                txtMotDePasse.setEchoChar((char) 0);
                btnTogglePassword.setIcon(iconOpen); // 切换到睁眼状态
            }
        });
        // 登录按钮逻辑
        btnLogin.addActionListener(e -> handleLogin());
        // 退出按钮
        btnQuitter.addActionListener(e -> System.exit(0));
    }

    private void handleLogin() {
        String email = txtIdentifiant.getText().trim();
        String password = new String(txtMotDePasse.getPassword());
        String pwdPlaceholder = "Mot de passe (12+ car., 1 Maj, 1 Chiffre, 1 Spécial)";
        String emailPlaceholder = "xx@example.com";

        if (email.isEmpty() || email.equals(emailPlaceholder) ||
                password.isEmpty() || password.equals(pwdPlaceholder)) {
            showErrorMessage("Veuillez remplir tous les champs.");
            journaliserAction("CONNEXION", email, "ECHEC", "Champs non remplis dans l'interface Graphique");
            return;
        }

        try {
            // 调用组员编写的 AuthService 进行校验
            Optional<User> userOpt = authService.login(email, password);

            if (userOpt.isPresent()) {
                User user = userOpt.get();
                // 规范化角色判断
                String role = AuthService.normalizeRole(user.getUserType());

                if ("ADMIN".equals(role)) {
                    this.dispose(); // 关闭当前窗口
                    // 管理员登录成功日志
                    journaliserAction("CONNEXION", email, "SUCCES", "Connexion reussie via interface Client Lourd");
                    // 获取当前登录用户的 Email
                    String currentUserEmail = user.getEmail();
                    // 进入主管理后台, 将 Email 传递给构造函数
                    SwingUtilities.invokeLater(() -> new AdminDashboardForm(currentUserEmail).setVisible(true));
                } else {
                    showErrorMessage("Accès refusé : Réservé aux administrateurs.");
                    // 角色不对导致拒绝登录日志
                    journaliserAction("CONNEXION", email, "ECHEC", "Acces refuse : Role [" + role + "] non autorise");
                }
            } else {
                showErrorMessage("Identifiant ou mot de passe incorrect.");
                // 账号密码错误日志
                journaliserAction("CONNEXION", email, "ECHEC", "Identifiant ou mot de passe incorrect");
            }
        } catch (SQLException ex) {
            showErrorMessage("Erreur de connexion à la base de données.");
            // 5. 数据库异常日志
            journaliserAction("CONNEXION", email, "ECHEC", "Erreur SQL : " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    private void showErrorMessage(String msg) {
        lblMessage.setText("<html><font color='red'>" + msg + "</font></html>");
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

    private void journaliserAction(String typeAction, String email, String statut, String details) {
        String ip = "127.0.0.1"; // 默认缺省 IP
        try {
            // 动态遍历并抓取 Docker 容器内的真实 eth0 虚拟网卡 IP
            java.util.Enumeration<java.net.NetworkInterface> interfaces = java.net.NetworkInterface
                    .getNetworkInterfaces();
            while (interfaces.hasMoreElements()) {
                java.net.NetworkInterface iface = interfaces.nextElement();

                // 过滤未启动或回环网卡
                if (!iface.isUp() || iface.isLoopback()) {
                    continue;
                }

                // 匹配 Docker 容器常见网卡前缀
                if (iface.getName().contains("eth") || iface.getName().contains("wlan")
                        || iface.getName().contains("en")) {
                    java.util.Enumeration<java.net.InetAddress> addresses = iface.getInetAddresses();
                    while (addresses.hasMoreElements()) {
                        java.net.InetAddress addr = addresses.nextElement();

                        // 仅抓取 IPv4 地址
                        if (addr instanceof java.net.Inet4Address) {
                            ip = addr.getHostAddress();
                            break;
                        }
                    }
                }
            }
        } catch (Exception e) {
            System.err.println(
                    "Impossible de résoudre l'IP du conteneur dans LoginForm, utilisation de l'IP par défaut.");
        }

        try {
            String emailPlaceholder = "xx@example.com";
            String identifiantPourJournal = (email == null || email.equals(emailPlaceholder)) ? null : email.trim();

            // 调用组员提供的 5 参数通用方法落库
            jAccesDao.enregistrer(ip, identifiantPourJournal, typeAction, statut, details);
        } catch (Exception e) {
            System.err.println("Impossible d'écrire dans journaux_acces depuis LoginForm");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        // 建议在事件分发线程中启动 UI
        SwingUtilities.invokeLater(() -> {
            new LoginForm().setVisible(true);
        });
    }

    /**
     * Method generated by IntelliJ IDEA GUI Designer
     * >>> IMPORTANT!! <<<
     * DO NOT edit this method OR call it in your code!
     *
     * @noinspection ALL
     */
    private void $$$setupUI$$$() {
        rootPanel = new JPanel();
        rootPanel.setLayout(new GridLayoutManager(5, 1, new Insets(30, 50, 0, 50), -1, -1));
        lblConnexion = new JLabel();
        Font lblConnexionFont = this.$$$getFont$$$(null, Font.BOLD, 24, lblConnexion.getFont());
        if (lblConnexionFont != null)
            lblConnexion.setFont(lblConnexionFont);
        lblConnexion.setText("Connexion");
        rootPanel.add(lblConnexion,
                new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0,
                        false));
        pnlIdentifiantLogin = new JPanel();
        pnlIdentifiantLogin.setLayout(new GridLayoutManager(1, 3, new Insets(0, 0, 0, 0), -1, -1));
        rootPanel.add(pnlIdentifiantLogin,
                new GridConstraints(1, 0, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null,
                        0, false));
        lblIdentifiant = new JLabel();
        lblIdentifiant.setText("Identifiant: ");
        pnlIdentifiantLogin.add(lblIdentifiant,
                new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, new Dimension(89, 17),
                        new Dimension(89, 17), new Dimension(89, 17), 0, false));
        txtIdentifiant = new JTextField();
        pnlIdentifiantLogin.add(txtIdentifiant,
                new GridConstraints(0, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, new Dimension(-1, 30),
                        new Dimension(453, 30), new Dimension(-1, 30), 0, false));
        final Spacer spacer1 = new Spacer();
        pnlIdentifiantLogin.add(spacer1,
                new GridConstraints(0, 2, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_CAN_GROW, 1, null, new Dimension(31, -1), null, 0, false));
        pnlMDPLogin = new JPanel();
        pnlMDPLogin.setLayout(new GridLayoutManager(1, 3, new Insets(0, 0, 0, 0), -1, -1));
        rootPanel.add(pnlMDPLogin,
                new GridConstraints(2, 0, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null,
                        0, false));
        lblMotDePasse = new JLabel();
        lblMotDePasse.setText("mot de passe: ");
        pnlMDPLogin.add(lblMotDePasse,
                new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, new Dimension(89, 17),
                        new Dimension(89, 17), new Dimension(89, 17), 0, false));
        txtMotDePasse = new JPasswordField();
        pnlMDPLogin.add(txtMotDePasse,
                new GridConstraints(0, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL,
                        GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_FIXED, new Dimension(-1, 30),
                        new Dimension(150, 30), new Dimension(-1, 30), 0, false));
        btnTogglePassword = new JButton();
        btnTogglePassword.setText(" ");
        pnlMDPLogin.add(btnTogglePassword,
                new GridConstraints(0, 2, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_FIXED, new Dimension(-1, 30), new Dimension(30, 30),
                        new Dimension(-1, 30), 0, false));
        pnlMessageLogin = new JPanel();
        pnlMessageLogin.setLayout(new GridLayoutManager(1, 1, new Insets(0, 0, 0, 0), -1, -1));
        rootPanel.add(pnlMessageLogin,
                new GridConstraints(3, 0, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null,
                        0, false));
        lblMessage = new JLabel();
        lblMessage.setText(" ");
        pnlMessageLogin.add(lblMessage,
                new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, new Dimension(-1, 50),
                        new Dimension(-1, 50), new Dimension(-1, 50), 0, false));
        pnlButtomLogin = new JPanel();
        pnlButtomLogin.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
        rootPanel.add(pnlButtomLogin,
                new GridConstraints(4, 0, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_NONE,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                        GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null,
                        0, false));
        btnLogin = new JButton();
        btnLogin.setHorizontalTextPosition(0);
        btnLogin.setText("Se connecter");
        pnlButtomLogin.add(btnLogin);
        btnQuitter = new JButton();
        btnQuitter.setHorizontalTextPosition(0);
        btnQuitter.setText("Quitter");
        pnlButtomLogin.add(btnQuitter);
    }

    /**
     * @noinspection ALL
     */
    private Font $$$getFont$$$(String fontName, int style, int size, Font currentFont) {
        if (currentFont == null)
            return null;
        String resultName;
        if (fontName == null) {
            resultName = currentFont.getName();
        } else {
            Font testFont = new Font(fontName, Font.PLAIN, 10);
            if (testFont.canDisplay('a') && testFont.canDisplay('1')) {
                resultName = fontName;
            } else {
                resultName = currentFont.getName();
            }
        }
        Font font = new Font(resultName, style >= 0 ? style : currentFont.getStyle(),
                size >= 0 ? size : currentFont.getSize());
        boolean isMac = System.getProperty("os.name", "").toLowerCase(Locale.ENGLISH).startsWith("mac");
        Font fontWithFallback = isMac ? new Font(font.getFamily(), font.getStyle(), font.getSize())
                : new StyleContext().getFont(font.getFamily(), font.getStyle(), font.getSize());
        return fontWithFallback instanceof FontUIResource ? fontWithFallback : new FontUIResource(fontWithFallback);
    }

    /**
     * @noinspection ALL
     */
    public JComponent $$$getRootComponent$$$() {
        return rootPanel;
    }

    private void createUIComponents() {
        // TODO: place custom component creation code here
    }
}
