package gui;

import business_logic.UserService;
import entity.User;
import gui.UIConstants;
import gui.RoundedButton;
import gui.TableRenderer;
import utils.DialogUtils;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class UserListPanel extends JPanel {
    private UserService userService = new UserService();
    private JTable userTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private RoundedButton addBtn, editBtn, deleteBtn, toggleBtn, refreshBtn, searchBtn;

    public UserListPanel() {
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

        JLabel titleLabel = new JLabel("👥 Quản lý User");
        titleLabel.setFont(UIConstants.FONT_TITLE);
        titleLabel.setForeground(UIConstants.TEXT_COLOR);

        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actionPanel.setBackground(UIConstants.BG_COLOR);

        searchField = new JTextField(15);
        searchField.setFont(UIConstants.FONT_NORMAL);
        searchField.setPreferredSize(new Dimension(150, 30));

        searchBtn = new RoundedButton("🔍 Tìm");
        searchBtn.addActionListener(e -> handleSearch());

        addBtn = new RoundedButton("➕ Thêm");
        addBtn.addActionListener(e -> openUserDialog(null));

        refreshBtn = new RoundedButton("🔄 Làm mới");
        refreshBtn.addActionListener(e -> refreshData());

        actionPanel.add(searchField);
        actionPanel.add(searchBtn);
        actionPanel.add(addBtn);
        actionPanel.add(refreshBtn);

        headerPanel.add(titleLabel, BorderLayout.WEST);
        headerPanel.add(actionPanel, BorderLayout.EAST);

        add(headerPanel, BorderLayout.NORTH);

        // ========== TABLE ==========
        String[] columns = {"ID", "Email", "Loại", "Trạng thái", "Ngày tạo"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        userTable = new JTable(tableModel);
        userTable.setFont(UIConstants.FONT_NORMAL);
        userTable.setRowHeight(30);
        userTable.setDefaultRenderer(Object.class, new TableRenderer());
        userTable.getTableHeader().setFont(UIConstants.FONT_HEADER);
        userTable.getTableHeader().setBackground(UIConstants.PRIMARY_COLOR);
        userTable.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(userTable);
        scrollPane.getViewport().setBackground(Color.WHITE);
        add(scrollPane, BorderLayout.CENTER);

        // ========== BUTTON PANEL ==========
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(UIConstants.BG_COLOR);

        editBtn = new RoundedButton("✏️ Sửa");
        editBtn.addActionListener(e -> handleEdit());

        toggleBtn = new RoundedButton("🔄 Bật/Tắt", UIConstants.WARNING_COLOR, new Color(183, 149, 11));
        toggleBtn.addActionListener(e -> handleToggle());

        deleteBtn = new RoundedButton("🗑️ Xóa", UIConstants.DANGER_COLOR, new Color(192, 57, 43));
        deleteBtn.addActionListener(e -> handleDelete());

        buttonPanel.add(editBtn);
        buttonPanel.add(toggleBtn);
        buttonPanel.add(deleteBtn);

        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void handleSearch() {
        String keyword = searchField.getText().trim();
        try {
            List<User> users = userService.searchUsers(keyword);
            loadTableData(users);
        } catch (Exception e) {
            DialogUtils.showError(this, "Lỗi", "Tìm kiếm thất bại: " + e.getMessage());
        }
    }

    private void openUserDialog(User user) {
        UserFormDialog dialog = new UserFormDialog((Frame) SwingUtilities.getWindowAncestor(this), user);
        dialog.setVisible(true);
        if (dialog.isSaved()) {
            refreshData();
        }
    }

    private void handleEdit() {
        int row = userTable.getSelectedRow();
        if (row < 0) {
            DialogUtils.showWarning(this, "Thông báo", "Vui lòng chọn một user!");
            return;
        }

        int userId = (int) tableModel.getValueAt(row, 0);
        try {
            User user = userService.getUserById(userId);
            openUserDialog(user);
        } catch (Exception e) {
            DialogUtils.showError(this, "Lỗi", "Lỗi khi tải user: " + e.getMessage());
        }
    }

    private void handleToggle() {
        int row = userTable.getSelectedRow();
        if (row < 0) {
            DialogUtils.showWarning(this, "Thông báo", "Vui lòng chọn một user!");
            return;
        }

        int userId = (int) tableModel.getValueAt(row, 0);
        if (DialogUtils.showConfirm(this, "Xác nhận", "Bạn chắc chắn muốn thay đổi trạng thái?")) {
            try {
                userService.toggleUserStatus(userId);
                DialogUtils.showInfo(this, "Thành công", "Cập nhật trạng thái thành công!");
                refreshData();
            } catch (Exception e) {
                DialogUtils.showError(this, "Lỗi", "Lỗi khi cập nhật: " + e.getMessage());
            }
        }
    }

    private void handleDelete() {
        int row = userTable.getSelectedRow();
        if (row < 0) {
            DialogUtils.showWarning(this, "Thông báo", "Vui lòng chọn một user!");
            return;
        }

        int userId = (int) tableModel.getValueAt(row, 0);
        if (DialogUtils.showConfirm(this, "Xác nhận", "Bạn chắc chắn muốn xóa user này?")) {
            try {
                userService.deleteUser(userId);
                DialogUtils.showInfo(this, "Thành công", "Xóa user thành công!");
                refreshData();
            } catch (Exception e) {
                DialogUtils.showError(this, "Lỗi", "Lỗi khi xóa: " + e.getMessage());
            }
        }
    }

    private void loadTableData(List<User> users) {
        tableModel.setRowCount(0);
        for (User user : users) {
            String status = user.isActive() ? "Hoạt động" : "Không hoạt động";
            String regDate = user.getRegistrationDate() != null ?
                    user.getRegistrationDate().toLocalDate().toString() : "N/A";
            tableModel.addRow(new Object[]{
                    user.getUserId(),
                    user.getEmail(),
                    user.getUserTypeName(),
                    status,
                    regDate
            });
        }
    }

    public void refreshData() {
        searchField.setText("");
        try {
            List<User> users = userService.getAllUsers();
            loadTableData(users);
        } catch (Exception e) {
            DialogUtils.showError(this, "Lỗi", "Không th��� tải dữ liệu: " + e.getMessage());
        }
    }
}