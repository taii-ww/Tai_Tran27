package gui;

import gui.RoundedButton;
import utils.DialogUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class LoginFrame extends JFrame {
    private JTextField emailField;
    private JPasswordField passwordField;
    private RoundedButton loginBtn;

    public LoginFrame() {
        setTitle("Job Portal - Admin Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 400);
        setLocationRelativeTo(null);
        setResizable(false);
        setUndecorated(true);

        initComponents();
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Gradient background
                GradientPaint gp = new GradientPaint(0, 0, UIConstants.PRIMARY_COLOR,
                        getWidth(), getHeight(), UIConstants.SECONDARY_COLOR);
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        // Title
        JLabel titleLabel = new JLabel("JOB PORTAL");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("Admin Management System");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(200, 200, 200));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Email
        JLabel emailLabel = new JLabel("Email");
        emailLabel.setForeground(Color.WHITE);
        emailLabel.setFont(UIConstants.FONT_NORMAL);
        emailField = new JTextField("admin@admin.com");
        emailField.setFont(UIConstants.FONT_NORMAL);
        emailField.setPreferredSize(new Dimension(300, 40));
        emailField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        emailField.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Password
        JLabel passwordLabel = new JLabel("Mật khẩu");
        passwordLabel.setForeground(Color.WHITE);
        passwordLabel.setFont(UIConstants.FONT_NORMAL);
        passwordField = new JPasswordField("admin");
        passwordField.setFont(UIConstants.FONT_NORMAL);
        passwordField.setPreferredSize(new Dimension(300, 40));
        passwordField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        passwordField.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Login Button
        loginBtn = new RoundedButton("Đăng nhập", UIConstants.SUCCESS_COLOR, 
                new Color(39, 174, 96));
        loginBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, UIConstants.BUTTON_HEIGHT));
        loginBtn.addActionListener(this::handleLogin);

        // Add components
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(5));
        mainPanel.add(subtitleLabel);
        mainPanel.add(Box.createVerticalStrut(30));

        mainPanel.add(emailLabel);
        mainPanel.add(Box.createVerticalStrut(5));
        mainPanel.add(emailField);
        mainPanel.add(Box.createVerticalStrut(15));

        mainPanel.add(passwordLabel);
        mainPanel.add(Box.createVerticalStrut(5));
        mainPanel.add(passwordField);
        mainPanel.add(Box.createVerticalStrut(20));

        mainPanel.add(loginBtn);
        mainPanel.add(Box.createVerticalGlue());

        add(mainPanel);
    }

    private void handleLogin(ActionEvent e) {
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword());

        // Hardcode admin/admin
        if ("admin@admin.com".equals(email) && "admin".equals(password)) {
            new MainFrame().setVisible(true);
            dispose();
        } else {
            DialogUtils.showError(this, "Lỗi", "Email hoặc mật khẩu không chính xác!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            LoginFrame frame = new LoginFrame();
            frame.setVisible(true);
        });
    }
}