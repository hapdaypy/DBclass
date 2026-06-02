package porsche.ui.common;

import java.awt.BorderLayout;

import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class SampleDataPanel extends JPanel {

    private static final long serialVersionUID = 1L;

    public SampleDataPanel(String sampleText) {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder("샘플 입력 데이터"));

        JTextArea textArea = new JTextArea(sampleText);
        textArea.setEditable(false);
        textArea.setRows(4);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);

        add(new JScrollPane(textArea), BorderLayout.CENTER);
    }

    public static SampleDataPanel of(String sampleText) {
        return new SampleDataPanel(sampleText);
    }
}
