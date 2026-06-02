package porsche.ui.salesman;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JPanel;

import porsche.model.User;
import porsche.service.SalesmanService;
import porsche.ui.common.MessageUtil;
import porsche.ui.common.TablePanel;

public class MySalesPanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private final User loginUser;
    private final SalesmanService salesmanService;
    private final TablePanel tablePanel;

    public MySalesPanel(User loginUser) {
        this.loginUser = loginUser;
        this.salesmanService = new SalesmanService();
        this.tablePanel = new TablePanel("본인의 전체 판매 내역");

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
            tablePanel.setResult(salesmanService.getMySales(loginUser.getUserId()));
        } catch (SQLException e) {
            MessageUtil.showError(this, "본인 판매 내역 조회 중 오류가 발생했습니다.", e);
        }
    }
}
