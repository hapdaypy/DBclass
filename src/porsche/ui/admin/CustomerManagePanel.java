package porsche.ui.admin;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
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

public class CustomerManagePanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private final AdminService adminService = new AdminService();
    private final TablePanel tablePanel = new TablePanel("고객 추가/수정");
    private final JTextField customerIdField = new JTextField(8);
    private final JTextField salesmanIdField = new JTextField(8);
    private final JTextField customerNameField = new JTextField(12);
    private final JTextField phoneField = new JTextField(14);
    private final JTextField emailField = new JTextField(18);
    private final JTextField addressField = new JTextField(20);
    private final JTextField birthDateField = new JTextField(10);
    private final JComboBox<String> genderCombo = new JComboBox<String>(new String[] { "M", "F", "OTHER" });
    private final JTextField memoField = new JTextField(24);

    public CustomerManagePanel() {
        setLayout(new BorderLayout(0, 8));
        buildLayout();
        loadData();
    }

    private void buildLayout() {
        customerIdField.setEditable(false);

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
                "salesman_id=2, customer_name=홍길동, phone=010-3999-9999, email=sample@example.com, "
                        + "address=서울시 강남구, birth_date=1990-01-01, gender=M, memo=911 관심 고객"),
                BorderLayout.SOUTH);
        add(southPanel, BorderLayout.SOUTH);
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("입력 폼"));

        addField(panel, 0, "고객ID", customerIdField);
        addField(panel, 1, "세일즈맨ID", salesmanIdField);
        addField(panel, 2, "고객명", customerNameField);
        addField(panel, 3, "전화번호", phoneField);
        addField(panel, 4, "이메일", emailField);
        addField(panel, 5, "주소", addressField);
        addField(panel, 6, "생년월일", birthDateField);
        addField(panel, 7, "성별", genderCombo);
        addField(panel, 8, "메모", memoField);

        JPanel buttonPanel = new JPanel();
        JButton saveButton = new JButton("저장");
        JButton clearButton = new JButton("취소/비우기");
        saveButton.addActionListener(e -> save());
        clearButton.addActionListener(e -> clearForm());
        buttonPanel.add(saveButton);
        buttonPanel.add(clearButton);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 5;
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
            tablePanel.setResult(adminService.getCustomerManageData());
        } catch (SQLException e) {
            MessageUtil.showError(this, "고객 조회 중 오류가 발생했습니다.", e);
        }
    }

    private void fillFormFromSelectedRow() {
        int row = tablePanel.getTable().getSelectedRow();
        if (row < 0) {
            return;
        }
        customerIdField.setText(value(row, 0));
        salesmanIdField.setText(value(row, 1));
        customerNameField.setText(value(row, 2));
        phoneField.setText(value(row, 3));
        emailField.setText(value(row, 4));
        addressField.setText(value(row, 5));
        birthDateField.setText(value(row, 6));
        genderCombo.setSelectedItem(value(row, 7));
        memoField.setText(value(row, 8));
    }

    private String value(int row, int column) {
        Object value = tablePanel.getTable().getValueAt(row, column);
        return value == null ? "" : value.toString();
    }

    private void save() {
        try {
            int salesmanId = parseInt(salesmanIdField.getText(), "세일즈맨ID");
            require(customerNameField.getText(), "고객명");
            require(phoneField.getText(), "전화번호");
            LocalDate birthDate = parseOptionalDate(birthDateField.getText(), "생년월일");

            if (customerIdField.getText().trim().isEmpty()) {
                adminService.addCustomer(salesmanId, customerNameField.getText().trim(), phoneField.getText().trim(),
                        emailField.getText().trim(), addressField.getText().trim(), birthDate,
                        genderCombo.getSelectedItem().toString(), memoField.getText().trim());
                MessageUtil.showInfo(this, "고객 정보가 추가되었습니다.");
            } else {
                adminService.updateCustomer(parseInt(customerIdField.getText(), "고객ID"), salesmanId,
                        customerNameField.getText().trim(), phoneField.getText().trim(), emailField.getText().trim(),
                        addressField.getText().trim(), birthDate, genderCombo.getSelectedItem().toString(),
                        memoField.getText().trim());
                MessageUtil.showInfo(this, "고객 정보가 수정되었습니다.");
            }

            clearForm();
            loadData();
        } catch (IllegalArgumentException e) {
            MessageUtil.showError(this, e.getMessage());
        } catch (SQLException e) {
            MessageUtil.showError(this, "고객 정보 저장 중 오류가 발생했습니다.", e);
        }
    }

    private void clearForm() {
        customerIdField.setText("");
        salesmanIdField.setText("");
        customerNameField.setText("");
        phoneField.setText("");
        emailField.setText("");
        addressField.setText("");
        birthDateField.setText("");
        genderCombo.setSelectedItem("M");
        memoField.setText("");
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
