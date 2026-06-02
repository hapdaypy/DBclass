package porsche.ui.admin;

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
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;

import porsche.service.AdminService;
import porsche.ui.common.MessageUtil;
import porsche.ui.common.SampleDataPanel;
import porsche.ui.common.TablePanel;

public class InventoryVehicleFormPanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private final AdminService adminService = new AdminService();
    private final TablePanel tablePanel = new TablePanel("판매용 차량 정보 추가/수정");
    private final JTextField vehicleIdField = new JTextField(8);
    private final JTextField importIdField = new JTextField(8);
    private final JTextField stockNumberField = new JTextField(14);
    private final JTextField locationField = new JTextField(18);
    private final JTextField listedPriceField = new JTextField(12);
    private final JTextField mileageField = new JTextField(8);
    private final JComboBox<String> stockStatusCombo = new JComboBox<String>(
            new String[] { "AVAILABLE", "RESERVED", "SOLD" });
    private final JTextField registeredDateField = new JTextField(10);

    public InventoryVehicleFormPanel() {
        setLayout(new BorderLayout(0, 8));
        buildLayout();
        loadData();
    }

    private void buildLayout() {
        vehicleIdField.setEditable(false);

        tablePanel.getTable().setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablePanel.getTable().getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                fillFormFromSelectedRow();
            }
        });

        add(tablePanel, BorderLayout.CENTER);

        JPanel southPanel = new JPanel(new BorderLayout(0, 8));
        southPanel.add(createFormPanel(), BorderLayout.CENTER);
        southPanel.add(new SampleDataPanel(
                "import_id=1, stock_number=STK-2026-0099, location=Seoul Gangnam Showroom, "
                        + "listed_price=171100000, mileage=10, stock_status=AVAILABLE, registered_date=2026-05-02"),
                BorderLayout.SOUTH);
        add(southPanel, BorderLayout.SOUTH);
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("입력 폼"));

        addField(panel, 0, "차량ID", vehicleIdField);
        addField(panel, 1, "수입ID", importIdField);
        addField(panel, 2, "재고번호", stockNumberField);
        addField(panel, 3, "위치", locationField);
        addField(panel, 4, "판매가격", listedPriceField);
        addField(panel, 5, "주행거리", mileageField);
        addField(panel, 6, "재고상태", stockStatusCombo);
        addField(panel, 7, "등록일", registeredDateField);

        JPanel buttonPanel = new JPanel();
        JButton saveButton = new JButton("저장");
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
            tablePanel.setResult(adminService.getInventoryVehicleManageData());
        } catch (SQLException e) {
            MessageUtil.showError(this, "판매용 차량 조회 중 오류가 발생했습니다.", e);
        }
    }

    private void fillFormFromSelectedRow() {
        int row = tablePanel.getTable().getSelectedRow();
        if (row < 0) {
            return;
        }
        vehicleIdField.setText(value(row, 0));
        importIdField.setText(value(row, 1));
        stockNumberField.setText(value(row, 2));
        locationField.setText(value(row, 3));
        listedPriceField.setText(value(row, 4));
        mileageField.setText(value(row, 5));
        stockStatusCombo.setSelectedItem(value(row, 6));
        registeredDateField.setText(value(row, 7));
    }

    private String value(int row, int column) {
        Object value = tablePanel.getTable().getValueAt(row, column);
        return value == null ? "" : value.toString();
    }

    private void save() {
        try {
            int importId = parseInt(importIdField.getText(), "수입ID");
            BigDecimal listedPrice = parseMoney(listedPriceField.getText(), "판매가격");
            int mileage = parseNonNegativeInt(mileageField.getText(), "주행거리");
            LocalDate registeredDate = parseDate(registeredDateField.getText(), "등록일");
            require(stockNumberField.getText(), "재고번호");
            require(locationField.getText(), "위치");

            if (vehicleIdField.getText().trim().isEmpty()) {
                adminService.addInventoryVehicle(importId, stockNumberField.getText().trim(),
                        locationField.getText().trim(), listedPrice, mileage,
                        stockStatusCombo.getSelectedItem().toString(), registeredDate);
                MessageUtil.showInfo(this, "판매용 차량이 추가되었습니다.");
            } else {
                adminService.updateInventoryVehicle(parseInt(vehicleIdField.getText(), "차량ID"), importId,
                        stockNumberField.getText().trim(), locationField.getText().trim(), listedPrice, mileage,
                        stockStatusCombo.getSelectedItem().toString(), registeredDate);
                MessageUtil.showInfo(this, "판매용 차량이 수정되었습니다.");
            }

            clearForm();
            loadData();
        } catch (IllegalArgumentException e) {
            MessageUtil.showError(this, e.getMessage());
        } catch (SQLException e) {
            MessageUtil.showError(this, "판매용 차량 저장 중 오류가 발생했습니다.", e);
        }
    }

    private void clearForm() {
        vehicleIdField.setText("");
        importIdField.setText("");
        stockNumberField.setText("");
        locationField.setText("");
        listedPriceField.setText("");
        mileageField.setText("0");
        stockStatusCombo.setSelectedItem("AVAILABLE");
        registeredDateField.setText("");
        tablePanel.getTable().clearSelection();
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

    private int parseNonNegativeInt(String value, String name) {
        int number = parseInt(value, name);
        if (number < 0) {
            throw new IllegalArgumentException(name + "은 0 이상이어야 합니다.");
        }
        return number;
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

    private LocalDate parseDate(String value, String name) {
        require(value, name);
        try {
            return LocalDate.parse(value.trim());
        } catch (Exception e) {
            throw new IllegalArgumentException(name + "은 yyyy-MM-dd 형식으로 입력해야 합니다.");
        }
    }
}
