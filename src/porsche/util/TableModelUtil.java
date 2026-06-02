package porsche.util;

import java.util.Vector;

import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

import porsche.dao.AdminDAO.QueryResult;

public class TableModelUtil {

    private TableModelUtil() {
    }

    public static DefaultTableModel createReadOnlyModel() {
        return new DefaultTableModel() {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    public static void applyResult(DefaultTableModel model, QueryResult result) {
        Vector<String> columns = new Vector<String>(result.getColumnNames());
        Vector<Vector<Object>> rows = new Vector<Vector<Object>>();

        for (Object[] rowData : result.getRows()) {
            Vector<Object> row = new Vector<Object>();
            for (Object value : rowData) {
                row.add(value);
            }
            rows.add(row);
        }

        model.setDataVector(rows, columns);
    }

    public static void applyDefaultColumnWidth(JTable table) {
        for (int i = 0; i < table.getColumnCount(); i++) {
            TableColumn column = table.getColumnModel().getColumn(i);
            column.setPreferredWidth(140);
        }
    }
}
