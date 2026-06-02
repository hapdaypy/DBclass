package porsche.ui.salesman;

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

import porsche.model.User;
import porsche.service.SaleService;
import porsche.service.SalesmanService;
import porsche.ui.common.MessageUtil;
import porsche.ui.common.SampleDataPanel;
import porsche.ui.common.TablePanel;

public class MyCustomerEditPanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private final User loginUser;
    private final SalesmanService salesmanService = new SalesmanService();
    private final SaleService saleService = new SaleService();
    private final TablePanel tablePanel = new TablePanel("본인 고객 정보 수정");
    private final JTextField customerIdField = new JTextField(8);
    private final JTextField customerNameField = new JTextField(12);
    private final JTextField phoneField = new JTextField(14);
    private final JTextField emailField = new JTextField(18);
    private final JTextField addressField = new JTextField(20);
    private final JTextField birthDateField = new JTextField(10);
    private final JComboBox<String> genderCombo = new JComboBox<String>(new String[] { "M", "F", "OTHER" });
    private final JTextField memoField = new JTextField(24);

    public MyCustomerEditPanel(User loginUser) {
        this.loginUser = loginUser;
        setLayout(new BorderLayout(0, 8));
        buildLayout();
        loadData();
    }

    private void buildLayout() {
        customerIdField.setEditable(false);
        customerNameField.setEditable(false);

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
                "위 본인 고객을 선택한 뒤 phone=010-3000-9999, email=update@example.com, "
                        + "address=서울시 송파구, birth_date=1990-07-24, gender=F, memo=상담 내용 수정"),
                BorderLayout.SOUTH);
        add(southPanel, BorderLayout.SOUTH);
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("수정 폼"));

        addField(panel, 0, "고객ID", customerIdField);
        addField(panel, 1, "고객명", customerNameField);
        addField(panel, 2, "전화번호", phoneField);
        addField(panel, 3, "이메일", emailField);
        addField(panel, 4, "주소", addressField);
        addField(panel, 5, "생년월일", birthDateField);
        addField(panel, 6, "성별", genderCombo);
        addField(panel, 7, "메모", memoField);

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
            tablePanel.setResult(salesmanService.getMyCustomers(loginUser.getUserId()));
        } catch (SQLException e) {
            MessageUtil.showError(this, "본인 고객 조회 중 오류가 발생했습니다.", e);
        }
    }

    private void fillFormFromSelectedRow() {
        int row = tablePanel.getTable().getSelectedRow();
        if (row < 0) {
            return;
        }
        customerIdField.setText(value(row, 0));
        customerNameField.setText(value(row, 2));
        phoneField.setText(value(row, 3));
        emailField.setText(value(row, 4));
        addressField.setText(value(row, 5));
        birthDateField.setText(value(row, 6));
        genderCombo.setSelectedItem(value(row, 7));
        memoField.setText(value(row, 9));
    }

    private String value(int row, int column) {
        Object value = tablePanel.getTable().getValueAt(row, column);
        return value == null ? "" : value.toString();
    }

    private void save() {
        try {
            int customerId = parseInt(customerIdField.getText(), "고객ID");
            LocalDate birthDate = parseOptionalDate(birthDateField.getText(), "생년월일");

            saleService.updateOwnCustomer(customerId, loginUser.getUserId(), phoneField.getText(),
                    emailField.getText(), addressField.getText(), birthDate, genderCombo.getSelectedItem().toString(),
                    memoField.getText());

            MessageUtil.showInfo(this, "본인 고객 정보가 수정되었습니다.");
            clearForm();
            loadData();
        } catch (IllegalArgumentException e) {
            MessageUtil.showError(this, e.getMessage());
        } catch (SQLException e) {
            MessageUtil.showError(this, "본인 고객 정보 수정 중 오류가 발생했습니다.", e);
        }
    }

    private void clearForm() {
        customerIdField.setText("");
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
            throw new IllegalArgumentException(name + "을 선택하세요.");
        }
    }

    private int parseInt(String value, String name) {
        require(value, name);
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(name + "은 정수여야 합니다.");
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
