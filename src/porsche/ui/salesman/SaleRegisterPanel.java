package porsche.ui.salesman;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSplitPane;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;

import porsche.model.User;
import porsche.service.SaleService;
import porsche.service.SalesmanService;
import porsche.ui.common.MessageUtil;
import porsche.ui.common.SampleDataPanel;
import porsche.ui.common.TablePanel;

public class SaleRegisterPanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private final User loginUser;
    private final SalesmanService salesmanService = new SalesmanService();
    private final SaleService saleService = new SaleService();
    private final TablePanel vehicleTablePanel = new TablePanel("판매 가능한 차량");
    private final TablePanel customerTablePanel = new TablePanel("본인 담당 고객");
    private final JTextField vehicleIdField = new JTextField(8);
    private final JTextField customerIdField = new JTextField(8);
    private final JTextField saleDateField = new JTextField(10);
    private final JTextField salePriceField = new JTextField(12);
    private final JComboBox<String> paymentMethodCombo = new JComboBox<String>(
            new String[] { "CASH", "CARD", "FINANCE", "LEASE" });
    private final JTextField discountAmountField = new JTextField(12);
    private final JTextField deliveryDateField = new JTextField(10);
    private final JTextField saleMemoField = new JTextField(24);

    public SaleRegisterPanel(User loginUser) {
        this.loginUser = loginUser;
        setLayout(new BorderLayout(0, 8));
        buildLayout();
        loadData();
    }

    private void buildLayout() {
        vehicleIdField.setEditable(false);
        customerIdField.setEditable(false);

        vehicleTablePanel.getTable().setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        vehicleTablePanel.getTable().getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = vehicleTablePanel.getTable().getSelectedRow();
                if (row >= 0) {
                    vehicleIdField.setText(value(vehicleTablePanel, row, 0));
                    salePriceField.setText(value(vehicleTablePanel, row, 10));
                }
            }
        });

        customerTablePanel.getTable().setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        customerTablePanel.getTable().getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = customerTablePanel.getTable().getSelectedRow();
                if (row >= 0) {
                    customerIdField.setText(value(customerTablePanel, row, 0));
                }
            }
        });

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, vehicleTablePanel, customerTablePanel);
        splitPane.setResizeWeight(0.58);
        add(splitPane, BorderLayout.CENTER);

        JPanel southPanel = new JPanel(new BorderLayout(0, 8));
        southPanel.add(createFormPanel(), BorderLayout.CENTER);
        southPanel.add(new SampleDataPanel(
                "vehicle_id는 위 판매 가능 차량에서 선택, customer_id는 본인 고객에서 선택, "
                        + "sale_date=2026-05-10, sale_price=171100000, payment_method=FINANCE, "
                        + "discount_amount=1000000, delivery_date=2026-05-15"),
                BorderLayout.SOUTH);
        add(southPanel, BorderLayout.SOUTH);
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("판매 등록 입력 폼"));

        addField(panel, 0, "차량ID", vehicleIdField);
        addField(panel, 1, "고객ID", customerIdField);
        addField(panel, 2, "판매일", saleDateField);
        addField(panel, 3, "판매가격", salePriceField);
        addField(panel, 4, "결제방법", paymentMethodCombo);
        addField(panel, 5, "할인금액", discountAmountField);
        addField(panel, 6, "출고일", deliveryDateField);
        addField(panel, 7, "메모", saleMemoField);

        JPanel buttonPanel = new JPanel();
        JButton saveButton = new JButton("판매 등록");
        JButton clearButton = new JButton("취소/비우기");
        saveButton.addActionListener(e -> save());
        clearButton.addActionListener(e -> clearForm());
        buttonPanel.add(saveButton);
        buttonPanel.add(clearButton);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 4;
        gbc.insets = new Insets(6, 6, 6, 6);
        panel.add(buttonPanel, gbc);

        return panel;
    }

    private void addField(JPanel panel, int row, String label, java.awt.Component field) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(3, 5, 3, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = (row % 2) * 2;
        gbc.gridy = row / 2;
        panel.add(new JLabel(label), gbc);
        gbc.gridx++;
        panel.add(field, gbc);
    }

    private void loadData() {
        try {
            vehicleTablePanel.setResult(salesmanService.getAvailableVehicles());
            customerTablePanel.setResult(salesmanService.getMyCustomers(loginUser.getUserId()));
        } catch (SQLException e) {
            MessageUtil.showError(this, "판매 등록 데이터 조회 중 오류가 발생했습니다.", e);
        }
    }

    private void save() {
        try {
            int vehicleId = parseInt(vehicleIdField.getText(), "차량ID");
            int customerId = parseInt(customerIdField.getText(), "고객ID");
            LocalDate saleDate = parseDate(saleDateField.getText(), "판매일");
            BigDecimal salePrice = parseMoney(salePriceField.getText(), "판매가격");
            BigDecimal discountAmount = parseZeroOrPositiveMoney(discountAmountField.getText(), "할인금액");
            LocalDate deliveryDate = parseOptionalDate(deliveryDateField.getText(), "출고일");

            saleService.registerSale(vehicleId, customerId, loginUser.getUserId(), saleDate, salePrice,
                    paymentMethodCombo.getSelectedItem().toString(), discountAmount, deliveryDate,
                    saleMemoField.getText().trim());

            MessageUtil.showInfo(this, "판매 등록이 완료되었습니다.");
            clearForm();
            loadData();
        } catch (IllegalArgumentException e) {
            MessageUtil.showError(this, e.getMessage());
        } catch (SQLException e) {
            MessageUtil.showError(this, "판매 등록 중 오류가 발생했습니다.", e);
        }
    }

    private void clearForm() {
        vehicleIdField.setText("");
        customerIdField.setText("");
        saleDateField.setText("");
        salePriceField.setText("");
        paymentMethodCombo.setSelectedItem("FINANCE");
        discountAmountField.setText("0");
        deliveryDateField.setText("");
        saleMemoField.setText("");
        vehicleTablePanel.getTable().clearSelection();
        customerTablePanel.getTable().clearSelection();
    }

    private String value(TablePanel panel, int row, int column) {
        Object value = panel.getTable().getValueAt(row, column);
        return value == null ? "" : value.toString();
    }

    private void require(String value, String name) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(name + "을 입력하세요.");
        }
    }

    private int parseInt(String value, String name) {
        require(value, name);
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(name + "은 정수로 입력해야 합니다.");
        }
    }

    private BigDecimal parseMoney(String value, String name) {
        require(value, name);
        try {
            BigDecimal money = new BigDecimal(value.trim());
            if (money.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException(name + "은 0보다 커야 합니다.");
            }
            return money;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(name + "은 숫자로 입력해야 합니다.");
        }
    }

    private BigDecimal parseZeroOrPositiveMoney(String value, String name) {
        if (value == null || value.trim().isEmpty()) {
            return BigDecimal.ZERO;
        }
        try {
            BigDecimal money = new BigDecimal(value.trim());
            if (money.compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException(name + "은 0 이상이어야 합니다.");
            }
            return money;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(name + "은 숫자로 입력해야 합니다.");
        }
    }

    private LocalDate parseDate(String value, String name) {
        require(value, name);
        try {
            return LocalDate.parse(value.trim());
        } catch (Exception e) {
            throw new IllegalArgumentException(name + "은 yyyy-MM-dd 형식으로 입력해야 합니다.");
        }
    }

    private LocalDate parseOptionalDate(String value, String name) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        try {
            return LocalDate.parse(value.trim());
        } catch (Exception e) {
            throw new IllegalArgumentException(name + "은 yyyy-MM-dd 형식으로 입력해야 합니다.");
        }
    }
}
