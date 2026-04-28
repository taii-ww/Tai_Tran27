package gui;

import business_logic.JobService;
import entity.JobPostActivity;
import gui.UIConstants;
import gui.RoundedButton;
import gui.TableRenderer;
import utils.DialogUtils;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class JobListPanel extends JPanel {
    private JobService jobService = new JobService();
    private JTable jobTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private RoundedButton viewBtn, editBtn, deleteBtn, toggleBtn, searchBtn, refreshBtn;

    public JobListPanel() {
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

        JLabel titleLabel = new JLabel("💼 Quản lý Công việc");
        titleLabel.setFont(UIConstants.FONT_TITLE);
        titleLabel.setForeground(UIConstants.TEXT_COLOR);

        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actionPanel.setBackground(UIConstants.BG_COLOR);

        searchField = new JTextField(15);
        searchField.setFont(UIConstants.FONT_NORMAL);
        searchField.setPreferredSize(new Dimension(150, 30));

        searchBtn = new RoundedButton("🔍 Tìm");
        searchBtn.addActionListener(e -> handleSearch());

        refreshBtn = new RoundedButton("🔄 Làm mới");
        refreshBtn.addActionListener(e -> refreshData());

        actionPanel.add(searchField);
        actionPanel.add(searchBtn);
        actionPanel.add(refreshBtn);

        headerPanel.add(titleLabel, BorderLayout.WEST);
        headerPanel.add(actionPanel, BorderLayout.EAST);

        add(headerPanel, BorderLayout.NORTH);

        // ========== TABLE ==========
        String[] columns = {"ID", "Tiêu đề", "Công ty", "Loại", "Remote", "Trạng thái", "Ngày đăng"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        jobTable = new JTable(tableModel);
        jobTable.setFont(UIConstants.FONT_NORMAL);
        jobTable.setRowHeight(30);
        jobTable.setDefaultRenderer(Object.class, new TableRenderer());
        jobTable.getTableHeader().setFont(UIConstants.FONT_HEADER);
        jobTable.getTableHeader().setBackground(UIConstants.PRIMARY_COLOR);
        jobTable.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(jobTable);
        scrollPane.getViewport().setBackground(Color.WHITE);
        add(scrollPane, BorderLayout.CENTER);

        // ========== BUTTON PANEL ==========
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(UIConstants.BG_COLOR);

        viewBtn = new RoundedButton("👁️ Xem");
        viewBtn.addActionListener(e -> handleView());

        editBtn = new RoundedButton("✏️ Sửa");
        editBtn.addActionListener(e -> handleEdit());

        toggleBtn = new RoundedButton("🔄 Bật/Tắt", UIConstants.WARNING_COLOR, new Color(183, 149, 11));
        toggleBtn.addActionListener(e -> handleToggle());

        deleteBtn = new RoundedButton("🗑️ Xóa", UIConstants.DANGER_COLOR, new Color(192, 57, 43));
        deleteBtn.addActionListener(e -> handleDelete());

        buttonPanel.add(viewBtn);
        buttonPanel.add(editBtn);
        buttonPanel.add(toggleBtn);
        buttonPanel.add(deleteBtn);

        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void handleSearch() {
        String keyword = searchField.getText().trim();
        try {
            List<JobPostActivity> jobs = jobService.searchJobs(keyword);
            loadTableData(jobs);
        } catch (Exception e) {
            DialogUtils.showError(this, "Lỗi", "Tìm kiếm thất bại: " + e.getMessage());
        }
    }

    private void handleView() {
        int row = jobTable.getSelectedRow();
        if (row < 0) {
            DialogUtils.showWarning(this, "Thông báo", "Vui lòng chọn một công việc!");
            return;
        }

        int jobId = (int) tableModel.getValueAt(row, 0);
        try {
            JobPostActivity job = jobService.getJobById(jobId);
            new JobDetailDialog((Frame) SwingUtilities.getWindowAncestor(this), job, false).setVisible(true);
        } catch (Exception e) {
            DialogUtils.showError(this, "Lỗi", "Lỗi khi tải dữ liệu: " + e.getMessage());
        }
    }

    private void handleEdit() {
        int row = jobTable.getSelectedRow();
        if (row < 0) {
            DialogUtils.showWarning(this, "Thông báo", "Vui lòng chọn một công việc!");
            return;
        }

        int jobId = (int) tableModel.getValueAt(row, 0);
        try {
            JobPostActivity job = jobService.getJobById(jobId);
            JobDetailDialog dialog = new JobDetailDialog((Frame) SwingUtilities.getWindowAncestor(this), job, true);
            dialog.setVisible(true);
            if (dialog.isSaved()) {
                refreshData();
            }
        } catch (Exception e) {
            DialogUtils.showError(this, "Lỗi", "Lỗi khi tải dữ liệu: " + e.getMessage());
        }
    }

    private void handleToggle() {
        int row = jobTable.getSelectedRow();
        if (row < 0) {
            DialogUtils.showWarning(this, "Thông báo", "Vui lòng chọn một công việc!");
            return;
        }

        int jobId = (int) tableModel.getValueAt(row, 0);
        if (DialogUtils.showConfirm(this, "Xác nhận", "Bạn chắc chắn muốn thay đổi trạng thái?")) {
            try {
                jobService.toggleJobStatus(jobId);
                DialogUtils.showInfo(this, "Thành công", "Cập nhật trạng thái thành công!");
                refreshData();
            } catch (Exception e) {
                DialogUtils.showError(this, "Lỗi", "Lỗi khi cập nhật: " + e.getMessage());
            }
        }
    }

    private void handleDelete() {
        int row = jobTable.getSelectedRow();
        if (row < 0) {
            DialogUtils.showWarning(this, "Thông báo", "Vui lòng chọn một công việc!");
            return;
        }

        int jobId = (int) tableModel.getValueAt(row, 0);
        if (DialogUtils.showConfirm(this, "Xác nhận", "Bạn chắc chắn muốn xóa công việc này?")) {
            try {
                jobService.deleteJob(jobId);
                DialogUtils.showInfo(this, "Thành công", "Xóa công việc thành công!");
                refreshData();
            } catch (Exception e) {
                DialogUtils.showError(this, "Lỗi", "Lỗi khi xóa: " + e.getMessage());
            }
        }
    }

    private void loadTableData(List<JobPostActivity> jobs) {
        tableModel.setRowCount(0);
        for (JobPostActivity job : jobs) {
            String status = job.isActive() ? "✅ Hoạt động" : "❌ Không hoạt động";
            String remote = job.getRemote() != null ? job.getRemote() : "N/A";
            String postedDate = job.getPostedDate() != null ?
                    job.getPostedDate().toLocalDate().toString() : "N/A";
            
            tableModel.addRow(new Object[]{
                    job.getJobPostId(),
                    job.getJobTitle(),
                    job.getCompanyName(),
                    job.getJobType(),
                    remote,
                    status,
                    postedDate
            });
        }
    }

    public void refreshData() {
        searchField.setText("");
        try {
            List<JobPostActivity> jobs = jobService.getAllJobs();
            loadTableData(jobs);
        } catch (Exception e) {
            DialogUtils.showError(this, "Lỗi", "Không thể tải dữ liệu: " + e.getMessage());
        }
    }
}