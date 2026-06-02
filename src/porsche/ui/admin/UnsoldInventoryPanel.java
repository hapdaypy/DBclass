package porsche.ui.admin;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JSplitPane;

import porsche.service.AdminService;
import porsche.ui.common.MessageUtil;
import porsche.ui.common.TablePanel;

public class UnsoldInventoryPanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private final AdminService adminService;
    private final TablePanel countTablePanel;
    private final TablePanel detailTablePanel;

    public UnsoldInventoryPanel() {
        this.adminService = new AdminService();
        this.countTablePanel = new TablePanel("판매되지 않은 재고 차량 수량");
        this.detailTablePanel = new TablePanel("판매되지 않은 재고 차량 내역");

        setLayout(new BorderLayout(0, 8));
        buildLayout();
        loadData();
    }

    private void buildLayout() {
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton refreshButton = new JButton("새로고침");
        refreshButton.addActionListener(e -> loadData());
        controlPanel.add(refreshButton);

        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, countTablePanel, detailTablePanel);
        splitPane.setResizeWeight(0.25);

        add(controlPanel, BorderLayout.NORTH);
        add(splitPane, BorderLayout.CENTER);
    }

    private void loadData() {
        try {
            countTablePanel.setResult(adminService.getUnsoldInventoryCountByStatus());
            detailTablePanel.setResult(adminService.getUnsoldInventory());
        } catch (SQLException e) {
            MessageUtil.showError(this, "미판매 재고 조회 중 오류가 발생했습니다.", e);
        }
    }
}
