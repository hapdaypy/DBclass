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

public class VehicleImportFormPanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private final AdminService adminService = new AdminService();
    private final TablePanel tablePanel = new TablePanel("차량 수입 내역 추가/수정");
    private final JTextField importIdField = new JTextField(8);
    private final JTextField modelIdField = new JTextField(8);
    private final JTextField vinField = new JTextField(18);
    private final JTextField exteriorColorField = new JTextField(12);
    private final JTextField interiorColorField = new JTextField(12);
    private final JTextField importDateField = new JTextField(10);
    private final JTextField importPriceField = new JTextField(12);
    private final JTextField importCountryField = new JTextField(12);
    private final JTextField importerNameField = new JTextField(14);
    private final JComboBox<String> importStatusCombo = new JComboBox<String>(
            new String[] { "IMPORTED", "INSPECTING", "READY_FOR_SALE" });
    private final JTextField noteField = new JTextField(24);

    public VehicleImportFormPanel() {
        setLayout(new BorderLayout(0, 8));
        buildLayout();
        loadData();
    }

    private void buildLayout() {
        importIdField.setEditable(false);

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
                "model_id=1, vin=WP0AA2A9990000099, exterior_color=Black, interior_color=Black, "
                        + "import_date=2026-05-01, import_price=139000000, import_country=Germany, "
                        + "importer_name=Porsche Korea, import_status=READY_FOR_SALE"),
                BorderLayout.SOUTH);
        add(southPanel, BorderLayout.SOUTH);
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("입력 폼"));

        addField(panel, 0, "수입ID", importIdField);
        addField(panel, 1, "모델ID", modelIdField);
        addField(panel, 2, "VIN", vinField);
        addField(panel, 3, "외장색", exteriorColorField);
        addField(panel, 4, "내장색", interiorColorField);
        addField(panel, 5, "수입일", importDateField);
        addField(panel, 6, "수입가격", importPriceField);
        addField(panel, 7, "수입국가", importCountryField);
        addField(panel, 8, "수입업체", importerNameField);
        addField(panel, 9, "수입상태", importStatusCombo);
        addField(panel, 10, "비고", noteField);

        JPanel buttonPanel = new JPanel();
        JButton saveButton = new JButton("저장");
        JButton clearButton = new JButton("취소/비우기");
        saveButton.addActionListener(e -> save());
        clearButton.addActionListener(e -> clearForm());
        buttonPanel.add(saveButton);
        buttonPanel.add(clearButton);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 11;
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
            tablePanel.setResult(adminService.getVehicleImportManageData());
        } catch (SQLException e) {
            MessageUtil.showError(this, "차량 수입 내역 조회 중 오류가 발생했습니다.", e);
        }
    }

    private void fillFormFromSelectedRow() {
        int row = tablePanel.getTable().getSelectedRow();
        if (row < 0) {
            return;
        }
        importIdField.setText(value(row, 0));
        modelIdField.setText(value(row, 1));
        vinField.setText(value(row, 2));
        exteriorColorField.setText(value(row, 3));
        interiorColorField.setText(value(row, 4));
        importDateField.setText(value(row, 5));
        importPriceField.setText(value(row, 6));
        importCountryField.setText(value(row, 7));
        importerNameField.setText(value(row, 8));
        importStatusCombo.setSelectedItem(value(row, 9));
        noteField.setText(value(row, 10));
    }

    private String value(int row, int column) {
        Object value = tablePanel.getTable().getValueAt(row, column);
        return value == null ? "" : value.toString();
    }

    private void save() {
        try {
            int modelId = parseInt(modelIdField.getText(), "모델ID");
            BigDecimal importPrice = parseMoney(importPriceField.getText(), "수입가격");
            LocalDate importDate = parseDate(importDateField.getText(), "수입일");
            require(vinField.getText(), "VIN");
            require(exteriorColorField.getText(), "외장색");
            require(interiorColorField.getText(), "내장색");
            require(importCountryField.getText(), "수입국가");
            require(importerNameField.getText(), "수입업체");

            if (importIdField.getText().trim().isEmpty()) {
                adminService.addVehicleImport(modelId, vinField.getText().trim(), exteriorColorField.getText().trim(),
                        interiorColorField.getText().trim(), importDate, importPrice, importCountryField.getText().trim(),
                        importerNameField.getText().trim(), importStatusCombo.getSelectedItem().toString(),
                        noteField.getText().trim());
                MessageUtil.showInfo(this, "차량 수입 내역이 추가되었습니다.");
            } else {
                adminService.updateVehicleImport(parseInt(importIdField.getText(), "수입ID"), modelId,
                        vinField.getText().trim(), exteriorColorField.getText().trim(),
                        interiorColorField.getText().trim(), importDate, importPrice, importCountryField.getText().trim(),
                        importerNameField.getText().trim(), importStatusCombo.getSelectedItem().toString(),
                        noteField.getText().trim());
                MessageUtil.showInfo(this, "차량 수입 내역이 수정되었습니다.");
            }

            clearForm();
            loadData();
        } catch (IllegalArgumentException e) {
            MessageUtil.showError(this, e.getMessage());
        } catch (SQLException e) {
            MessageUtil.showError(this, "차량 수입 내역 저장 중 오류가 발생했습니다.", e);
        }
    }

    private void clearForm() {
        importIdField.setText("");
        modelIdField.setText("");
        vinField.setText("");
        exteriorColorField.setText("");
        interiorColorField.setText("");
        importDateField.setText("");
        importPriceField.setText("");
        importCountryField.setText("");
        importerNameField.setText("Porsche Korea");
        importStatusCombo.setSelectedItem("READY_FOR_SALE");
        noteField.setText("");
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
