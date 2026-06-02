package porsche.ui.salesman;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.math.BigDecimal;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import porsche.service.SalesmanService;
import porsche.ui.common.MessageUtil;
import porsche.ui.common.TablePanel;

public class PriceRangeSearchPanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private final SalesmanService salesmanService;
    private final JTextField minPriceField;
    private final JTextField maxPriceField;
    private final TablePanel tablePanel;

    public PriceRangeSearchPanel() {
        this.salesmanService = new SalesmanService();
        this.minPriceField = new JTextField("100000000", 12);
        this.maxPriceField = new JTextField("150000000", 12);
        this.tablePanel = new TablePanel("가격 범위에 맞는 판매 가능 차량");

        setLayout(new BorderLayout(0, 8));
        buildLayout();
        search();
    }

    private void buildLayout() {
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        controlPanel.add(new JLabel("최소 가격"));
        controlPanel.add(minPriceField);
        controlPanel.add(new JLabel("최대 가격"));
        controlPanel.add(maxPriceField);

        JButton searchButton = new JButton("조회");
        searchButton.addActionListener(e -> search());
        controlPanel.add(searchButton);

        add(controlPanel, BorderLayout.NORTH);
        add(tablePanel, BorderLayout.CENTER);
    }

    private void search() {
        try {
            BigDecimal minPrice = parsePrice(minPriceField.getText(), "최소 가격");
            BigDecimal maxPrice = parsePrice(maxPriceField.getText(), "최대 가격");
            tablePanel.setResult(salesmanService.getAvailableVehiclesByPriceRange(minPrice, maxPrice));
        } catch (IllegalArgumentException e) {
            MessageUtil.showError(this, e.getMessage());
        } catch (SQLException e) {
            MessageUtil.showError(this, "가격 범위 차량 조회 중 오류가 발생했습니다.", e);
        }
    }

    private BigDecimal parsePrice(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + "을 입력하세요.");
        }

        try {
            return new BigDecimal(value.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(fieldName + "은 숫자로 입력해야 합니다.");
        }
    }
}
