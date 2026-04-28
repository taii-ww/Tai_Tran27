package gui;

import utils.DialogUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class MainFrame extends JFrame {
    private JPanel contentPanel;
    private JPanel sidebarPanel;
    private JButton dashboardBtn, userBtn, profileBtn, jobBtn, logoutBtn;
    private DashboardPanel dashboardPanel;
    private UserListPanel userListPanel;
    private ProfilePanel profilePanel;
    private JobListPanel jobListPanel;

    public MainFrame() {
        setTitle("Job Portal - Admin Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(UIConstants.FRAME_WIDTH, UIConstants.FRAME_HEIGHT);
        setLocationRelativeTo(null);
        setResizable(true);

        initComponents();
        setDefaultPanel();
    }

    private void initComponents() {
        // Main container
        JPanel mainContainer = new JPanel(new BorderLayout());
        mainContainer.setBackground(UIConstants.BG_COLOR);

        // ========== SIDEBAR ==========
        sidebarPanel = new JPanel();
        sidebarPanel.setLayout(new BoxLayout(sidebarPanel, BoxLayout.Y_AXIS));
        sidebarPanel.setBackground(UIConstants.SECONDARY_COLOR);
        sidebarPanel.setPreferredSize(new Dimension(200, 0));
        sidebarPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        // Logo
        JLabel logoLabel = new JLabel("JP ADMIN");
        logoLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        logoLabel.setForeground(Color.WHITE);
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        sidebarPanel.add(logoLabel);
        sidebarPanel.add(Box.createVerticalStrut(30));

        // ======= KHỞI TẠO BUTTON (FIX LỖI Ở ĐÂY) =======
        dashboardBtn = createNavButton("Dashboard", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                showPanel(dashboardPanel);
            }
        });

        userBtn = createNavButton("Users", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                showPanel(userListPanel);
            }
        });

        profileBtn = createNavButton("Profiles", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                showPanel(profilePanel);
            }
        });

        jobBtn = createNavButton("Jobs", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                showPanel(jobListPanel);
            }
        });

        // Add buttons vào sidebar
        sidebarPanel.add(dashboardBtn);
        sidebarPanel.add(Box.createVerticalStrut(10));
        sidebarPanel.add(userBtn);
        sidebarPanel.add(Box.createVerticalStrut(10));
        sidebarPanel.add(profileBtn);
        sidebarPanel.add(Box.createVerticalStrut(10));
        sidebarPanel.add(jobBtn);
        sidebarPanel.add(Box.createVerticalGlue());

        // Logout button
        logoutBtn = new RoundedButton("🚪 Đăng xuất",
                UIConstants.DANGER_COLOR,
                new Color(192, 57, 43));

        logoutBtn.setMaximumSize(new Dimension(180, UIConstants.BUTTON_HEIGHT));
        logoutBtn.addActionListener(e -> handleLogout());
        sidebarPanel.add(logoutBtn);

        // ========== CONTENT PANEL ==========
        contentPanel = new JPanel(new CardLayout());
        contentPanel.setBackground(UIConstants.BG_COLOR);

        // Initialize panels
        dashboardPanel = new DashboardPanel();
        userListPanel = new UserListPanel();
        profilePanel = new ProfilePanel();
        jobListPanel = new JobListPanel();

        contentPanel.add(dashboardPanel, "dashboard");
        contentPanel.add(userListPanel, "user");
        contentPanel.add(profilePanel, "profile");
        contentPanel.add(jobListPanel, "job");

        // Add vào main container
        mainContainer.add(sidebarPanel, BorderLayout.WEST);
        mainContainer.add(contentPanel, BorderLayout.CENTER);

        add(mainContainer);
    }

    private JButton createNavButton(String text, AbstractAction action) {
        JButton btn = new JButton(text);
        btn.setFont(UIConstants.FONT_NORMAL);
        btn.setMaximumSize(new Dimension(180, UIConstants.BUTTON_HEIGHT));
        btn.setBackground(UIConstants.SECONDARY_COLOR);
        btn.setForeground(Color.WHITE);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(true);
        btn.addActionListener(action);

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(UIConstants.HOVER_COLOR);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(UIConstants.SECONDARY_COLOR);
            }
        });

        return btn;
    }

    private void showPanel(JPanel panel) {
        CardLayout cl = (CardLayout) contentPanel.getLayout();

        if (panel == dashboardPanel) {
            cl.show(contentPanel, "dashboard");
            dashboardPanel.refreshData();
        } else if (panel == userListPanel) {
            cl.show(contentPanel, "user");
            userListPanel.refreshData();
        } else if (panel == profilePanel) {
            cl.show(contentPanel, "profile");
            profilePanel.refreshData();
        } else if (panel == jobListPanel) {
            cl.show(contentPanel, "job");
            jobListPanel.refreshData();
        }
    }

    private void setDefaultPanel() {
        CardLayout cl = (CardLayout) contentPanel.getLayout();
        cl.show(contentPanel, "dashboard");
        dashboardPanel.refreshData();
    }

    private void handleLogout() {
        if (DialogUtils.showConfirm(this, "Xác nhận", "Bạn chắc chắn muốn đăng xuất?")) {
            new LoginFrame().setVisible(true);
            dispose();
        }
    }
}