package porsche.ui.common;

import java.awt.BorderLayout;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

import porsche.dao.AdminDAO.QueryResult;
import porsche.util.TableModelUtil;

public class TablePanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private final JLabel titleLabel;
    private final JLabel countLabel;
    private final JTable table;
    private final DefaultTableModel tableModel;

    public TablePanel(String title) {
        setLayout(new BorderLayout(0, 8));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        titleLabel = new JLabel(title, SwingConstants.LEFT);
        titleLabel.setFont(new Font("Dialog", Font.BOLD, 16));

        countLabel = new JLabel("0건", SwingConstants.RIGHT);

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.add(titleLabel, BorderLayout.WEST);
        headerPanel.add(countLabel, BorderLayout.EAST);

        tableModel = TableModelUtil.createReadOnlyModel();

        table = new JTable(tableModel);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        table.setRowHeight(24);

        add(headerPanel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    public void setTitle(String title) {
        titleLabel.setText(title);
    }

    public void setResult(QueryResult result) {
        TableModelUtil.applyResult(tableModel, result);
        TableModelUtil.applyDefaultColumnWidth(table);
        countLabel.setText(result.getRowCount() + "건");
    }

    public void clear() {
        tableModel.setRowCount(0);
        tableModel.setColumnCount(0);
        countLabel.setText("0건");
    }

    public JTable getTable() {
        return table;
    }
}
