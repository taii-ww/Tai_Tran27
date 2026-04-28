package gui;

import business_logic.ProfileService;
import entity.JobSeekerProfile;
import entity.Skills;
import gui.UIConstants;
import gui.RoundedButton;
import utils.DialogUtils;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class SeekerDetailDialog extends JDialog {
    private ProfileService profileService = new ProfileService();
    private JobSeekerProfile seeker;
    private boolean editable;
    private boolean saved = false;

    private JTextField firstNameField, lastNameField, cityField, stateField, countryField, 
            employmentTypeField, workAuthField;
    private JTable skillsTable;
    private DefaultTableModel skillsTableModel;
    private RoundedButton saveBtn, cancelBtn, addSkillBtn, deleteSkillBtn;

    public SeekerDetailDialog(Frame parent, JobSeekerProfile seeker, boolean editable) {
        super(parent, "Job Seeker Details", true);
        this.seeker = seeker;
        this.editable = editable;

        setSize(600, 500);
        setLocationRelativeTo(parent);
        initComponents();
        loadData();
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(UIConstants.BG_COLOR);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // ========== PERSONAL INFO ==========
        JPanel infoPanel = new JPanel(new GridLayout(4, 2, 10, 10));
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

        infoPanel.add(new JLabel("Thành phố:"));
        cityField = new JTextField();
        cityField.setEnabled(editable);
        infoPanel.add(cityField);

        infoPanel.add(new JLabel("Tỉnh:"));
        stateField = new JTextField();
        stateField.setEnabled(editable);
        infoPanel.add(stateField);

        mainPanel.add(infoPanel);
        mainPanel.add(Box.createVerticalStrut(10));

        // ========== EMPLOYMENT INFO ==========
        JPanel empPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        empPanel.setBackground(UIConstants.BG_COLOR);
        empPanel.setBorder(BorderFactory.createTitledBorder("Thông tin công việc"));

        empPanel.add(new JLabel("Đất nước:"));
        countryField = new JTextField();
        countryField.setEnabled(editable);
        empPanel.add(countryField);

        empPanel.add(new JLabel("Loại việc:"));
        employmentTypeField = new JTextField();
        employmentTypeField.setEnabled(editable);
        empPanel.add(employmentTypeField);

        empPanel.add(new JLabel("Có phép làm việc:"));
        workAuthField = new JTextField();
        workAuthField.setEnabled(editable);
        empPanel.add(workAuthField);

        mainPanel.add(empPanel);
        mainPanel.add(Box.createVerticalStrut(10));

        // ========== SKILLS TABLE ==========
        JLabel skillsLabel = new JLabel("Kỹ năng:");
        skillsLabel.setFont(UIConstants.FONT_HEADER);
        mainPanel.add(skillsLabel);

        String[] columns = {"ID", "Kỹ năng", "Level", "Kinh nghiệm"};
        skillsTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        skillsTable = new JTable(skillsTableModel);
        skillsTable.setFont(UIConstants.FONT_NORMAL);
        skillsTable.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(skillsTable);
        mainPanel.add(scrollPane);

        // ========== SKILL BUTTONS ==========
        JPanel skillButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        skillButtonPanel.setBackground(UIConstants.BG_COLOR);

        addSkillBtn = new RoundedButton("➕ Thêm kỹ năng");
        addSkillBtn.setEnabled(editable);
        addSkillBtn.addActionListener(e -> handleAddSkill());

        deleteSkillBtn = new RoundedButton("🗑️ Xóa", UIConstants.DANGER_COLOR, new Color(192, 57, 43));
        deleteSkillBtn.setEnabled(editable);
        deleteSkillBtn.addActionListener(e -> handleDeleteSkill());

        skillButtonPanel.add(addSkillBtn);
        skillButtonPanel.add(deleteSkillBtn);

        mainPanel.add(skillButtonPanel);
        mainPanel.add(Box.createVerticalStrut(10));

        // ========== ACTION BUTTONS ==========
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        actionPanel.setBackground(UIConstants.BG_COLOR);

        saveBtn = new RoundedButton("💾 Lưu", UIConstants.SUCCESS_COLOR, new Color(39, 174, 96));
        saveBtn.setEnabled(editable);
        saveBtn.addActionListener(e -> handleSave());

        cancelBtn = new RoundedButton("❌ Hủy", UIConstants.DANGER_COLOR, new Color(192, 57, 43));
        cancelBtn.addActionListener(e -> dispose());

        actionPanel.add(saveBtn);
        actionPanel.add(cancelBtn);

        mainPanel.add(actionPanel);

        JScrollPane mainScroll = new JScrollPane(mainPanel);
        add(mainScroll);
    }

    private void loadData() {
        firstNameField.setText(seeker.getFirstName() != null ? seeker.getFirstName() : "");
        lastNameField.setText(seeker.getLastName() != null ? seeker.getLastName() : "");
        cityField.setText(seeker.getCity() != null ? seeker.getCity() : "");
        stateField.setText(seeker.getState() != null ? seeker.getState() : "");
        countryField.setText(seeker.getCountry() != null ? seeker.getCountry() : "");
        employmentTypeField.setText(seeker.getEmploymentType() != null ? seeker.getEmploymentType() : "");
        workAuthField.setText(seeker.getWorkAuthorization() != null ? seeker.getWorkAuthorization() : "");

        loadSkills();
    }

    private void loadSkills() {
        try {
            List<Skills> skills = profileService.getSkillsBySeeker(seeker.getUserAccountId());
            skillsTableModel.setRowCount(0);
            for (Skills skill : skills) {
                skillsTableModel.addRow(new Object[]{
                        skill.getId(),
                        skill.getName(),
                        skill.getExperienceLevel(),
                        skill.getYearsOfExperience()
                });
            }
        } catch (Exception e) {
            DialogUtils.showError(this, "Lỗi", "Không thể tải kỹ năng: " + e.getMessage());
        }
    }

    private void handleAddSkill() {
        String name = JOptionPane.showInputDialog(this, "Tên kỹ năng:");
        if (name != null && !name.isEmpty()) {
            String level = JOptionPane.showInputDialog(this, "Level (Cơ bản/Trung cấp/Cao cấp):");
            String years = JOptionPane.showInputDialog(this, "Số năm kinh nghiệm:");
            
            try {
                profileService.addSkill(seeker.getUserAccountId(), name, level, years);
                loadSkills();
            } catch (Exception e) {
                DialogUtils.showError(this, "Lỗi", e.getMessage());
            }
        }
    }

    private void handleDeleteSkill() {
        int row = skillsTable.getSelectedRow();
        if (row < 0) {
            DialogUtils.showWarning(this, "Thông báo", "Vui lòng chọn một kỹ năng!");
            return;
        }

        int skillId = (int) skillsTableModel.getValueAt(row, 0);
        if (DialogUtils.showConfirm(this, "Xác nhận", "Bạn chắc chắn muốn xóa kỹ năng này?")) {
            try {
                profileService.deleteSkill(skillId);
                loadSkills();
            } catch (Exception e) {
                DialogUtils.showError(this, "Lỗi", e.getMessage());
            }
        }
    }

    private void handleSave() {
        try {
            seeker.setFirstName(firstNameField.getText().trim());
            seeker.setLastName(lastNameField.getText().trim());
            seeker.setCity(cityField.getText().trim());
            seeker.setState(stateField.getText().trim());
            seeker.setCountry(countryField.getText().trim());
            seeker.setEmploymentType(employmentTypeField.getText().trim());
            seeker.setWorkAuthorization(workAuthField.getText().trim());

            profileService.updateSeeker(seeker);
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