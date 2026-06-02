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
import porsche.ui.salesman.AvailableVehiclePanel;
import porsche.ui.salesman.MyCustomerEditPanel;
import porsche.ui.salesman.MyCustomerPanel;
import porsche.ui.salesman.MySalesPanel;
import porsche.ui.salesman.PriceRangeSearchPanel;
import porsche.ui.salesman.SaleRegisterPanel;

public class SalesmanMainFrame extends JFrame {

    private static final long serialVersionUID = 1L;

    private final User loginUser;

    public SalesmanMainFrame(User loginUser) {
        this.loginUser = loginUser;

        setTitle("세일즈맨 메인 - " + loginUser.getUserName());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 680);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(900, 600));

        buildLayout();
    }

    private void buildLayout() {
        JLabel headerLabel = new JLabel("세일즈맨 로그인: " + loginUser.getUserName(), SwingConstants.CENTER);
        headerLabel.setFont(new Font("Dialog", Font.BOLD, 18));

        JButton logoutButton = new JButton("로그아웃");
        logoutButton.addActionListener(e -> logout());

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.add(headerLabel, BorderLayout.CENTER);
        headerPanel.add(logoutButton, BorderLayout.EAST);
        add(headerPanel, BorderLayout.NORTH);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("판매 가능 차량", new AvailableVehiclePanel());
        tabbedPane.addTab("가격 범위 조회", new PriceRangeSearchPanel());
        tabbedPane.addTab("고객 목록", new MyCustomerPanel(loginUser));
        tabbedPane.addTab("내 판매 내역", new MySalesPanel(loginUser));
        tabbedPane.addTab("판매 등록", new SaleRegisterPanel(loginUser));
        tabbedPane.addTab("고객 정보 수정", new MyCustomerEditPanel(loginUser));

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
