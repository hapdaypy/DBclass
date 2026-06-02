package porsche.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

import porsche.model.User;
import porsche.service.LoginService;

public class LoginFrame extends JFrame {

    private static final long serialVersionUID = 1L;

    private final LoginService loginService;
    private final JTextField loginIdField;
    private final JPasswordField passwordField;
    private final JPanel adminAccountPanel;
    private final JPanel salesmanAccountPanel;

    public LoginFrame() {
        this.loginService = new LoginService();
        this.loginIdField = new JTextField(18);
        this.passwordField = new JPasswordField(18);
        this.adminAccountPanel = new JPanel(new GridLayout(1, 1, 8, 8));
        this.salesmanAccountPanel = new JPanel(new GridLayout(1, 3, 8, 8));

        setTitle("Porsche Korea Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(760, 380);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(700, 360));

        buildLayout();
        loadSampleAccountButtons();
    }

    private void buildLayout() {
        JPanel root = new JPanel(new BorderLayout(0, 18));
        root.setBorder(BorderFactory.createEmptyBorder(24, 30, 24, 30));
        root.setBackground(Color.WHITE);

        JLabel titleLabel = new JLabel("포르쉐코리아 차량 판매 관리 시스템", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Dialog", Font.BOLD, 20));
        root.add(titleLabel, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(7, 7, 7, 7);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("아이디"), gbc);

        gbc.gridx = 1;
        formPanel.add(loginIdField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("비밀번호"), gbc);

        gbc.gridx = 1;
        formPanel.add(passwordField, gbc);

        JButton loginButton = new JButton("로그인");
        loginButton.addActionListener(e -> loginWithInput());

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        formPanel.add(loginButton, gbc);

        passwordField.addActionListener(e -> loginWithInput());
        root.add(formPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout(0, 6));
        bottomPanel.setBackground(Color.WHITE);
        JLabel sampleLabel = new JLabel("샘플 계정 클릭 로그인", SwingConstants.CENTER);
        sampleLabel.setForeground(new Color(80, 80, 80));
        bottomPanel.add(sampleLabel, BorderLayout.NORTH);

        JPanel samplePanel = new JPanel(new GridBagLayout());
        samplePanel.setBackground(Color.WHITE);

        adminAccountPanel.setBackground(Color.WHITE);
        salesmanAccountPanel.setBackground(Color.WHITE);

        addSampleGroup(samplePanel, 0, "관리자 로그인", adminAccountPanel);
        addSampleGroup(samplePanel, 1, "세일즈맨 로그인", salesmanAccountPanel);

        bottomPanel.add(samplePanel, BorderLayout.CENTER);

        root.add(bottomPanel, BorderLayout.SOUTH);

        setContentPane(root);
    }

    private void addSampleGroup(JPanel parent, int column, String title, JPanel accountPanel) {
        JPanel groupPanel = new JPanel(new BorderLayout(0, 4));
        groupPanel.setBackground(Color.WHITE);
        groupPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 210, 210)),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)));

        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Dialog", Font.BOLD, 13));
        groupPanel.add(titleLabel, BorderLayout.NORTH);
        groupPanel.add(accountPanel, BorderLayout.CENTER);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = column;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(0, 6, 0, 6);
        parent.add(groupPanel, gbc);
    }

    private void loadSampleAccountButtons() {
        adminAccountPanel.removeAll();
        salesmanAccountPanel.removeAll();

        try {
            List<User> users = loginService.getSampleLoginUsers();

            if (users.isEmpty()) {
                users = createFallbackSampleUsers();
            }

            for (User user : users) {
                addSampleAccountButton(user);
            }
        } catch (SQLException e) {
            for (User user : createFallbackSampleUsers()) {
                addSampleAccountButton(user);
            }
            JOptionPane.showMessageDialog(this,
                    "샘플 계정 조회 중 오류가 발생했습니다.\n"
                            + "관리자 계정(admin / 1234)으로 접속한 뒤\n"
                            + "관리자 화면 첫 번째 탭에서 DB 초기화를 실행하세요.\n\n"
                            + e.getMessage(),
                    "DB 준비 필요", JOptionPane.WARNING_MESSAGE);
        }

        adminAccountPanel.revalidate();
        adminAccountPanel.repaint();
        salesmanAccountPanel.revalidate();
        salesmanAccountPanel.repaint();
    }

    private void addSampleAccountButton(User user) {
        JButton accountButton = new JButton(user.getLoginId() + " / ****");
        accountButton.setToolTipText(user.getUserName() + " " + user.getRole());
        accountButton.addActionListener(e -> loginSampleAccount(user.getLoginId()));

        if ("ADMIN".equals(user.getRole())) {
            adminAccountPanel.add(accountButton);
        } else if ("SALESMAN".equals(user.getRole())) {
            salesmanAccountPanel.add(accountButton);
        }
    }

    private List<User> createFallbackSampleUsers() {
        List<User> users = new ArrayList<User>();
        users.add(createFallbackUser("admin", "관리자", "ADMIN"));
        users.add(createFallbackUser("user1", "김민준", "SALESMAN"));
        users.add(createFallbackUser("user2", "이서준", "SALESMAN"));
        users.add(createFallbackUser("user3", "박도윤", "SALESMAN"));
        return users;
    }

    private User createFallbackUser(String loginId, String userName, String role) {
        User user = new User();
        user.setLoginId(loginId);
        user.setUserName(userName);
        user.setRole(role);
        return user;
    }

    private void loginWithInput() {
        String loginId = loginIdField.getText();
        String password = new String(passwordField.getPassword());
        login(loginId, password);
    }

    private void loginSampleAccount(String loginId) {
        loginIdField.setText(loginId);
        passwordField.setText("1234");
        login(loginId, "1234", true);
    }

    private void login(String loginId, String password) {
        login(loginId, password, true);
    }

    private void login(String loginId, String password, boolean allowAutoInitialize) {
        try {
            User user = loginService.login(loginId, password);

            if (user == null) {
                if (allowAutoInitialize && isAdminCredential(loginId, password)) {
                    openAdminRecoveryFrame();
                } else if (allowAutoInitialize && isSampleCredential(loginId, password)) {
                    JOptionPane.showMessageDialog(this,
                            "샘플 계정이 DB에 없습니다.\n관리자 계정(admin / 1234)으로 접속한 뒤 DB 초기화를 실행하세요.",
                            "DB 준비 필요", JOptionPane.WARNING_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "아이디 또는 비밀번호가 올바르지 않습니다.", "로그인 실패",
                            JOptionPane.ERROR_MESSAGE);
                }
                return;
            }

            openMainFrame(user);
        } catch (SQLException e) {
            if (allowAutoInitialize && isAdminCredential(loginId, password)) {
                openAdminRecoveryFrame();
                return;
            }

            JOptionPane.showMessageDialog(this,
                    "데이터베이스 접속 중 오류가 발생했습니다.\n"
                            + "관리자 계정(admin / 1234)으로 접속한 뒤 DB 초기화를 실행하세요.\n\n"
                            + e.getMessage(),
                    "DB 준비 필요", JOptionPane.ERROR_MESSAGE);
        }
    }

    private boolean isAdminCredential(String loginId, String password) {
        String trimmedLoginId = loginId == null ? "" : loginId.trim();
        String trimmedPassword = password == null ? "" : password.trim();

        return "admin".equals(trimmedLoginId) && "1234".equals(trimmedPassword);
    }

    private boolean isSampleCredential(String loginId, String password) {
        String trimmedLoginId = loginId == null ? "" : loginId.trim();
        String trimmedPassword = password == null ? "" : password.trim();

        return "1234".equals(trimmedPassword)
                && ("admin".equals(trimmedLoginId)
                        || "user1".equals(trimmedLoginId)
                        || "user2".equals(trimmedLoginId)
                        || "user3".equals(trimmedLoginId));
    }

    private void openAdminRecoveryFrame() {
        JOptionPane.showMessageDialog(this,
                "DB가 준비되지 않았거나 이전 실행 데이터와 맞지 않습니다.\n"
                        + "관리자 복구 모드로 이동합니다.\n"
                        + "첫 번째 탭의 DB 초기화를 실행한 뒤 다시 로그인하세요.",
                "DB 초기화 필요", JOptionPane.WARNING_MESSAGE);

        User adminUser = createFallbackUser("admin", "관리자", "ADMIN");
        new AdminMainFrame(adminUser, true).setVisible(true);
        dispose();
    }

    private void openMainFrame(User user) {
        if (loginService.isAdmin(user)) {
            new AdminMainFrame(user).setVisible(true);
        } else if (loginService.isSalesman(user)) {
            new SalesmanMainFrame(user).setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "알 수 없는 사용자 권한입니다.", "로그인 실패", JOptionPane.ERROR_MESSAGE);
            return;
        }

        dispose();
    }

    public static void showLoginFrame() {
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}
