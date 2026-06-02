package porsche.ui.common;

import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JPanel;

public class FormUtil {

    private FormUtil() {
    }

    public static JPanel createSaveCancelButtonPanel(Runnable saveAction, Runnable cancelAction) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 4));

        JButton saveButton = new JButton("저장");
        JButton cancelButton = new JButton("취소/비우기");

        saveButton.addActionListener(e -> saveAction.run());
        cancelButton.addActionListener(e -> cancelAction.run());

        panel.add(saveButton);
        panel.add(cancelButton);

        return panel;
    }

    public static JButton createRefreshButton(Runnable refreshAction) {
        JButton button = new JButton("새로고침");
        button.addActionListener(e -> refreshAction.run());
        return button;
    }
}
