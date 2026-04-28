package gui;

import business_logic.ProfileService;
import entity.RecruiterProfile;
import gui.UIConstants;
import gui.RoundedButton;
import gui.TableRenderer;
import utils.DialogUtils;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class RecruiterProfilePanel extends JPanel {
    private ProfileService profileService = new ProfileService();
    private JTable recruiterTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private RoundedButton viewBtn, editBtn, deleteBtn, searchBtn, refreshBtn;

    public RecruiterProfilePanel() {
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

        JLabel titleLabel = new JLabel("Recruiters");
        titleLabel.setFont(UIConstants.FONT_HEADER);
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
        String[] columns = {"ID", "Tên", "Công ty", "Thành phố", "Email"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        recruiterTable = new JTable(tableModel);
        recruiterTable.setFont(UIConstants.FONT_NORMAL);
        recruiterTable.setRowHeight(30);
        recruiterTable.setDefaultRenderer(Object.class, new TableRenderer());
        recruiterTable.getTableHeader().setFont(UIConstants.FONT_HEADER);
        recruiterTable.getTableHeader().setBackground(UIConstants.PRIMARY_COLOR);
        recruiterTable.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(recruiterTable);
        scrollPane.getViewport().setBackground(Color.WHITE);
        add(scrollPane, BorderLayout.CENTER);

        // ========== BUTTON PANEL ==========
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(UIConstants.BG_COLOR);

        viewBtn = new RoundedButton("👁️ Xem");
        viewBtn.addActionListener(e -> handleView());

        editBtn = new RoundedButton("✏️ Sửa");
        editBtn.addActionListener(e -> handleEdit());

        deleteBtn = new RoundedButton("🗑️ Xóa", UIConstants.DANGER_COLOR, new Color(192, 57, 43));
        deleteBtn.addActionListener(e -> handleDelete());

        buttonPanel.add(viewBtn);
        buttonPanel.add(editBtn);
        buttonPanel.add(deleteBtn);

        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void handleSearch() {
        String keyword = searchField.getText().trim();
        try {
            List<RecruiterProfile> recruiters = profileService.searchRecruiters(keyword);
            loadTableData(recruiters);
        } catch (Exception e) {
            DialogUtils.showError(this, "Lỗi", "Tìm kiếm thất bại: " + e.getMessage());
        }
    }

    private void handleView() {
        int row = recruiterTable.getSelectedRow();
        if (row < 0) {
            DialogUtils.showWarning(this, "Thông báo", "Vui lòng chọn một recruiter!");
            return;
        }

        int userId = (int) tableModel.getValueAt(row, 0);
        try {
            RecruiterProfile recruiter = profileService.getRecruiterById(userId);
            new RecruiterDetailDialog((Frame) SwingUtilities.getWindowAncestor(this), recruiter, false).setVisible(true);
        } catch (Exception e) {
            DialogUtils.showError(this, "Lỗi", "Lỗi khi tải dữ liệu: " + e.getMessage());
        }
    }

    private void handleEdit() {
        int row = recruiterTable.getSelectedRow();
        if (row < 0) {
            DialogUtils.showWarning(this, "Thông báo", "Vui lòng chọn một recruiter!");
            return;
        }

        int userId = (int) tableModel.getValueAt(row, 0);
        try {
            RecruiterProfile recruiter = profileService.getRecruiterById(userId);
            RecruiterDetailDialog dialog = new RecruiterDetailDialog((Frame) SwingUtilities.getWindowAncestor(this),
                    recruiter, true);
            dialog.setVisible(true);
            if (dialog.isSaved()) {
                refreshData();
            }
        } catch (Exception e) {
            DialogUtils.showError(this, "Lỗi", "Lỗi khi tải dữ liệu: " + e.getMessage());
        }
    }

    private void handleDelete() {
        int row = recruiterTable.getSelectedRow();
        if (row < 0) {
            DialogUtils.showWarning(this, "Thông báo", "Vui lòng chọn một recruiter!");
            return;
        }

        int userId = (int) tableModel.getValueAt(row, 0);
        if (DialogUtils.showConfirm(this, "Xác nhận", "Bạn chắc chắn muốn xóa?")) {
            try {
                DialogUtils.showInfo(this, "Thành công", "Xóa thành công!");
                refreshData();
            } catch (Exception e) {
                DialogUtils.showError(this, "Lỗi", "Lỗi khi xóa: " + e.getMessage());
            }
        }
    }

    private void loadTableData(List<RecruiterProfile> recruiters) {
        tableModel.setRowCount(0);
        for (RecruiterProfile recruiter : recruiters) {
            tableModel.addRow(new Object[]{
                    recruiter.getUserAccountId(),
                    recruiter.getFullName(),
                    recruiter.getCompany() != null ? recruiter.getCompany() : "N/A",
                    recruiter.getCity() != null ? recruiter.getCity() : "N/A",
                    recruiter.getEmail() != null ? recruiter.getEmail() : "N/A"
            });
        }
    }

    public void refreshData() {
        searchField.setText("");
        try {
            List<RecruiterProfile> recruiters = profileService.getAllRecruiters();
            loadTableData(recruiters);
        } catch (Exception e) {
            DialogUtils.showError(this, "Lỗi", "Không thể tải dữ liệu: " + e.getMessage());
        }
    }
}