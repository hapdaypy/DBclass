package porsche.ui.common;

import java.awt.Component;

import javax.swing.JOptionPane;

public class MessageUtil {

    private MessageUtil() {
    }

    public static void showInfo(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "알림", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void showError(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "오류", JOptionPane.ERROR_MESSAGE);
    }

    public static void showError(Component parent, String message, Exception e) {
        String detail = e == null || e.getMessage() == null ? "" : "\n" + e.getMessage();
        showError(parent, message + detail);
    }

    public static void showValidationError(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "입력 오류", JOptionPane.WARNING_MESSAGE);
    }

    public static boolean confirm(Component parent, String message) {
        int result = JOptionPane.showConfirmDialog(parent, message, "확인", JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
        return result == JOptionPane.YES_OPTION;
    }
}
