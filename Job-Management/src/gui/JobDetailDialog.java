package gui;

import business_logic.JobService;
import entity.JobPostActivity;
import gui.UIConstants;
import gui.RoundedButton;
import utils.DialogUtils;

import javax.swing.*;
import java.awt.*;

public class JobDetailDialog extends JDialog {
    private JobService jobService = new JobService();
    private JobPostActivity job;
    private boolean editable;
    private boolean saved = false;

    private JTextField jobTitleField, jobTypeField, salaryField, remoteField;
    private JTextArea descriptionArea;
    private JTextField companyField, locationField;
    private JLabel appliesLabel, savesLabel;
    private RoundedButton saveBtn, cancelBtn;

    public JobDetailDialog(Frame parent, JobPostActivity job, boolean editable) {
        super(parent, "Job Details", true);
        this.job = job;
        this.editable = editable;

        setSize(700, 650);
        setLocationRelativeTo(parent);
        initComponents();
        loadData();
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(UIConstants.BG_COLOR);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // ========== BASIC INFO ==========
        JPanel basicPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        basicPanel.setBackground(UIConstants.BG_COLOR);
        basicPanel.setBorder(BorderFactory.createTitledBorder("Thông tin cơ bản"));

        basicPanel.add(new JLabel("Tiêu đề công việc:"));
        jobTitleField = new JTextField();
        jobTitleField.setEnabled(editable);
        basicPanel.add(jobTitleField);

        basicPanel.add(new JLabel("Loại công việc:"));
        jobTypeField = new JTextField();
        jobTypeField.setEnabled(editable);
        basicPanel.add(jobTypeField);

        basicPanel.add(new JLabel("Lương:"));
        salaryField = new JTextField();
        salaryField.setEnabled(editable);
        basicPanel.add(salaryField);

        basicPanel.add(new JLabel("Remote:"));
        remoteField = new JTextField();
        remoteField.setEnabled(editable);
        basicPanel.add(remoteField);

        mainPanel.add(basicPanel);
        mainPanel.add(Box.createVerticalStrut(10));

        // ========== COMPANY & LOCATION ==========
        JPanel companyPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        companyPanel.setBackground(UIConstants.BG_COLOR);
        companyPanel.setBorder(BorderFactory.createTitledBorder("Công ty & Địa điểm"));

        companyPanel.add(new JLabel("Công ty:"));
        companyField = new JTextField();
        companyField.setEnabled(false);
        companyPanel.add(companyField);

        companyPanel.add(new JLabel("Địa điểm:"));
        locationField = new JTextField();
        locationField.setEnabled(false);
        companyPanel.add(locationField);

        mainPanel.add(companyPanel);
        mainPanel.add(Box.createVerticalStrut(10));

        // ========== DESCRIPTION ==========
        JLabel descLabel = new JLabel("Mô tả công việc:");
        descLabel.setFont(UIConstants.FONT_NORMAL);
        mainPanel.add(descLabel);

        descriptionArea = new JTextArea(8, 40);
        descriptionArea.setFont(UIConstants.FONT_NORMAL);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        descriptionArea.setEnabled(editable);
        descriptionArea.setBackground(editable ? Color.WHITE : UIConstants.BG_COLOR);

        JScrollPane descScroll = new JScrollPane(descriptionArea);
        mainPanel.add(descScroll);
        mainPanel.add(Box.createVerticalStrut(10));

        // ========== STATS ==========
        JPanel statsPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        statsPanel.setBackground(UIConstants.BG_COLOR);
        statsPanel.setBorder(BorderFactory.createTitledBorder("Thống kê"));

        appliesLabel = new JLabel("Lượt ứng tuyển: 0");
        appliesLabel.setFont(UIConstants.FONT_NORMAL);
        statsPanel.add(appliesLabel);

        savesLabel = new JLabel("Lượt lưu: 0");
        savesLabel.setFont(UIConstants.FONT_NORMAL);
        statsPanel.add(savesLabel);

        mainPanel.add(statsPanel);
        mainPanel.add(Box.createVerticalStrut(15));

        // ========== ACTION BUTTONS ==========
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        buttonPanel.setBackground(UIConstants.BG_COLOR);

        saveBtn = new RoundedButton("💾 Lưu", UIConstants.SUCCESS_COLOR, new Color(39, 174, 96));
        saveBtn.setEnabled(editable);
        saveBtn.addActionListener(e -> handleSave());

        cancelBtn = new RoundedButton("❌ Hủy", UIConstants.DANGER_COLOR, new Color(192, 57, 43));
        cancelBtn.addActionListener(e -> dispose());

        buttonPanel.add(saveBtn);
        buttonPanel.add(cancelBtn);

        mainPanel.add(buttonPanel);

        JScrollPane mainScroll = new JScrollPane(mainPanel);
        add(mainScroll);
    }

    private void loadData() {
        jobTitleField.setText(job.getJobTitle() != null ? job.getJobTitle() : "");
        jobTypeField.setText(job.getJobType() != null ? job.getJobType() : "");
        salaryField.setText(job.getSalary() != null ? job.getSalary() : "");
        remoteField.setText(job.getRemote() != null ? job.getRemote() : "");
        companyField.setText(job.getCompanyName() != null ? job.getCompanyName() : "");
        
        String location = "";
        if (job.getLocationCity() != null) {
            location = job.getLocationCity();
            if (job.getLocationState() != null) {
                location += ", " + job.getLocationState();
            }
        }
        locationField.setText(location);
        descriptionArea.setText(job.getDescriptionOfJob() != null ? job.getDescriptionOfJob() : "");

        // Load statistics
        try {
            int applies = jobService.countAppliesForJob(job.getJobPostId());
            int saves = jobService.countSavesForJob(job.getJobPostId());
            appliesLabel.setText("Lượt ứng tuyển: " + applies);
            savesLabel.setText("Lượt lưu: " + saves);
        } catch (Exception e) {
            System.err.println("Error loading statistics: " + e.getMessage());
        }
    }

    private void handleSave() {
        try {
            job.setJobTitle(jobTitleField.getText().trim());
            job.setJobType(jobTypeField.getText().trim());
            job.setSalary(salaryField.getText().trim());
            job.setRemote(remoteField.getText().trim());
            job.setDescriptionOfJob(descriptionArea.getText().trim());

            jobService.updateJob(job);
            DialogUtils.showInfo(this, "Thành công", "Cập nhật công việc thành công!");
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