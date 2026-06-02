package porsche.ui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.SwingConstants;

import porsche.model.User;
import porsche.ui.admin.AllTablesPanel;
import porsche.ui.admin.CategoryStatisticsPanel;
import porsche.ui.admin.CustomerManagePanel;
import porsche.ui.admin.ImportHistoryPanel;
import porsche.ui.admin.InventoryVehicleFormPanel;
import porsche.ui.admin.InventoryPanel;
import porsche.ui.admin.ResetDatabasePanel;
import porsche.ui.admin.SalesmanPerformancePanel;
import porsche.ui.admin.UnsoldInventoryPanel;
import porsche.ui.admin.VehicleImportFormPanel;

public class AdminMainFrame extends JFrame {

    private static final long serialVersionUID = 1L;

    private final User loginUser;
    private final boolean recoveryMode;

    public AdminMainFrame(User loginUser) {
        this(loginUser, false);
    }

    public AdminMainFrame(User loginUser, boolean recoveryMode) {
        this.loginUser = loginUser;
        this.recoveryMode = recoveryMode;

        setTitle("관리자 메인 - " + loginUser.getUserName());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 720);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(960, 640));

        buildLayout();
    }

    private void buildLayout() {
        JLabel headerLabel = new JLabel("관리자 로그인: " + loginUser.getUserName(), SwingConstants.CENTER);
        headerLabel.setFont(new Font("Dialog", Font.BOLD, 18));

        JButton logoutButton = new JButton("로그아웃");
        logoutButton.addActionListener(e -> logout());

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.add(headerLabel, BorderLayout.CENTER);
        headerPanel.add(logoutButton, BorderLayout.EAST);
        add(headerPanel, BorderLayout.NORTH);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("DB 초기화", new ResetDatabasePanel());

        if (recoveryMode) {
            add(tabbedPane, BorderLayout.CENTER);
            return;
        }

        tabbedPane.addTab("전체 테이블", new AllTablesPanel());
        tabbedPane.addTab("재고 현황", new InventoryPanel());
        tabbedPane.addTab("수입 내역", new ImportHistoryPanel());
        tabbedPane.addTab("차종 통계", new CategoryStatisticsPanel());
        tabbedPane.addTab("세일즈맨 실적", new SalesmanPerformancePanel());
        tabbedPane.addTab("미판매 재고", new UnsoldInventoryPanel());
        tabbedPane.addTab("수입 등록/수정", new VehicleImportFormPanel());
        tabbedPane.addTab("재고 등록/수정", new InventoryVehicleFormPanel());
        tabbedPane.addTab("고객 등록/수정", new CustomerManagePanel());

        add(tabbedPane, BorderLayout.CENTER);
    }

    private void logout() {
        dispose();
        LoginFrame.showLoginFrame();
    }

    private JPanel createPlaceholder(String text) {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(new Font("Dialog", Font.PLAIN, 16));
        panel.add(label, BorderLayout.CENTER);
        return panel;
    }
}
