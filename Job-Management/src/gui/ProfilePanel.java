package gui;

import gui.UIConstants;
import gui.RoundedButton;
import java.awt.BorderLayout;

import javax.swing.*;

public class ProfilePanel extends JPanel {
    private JTabbedPane tabbedPane;
    private JobSeekerProfilePanel seekerPanel;
    private RecruiterProfilePanel recruiterPanel;
    private RoundedButton refreshBtn;

    public ProfilePanel() {
        setBackground(UIConstants.BG_COLOR);
        setLayout(new BorderLayout(UIConstants.PADDING, UIConstants.PADDING));
        setBorder(BorderFactory.createEmptyBorder(UIConstants.PADDING, UIConstants.PADDING,
                UIConstants.PADDING, UIConstants.PADDING));

        initComponents();
    }

    private void initComponents() {
        // ========== HEADER ==========
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(UIConstants.BG_COLOR);

        JLabel titleLabel = new JLabel("👤 Quản lý Hồ sơ");
        titleLabel.setFont(UIConstants.FONT_TITLE);
        titleLabel.setForeground(UIConstants.TEXT_COLOR);

        refreshBtn = new RoundedButton("🔄 Làm mới");
        refreshBtn.addActionListener(e -> refreshData());

        headerPanel.add(titleLabel, BorderLayout.WEST);
        headerPanel.add(refreshBtn, BorderLayout.EAST);

        add(headerPanel, BorderLayout.NORTH);

        // ========== TABBED PANE ==========
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(UIConstants.FONT_NORMAL);
        tabbedPane.setBackground(UIConstants.BG_COLOR);

        seekerPanel = new JobSeekerProfilePanel();
        recruiterPanel = new RecruiterProfilePanel();

        tabbedPane.addTab("Job Seekers", seekerPanel);
        tabbedPane.addTab("Recruiters", recruiterPanel);

        add(tabbedPane, BorderLayout.CENTER);
    }

    public void refreshData() {
        seekerPanel.refreshData();
        recruiterPanel.refreshData();
    }
}
