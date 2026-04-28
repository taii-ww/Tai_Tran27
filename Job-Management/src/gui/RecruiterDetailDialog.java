package gui;

import business_logic.ProfileService;
import entity.RecruiterProfile;
import gui.UIConstants;
import gui.RoundedButton;
import utils.DialogUtils;

import javax.swing.*;
import java.awt.*;

public class RecruiterDetailDialog extends JDialog {
    private ProfileService profileService = new ProfileService();
    private RecruiterProfile recruiter;
    private boolean editable;
    private boolean saved = false;

    private JTextField firstNameField, lastNameField, companyField, cityField, stateField, countryField;
    private RoundedButton saveBtn, cancelBtn;

    public RecruiterDetailDialog(Frame parent, RecruiterProfile recruiter, boolean editable) {
        super(parent, "Recruiter Details", true);
        this.recruiter = recruiter;
        this.editable = editable;

        setSize(500, 400);
        setLocationRelativeTo(parent);
        initComponents();
        loadData();
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(UIConstants.BG_COLOR);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Personal Info
        JPanel infoPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        infoPanel.setBackground(UIConstants.BG_COLOR);
        infoPanel.setBorder(BorderFactory.createTitledBorder("Thông tin cá nhân"));

        infoPanel.add(new JLabel("Tên:"));
        firstNameField = new JTextField();
        firstNameField.setEnabled(editable);
        infoPanel.add(firstNameField);

        infoPanel.add(new JLabel("Họ:"));
        lastNameField = new JTextField();
        lastNameField.setEnabled(editable);
        infoPanel.add(lastNameField);

        infoPanel.add(new JLabel("Email:"));
        JTextField emailField = new JTextField();
        emailField.setEnabled(false);
        infoPanel.add(emailField);

        mainPanel.add(infoPanel);
        mainPanel.add(Box.createVerticalStrut(15));

        // Company Info
        JPanel companyPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        companyPanel.setBackground(UIConstants.BG_COLOR);
        companyPanel.setBorder(BorderFactory.createTitledBorder("Thông tin công ty"));

        companyPanel.add(new JLabel("Công ty:"));
        companyField = new JTextField();
        companyField.setEnabled(editable);
        companyPanel.add(companyField);

        companyPanel.add(new JLabel("Thành phố:"));
        cityField = new JTextField();
        cityField.setEnabled(editable);
        companyPanel.add(cityField);

        companyPanel.add(new JLabel("Tỉnh:"));
        stateField = new JTextField();
        stateField.setEnabled(editable);
        companyPanel.add(stateField);

        companyPanel.add(new JLabel("Đất nước:"));
        countryField = new JTextField();
        countryField.setEnabled(editable);
        companyPanel.add(countryField);

        mainPanel.add(companyPanel);
        mainPanel.add(Box.createVerticalGlue());

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(UIConstants.BG_COLOR);

        saveBtn = new RoundedButton("💾 Lưu", UIConstants.SUCCESS_COLOR, new Color(39, 174, 96));
        saveBtn.setEnabled(editable);
        saveBtn.addActionListener(e -> handleSave());

        cancelBtn = new RoundedButton("❌ Hủy", UIConstants.DANGER_COLOR, new Color(192, 57, 43));
        cancelBtn.addActionListener(e -> dispose());

        buttonPanel.add(saveBtn);
        buttonPanel.add(cancelBtn);

        mainPanel.add(buttonPanel);

        add(mainPanel);
    }

    private void loadData() {
        firstNameField.setText(recruiter.getFirstName() != null ? recruiter.getFirstName() : "");
        lastNameField.setText(recruiter.getLastName() != null ? recruiter.getLastName() : "");
        companyField.setText(recruiter.getCompany() != null ? recruiter.getCompany() : "");
        cityField.setText(recruiter.getCity() != null ? recruiter.getCity() : "");
        stateField.setText(recruiter.getState() != null ? recruiter.getState() : "");
        countryField.setText(recruiter.getCountry() != null ? recruiter.getCountry() : "");
    }

    private void handleSave() {
        try {
            recruiter.setFirstName(firstNameField.getText().trim());
            recruiter.setLastName(lastNameField.getText().trim());
            recruiter.setCompany(companyField.getText().trim());
            recruiter.setCity(cityField.getText().trim());
            recruiter.setState(stateField.getText().trim());
            recruiter.setCountry(countryField.getText().trim());

            profileService.updateRecruiter(recruiter);
            DialogUtils.showInfo(this, "Thành công", "Cập nhật thông tin thành công!");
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
