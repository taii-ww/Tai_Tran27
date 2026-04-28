package gui;

import gui.UIConstants;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

public class TableRenderer extends DefaultTableCellRenderer {
    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                    boolean hasFocus, int row, int column) {
        super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

        setFont(UIConstants.FONT_NORMAL);
        setHorizontalAlignment(SwingConstants.LEFT);

        if (isSelected) {
            setBackground(UIConstants.PRIMARY_COLOR);
            setForeground(Color.WHITE);
        } else {
            setBackground(row % 2 == 0 ? Color.WHITE : UIConstants.BG_COLOR);
            setForeground(UIConstants.TEXT_COLOR);
        }

        setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        return this;
    }
}