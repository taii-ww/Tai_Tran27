package gui;

import gui.UIConstants;

import javax.swing.*;
import java.awt.*;

public class StatCard extends JPanel {
    private String title;
    private String value;
    private Color iconColor;

    public StatCard(String title, String value, Color iconColor) {
        this.title = title;
        this.value = value;
        this.iconColor = iconColor;

        setBackground(Color.WHITE);
        setBorder(BorderFactory.createLineBorder(UIConstants.BORDER_COLOR, 1));
        setLayout(null);
        setPreferredSize(new Dimension(200, 120));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Icon background
        g2.setColor(new Color(iconColor.getRed(), iconColor.getGreen(), iconColor.getBlue(), 20));
        g2.fillRoundRect(10, 10, 50, 50, 10, 10);

        // Icon
        g2.setColor(iconColor);
        g2.setStroke(new BasicStroke(2));
        g2.fillRoundRect(15, 15, 40, 40, 8, 8);

        // Title
        g2.setColor(UIConstants.TEXT_COLOR);
        g2.setFont(UIConstants.FONT_SMALL);
        g2.drawString(title, 70, 30);

        // Value
        g2.setColor(iconColor);
        g2.setFont(UIConstants.FONT_TITLE);
        g2.drawString(value, 70, 60);
    }

    public void setValue(String value) {
        this.value = value;
        repaint();
    }
}