package porsche.ui.admin;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSplitPane;

import porsche.service.AdminService;
import porsche.ui.common.MessageUtil;
import porsche.ui.common.TablePanel;

public class AllTablesPanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private final AdminService adminService;
    private final TablePanel countTablePanel;
    private final TablePanel dataTablePanel;
    private final JComboBox<String> tableComboBox;

    public AllTablesPanel() {
        this.adminService = new AdminService();
        this.countTablePanel = new TablePanel("전체 테이블 행 수");
        this.dataTablePanel = new TablePanel("테이블 내용");
        this.tableComboBox = new JComboBox<String>();

        setLayout(new BorderLayout(0, 8));
        buildLayout();
        loadTableNames();
        loadData();
    }

    private void buildLayout() {
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        controlPanel.add(new JLabel("테이블"));
        controlPanel.add(tableComboBox);

        JButton refreshButton = new JButton("조회");
        refreshButton.addActionListener(e -> loadData());
        controlPanel.add(refreshButton);

        tableComboBox.addActionListener(e -> loadSelectedTable());

        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, countTablePanel, dataTablePanel);
        splitPane.setResizeWeight(0.28);

        add(controlPanel, BorderLayout.NORTH);
        add(splitPane, BorderLayout.CENTER);
    }

    private void loadTableNames() {
        for (String tableName : adminService.getTableNames()) {
            tableComboBox.addItem(tableName);
        }
    }

    private void loadData() {
        try {
            countTablePanel.setResult(adminService.getTableRowCounts());
            loadSelectedTable();
        } catch (SQLException e) {
            MessageUtil.showError(this, "전체 테이블 조회 중 오류가 발생했습니다.", e);
        }
    }

    private void loadSelectedTable() {
        Object selected = tableComboBox.getSelectedItem();
        if (selected == null) {
            return;
        }

        String tableName = selected.toString();

        try {
            dataTablePanel.setTitle(tableName + " 내용");
            dataTablePanel.setResult(adminService.getTableData(tableName));
        } catch (SQLException e) {
            MessageUtil.showError(this, tableName + " 조회 중 오류가 발생했습니다.", e);
        }
    }
}
