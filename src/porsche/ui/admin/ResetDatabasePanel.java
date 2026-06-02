package porsche.ui.admin;

import java.awt.BorderLayout;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;

import porsche.db.DBInitializer;
import porsche.ui.common.MessageUtil;

public class ResetDatabasePanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private final JTextArea resultArea;

    public ResetDatabasePanel() {
        this.resultArea = new JTextArea();

        setLayout(new BorderLayout(0, 12));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        buildLayout();
    }

    private void buildLayout() {
        JLabel titleLabel = new JLabel("데이터베이스 초기화", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Dialog", Font.BOLD, 20));

        JTextArea guideArea = new JTextArea();
        guideArea.setEditable(false);
        guideArea.setLineWrap(true);
        guideArea.setWrapStyleWord(true);
        guideArea.setText("DBTEST 데이터베이스 자체는 유지하고, 내부 View와 테이블을 삭제한 뒤 "
                + "스키마, 샘플 데이터, 조회 View를 다시 생성합니다.\n"
                + "실행 순서: 기존 View/테이블 삭제 -> 01_schema.sql -> 02_sample_data.sql -> 03_views_and_statistics.sql");

        JButton resetButton = new JButton("DB 초기화 실행");
        resetButton.addActionListener(e -> resetDatabase());

        JPanel topPanel = new JPanel(new BorderLayout(0, 10));
        topPanel.add(titleLabel, BorderLayout.NORTH);
        topPanel.add(guideArea, BorderLayout.CENTER);
        topPanel.add(resetButton, BorderLayout.SOUTH);

        resultArea.setEditable(false);
        resultArea.setText("초기화 실행 결과가 여기에 표시됩니다.");

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(resultArea), BorderLayout.CENTER);
    }

    private void resetDatabase() {
        boolean confirmed = MessageUtil.confirm(this, "모든 테이블과 샘플 데이터를 다시 생성합니다. 계속하시겠습니까?");
        if (!confirmed) {
            return;
        }

        try {
            DBInitializer initializer = new DBInitializer();
            int executedCount = initializer.resetDatabase();
            resultArea.setText("데이터베이스 초기화가 완료되었습니다.\n실행된 SQL 문 수: " + executedCount);
            MessageUtil.showInfo(this, "데이터베이스 초기화가 완료되었습니다.");
        } catch (Exception e) {
            resultArea.setText("데이터베이스 초기화 실패\n" + e.getMessage());
            MessageUtil.showError(this, "데이터베이스 초기화 중 오류가 발생했습니다.", e);
        }
    }
}
