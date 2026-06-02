package porsche.ui.admin;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

import porsche.service.AdminService;
import porsche.ui.common.MessageUtil;
import porsche.ui.common.TablePanel;

public class InventoryPanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private final AdminService adminService;
    private final TablePanel allInventoryTablePanel;
    private final TablePanel availableVehicleTablePanel;

    public InventoryPanel() {
        this.adminService = new AdminService();
        this.allInventoryTablePanel = new TablePanel("전체 차량 재고 현황");
        this.availableVehicleTablePanel = new TablePanel("판매 가능한 차량 목록");

        setLayout(new BorderLayout(0, 8));
        buildLayout();
        loadData();
    }

    private void buildLayout() {
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton refreshButton = new JButton("새로고침");
        refreshButton.addActionListener(e -> loadData());
        controlPanel.add(refreshButton);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("전체 재고", allInventoryTablePanel);
        tabbedPane.addTab("판매 가능", availableVehicleTablePanel);

        add(controlPanel, BorderLayout.NORTH);
        add(tabbedPane, BorderLayout.CENTER);
    }

    private void loadData() {
        try {
            allInventoryTablePanel.setResult(adminService.getAllInventory());
            availableVehicleTablePanel.setResult(adminService.getAvailableVehicles());
        } catch (SQLException e) {
            MessageUtil.showError(this, "차량 재고 조회 중 오류가 발생했습니다.", e);
        }
    }
}
