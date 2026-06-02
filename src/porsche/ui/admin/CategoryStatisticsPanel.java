package porsche.ui.admin;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JPanel;

import porsche.service.AdminService;
import porsche.ui.common.MessageUtil;
import porsche.ui.common.TablePanel;

public class CategoryStatisticsPanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private final AdminService adminService;
    private final TablePanel tablePanel;

    public CategoryStatisticsPanel() {
        this.adminService = new AdminService();
        this.tablePanel = new TablePanel("차종별 수입 금액 및 판매 통계");

        setLayout(new BorderLayout(0, 8));
        buildLayout();
        loadData();
    }

    private void buildLayout() {
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton refreshButton = new JButton("새로고침");
        refreshButton.addActionListener(e -> loadData());
        controlPanel.add(refreshButton);

        add(controlPanel, BorderLayout.NORTH);
        add(tablePanel, BorderLayout.CENTER);
    }

    private void loadData() {
        try {
            tablePanel.setResult(adminService.getCategoryStatistics());
        } catch (SQLException e) {
            MessageUtil.showError(this, "차종별 통계 조회 중 오류가 발생했습니다.", e);
        }
    }
}
