package gui;

import business_logic.UserService;
import entity.User;
import entity.UserType;
import gui.UIConstants;
import gui.RoundedButton;
import utils.DialogUtils;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class UserFormDialog extends JDialog {
    private UserService userService = new UserService();
    private User user;
    private boolean saved = false;

    private JTextField emailField;
    private JPasswordField passwordField;
    private JComboBox<UserType> userTypeCombo;
    private JCheckBox activeCheckBox;
    private RoundedButton saveBtn, cancelBtn;

    public UserFormDialog(Frame parent, User user) {
        super(parent, "User Form", true);
        this.user = user;

        setSize(400, 300);
        setLocationRelativeTo(parent);
        initComponents();
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(UIConstants.BG_COLOR);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Email
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(UIConstants.FONT_NORMAL);
        emailField = new JTextField(20);
        emailField.setFont(UIConstants.FONT_NORMAL);
        emailField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));

        // Password
        JLabel passwordLabel = new JLabel("Mật khẩu:");
        passwordLabel.setFont(UIConstants.FONT_NORMAL);
        passwordField = new JPasswordField(20);
        passwordField.setFont(UIConstants.FONT_NORMAL);
        passwordField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));

        // User Type
        JLabel typeLabel = new JLabel("Loại User:");
        typeLabel.setFont(UIConstants.FONT_NORMAL);
        userTypeCombo = new JComboBox<>();
        userTypeCombo.setFont(UIConstants.FONT_NORMAL);
        userTypeCombo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));

        // Active Status
        activeCheckBox = new JCheckBox("Hoạt động");
        activeCheckBox.setFont(UIConstants.FONT_NORMAL);
        activeCheckBox.setBackground(UIConstants.BG_COLOR);
        activeCheckBox.setSelected(true);

        // Load user types
        try {
            List<UserType> types = userService.getAllUserTypes();
            for (UserType t : types) {
                userTypeCombo.addItem(t);
            }
        } catch (Exception e) {
            DialogUtils.showError(this, "Lỗi", "Không thể tải loại user!");
        }

        // Fill data if editing
        if (user != null) {
            emailField.setText(user.getEmail());
            emailField.setEditable(false);
            passwordField.setText("");
            activeCheckBox.setSelected(user.isActive());
            for (int i = 0; i < userTypeCombo.getItemCount(); i++) {
                if (userTypeCombo.getItemAt(i).getUserTypeId() == user.getUserTypeId()) {
                    userTypeCombo.setSelectedIndex(i);
                    break;
                }
            }
        }

        // Buttons
        saveBtn = new RoundedButton("💾 Lưu", UIConstants.SUCCESS_COLOR, new Color(39, 174, 96));
        cancelBtn = new RoundedButton("❌ Hủy", UIConstants.DANGER_COLOR, new Color(192, 57, 43));
        saveBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, UIConstants.BUTTON_HEIGHT));
        cancelBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, UIConstants.BUTTON_HEIGHT));

        saveBtn.addActionListener(e -> handleSave());
        cancelBtn.addActionListener(e -> dispose());

        // Add components
        mainPanel.add(emailLabel);
        mainPanel.add(emailField);
        mainPanel.add(Box.createVerticalStrut(10));

        mainPanel.add(passwordLabel);
        mainPanel.add(passwordField);
        mainPanel.add(Box.createVerticalStrut(10));

        mainPanel.add(typeLabel);
        mainPanel.add(userTypeCombo);
        mainPanel.add(Box.createVerticalStrut(10));

        mainPanel.add(activeCheckBox);
        mainPanel.add(Box.createVerticalStrut(20));

        mainPanel.add(saveBtn);
        mainPanel.add(Box.createVerticalStrut(5));
        mainPanel.add(cancelBtn);

        add(mainPanel);
    }

    private void handleSave() {
        try {
            String email = emailField.getText().trim();
            String password = new String(passwordField.getPassword());
            UserType type = (UserType) userTypeCombo.getSelectedItem();
            boolean isActive = activeCheckBox.isSelected();

            if (email.isEmpty()) {
                DialogUtils.showWarning(this, "Thông báo", "Email không được để trống!");
                return;
            }

            if (user == null) {
                // Add new user
                if (password.isEmpty()) {
                    DialogUtils.showWarning(this, "Thông báo", "Mật khẩu không được để trống!");
                    return;
                }
                userService.addUser(email, password, type.getUserTypeId());
                DialogUtils.showInfo(this, "Thành công", "Thêm user thành công!");
            } else {
                // Update user
                userService.updateUser(user.getUserId(), email, isActive, type.getUserTypeId());
                if (!password.isEmpty()) {
                    userService.updatePassword(user.getUserId(), password);
                }
                DialogUtils.showInfo(this, "Thành công", "Cập nhật user thành công!");
            }

            saved = true;
            dispose();
        } catch (Exception e) {
            DialogUtils.showError(this, "Lỗi", e.getMessage());
        }
    }

    public boolean isSaved() {
        return saved;
    }
}