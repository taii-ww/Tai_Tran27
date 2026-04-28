package gui;

import business_logic.JobService;
import business_logic.UserService;
import gui.UIConstants;
import gui.RoundedButton;
import gui.StatCard;
import process_data.DashboardProcessor;
import utils.DialogUtils;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.general.DefaultPieDataset;
import org.jfree.data.category.DefaultCategoryDataset;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class DashboardPanel extends JPanel {
    private DashboardProcessor dashboardProcessor = new DashboardProcessor();
    private UserService userService = new UserService();
    private JobService jobService = new JobService();

    private StatCard totalUsersCard, jobSeekersCard, recruitersCard, activeJobsCard, appliesCard, savesCard;
    private RoundedButton refreshBtn;

    public DashboardPanel() {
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

        JLabel titleLabel = new JLabel("📊 Dashboard");
        titleLabel.setFont(UIConstants.FONT_TITLE);
        titleLabel.setForeground(UIConstants.TEXT_COLOR);

        refreshBtn = new RoundedButton("🔄 Làm mới");
        refreshBtn.addActionListener(e -> refreshData());

        headerPanel.add(titleLabel, BorderLayout.WEST);
        headerPanel.add(refreshBtn, BorderLayout.EAST);

        add(headerPanel, BorderLayout.NORTH);

        // ========== STAT CARDS ==========
        JPanel statsPanel = new JPanel(new GridLayout(2, 3, 15, 15));
        statsPanel.setBackground(UIConstants.BG_COLOR);
        statsPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));

        totalUsersCard = new StatCard("Tổng Users", "0", UIConstants.PRIMARY_COLOR);
        jobSeekersCard = new StatCard("Job Seekers", "0", new Color(52, 152, 219));
        recruitersCard = new StatCard("Recruiters", "0", new Color(46, 204, 113));
        activeJobsCard = new StatCard("Active Jobs", "0", new Color(241, 196, 15));
        appliesCard = new StatCard("Applies", "0", new Color(155, 89, 182));
        savesCard = new StatCard("Saves", "0", new Color(230, 126, 34));

        statsPanel.add(totalUsersCard);
        statsPanel.add(jobSeekersCard);
        statsPanel.add(recruitersCard);
        statsPanel.add(activeJobsCard);
        statsPanel.add(appliesCard);
        statsPanel.add(savesCard);

        add(statsPanel, BorderLayout.CENTER);

        // ========== CHARTS ==========
        JPanel chartsPanel = new JPanel(new GridLayout(1, 2, 15, 0));
        chartsPanel.setBackground(UIConstants.BG_COLOR);

        chartsPanel.add(createJobsByTypeChart());
        chartsPanel.add(createUsersByTypeChart());

        add(chartsPanel, BorderLayout.SOUTH);
    }

    private ChartPanel createJobsByTypeChart() {
        try {
            Map<String, Integer> jobsByType = jobService.getJobsByType();
            DefaultPieDataset dataset = new DefaultPieDataset();
            jobsByType.forEach(dataset::setValue);

            JFreeChart chart = ChartFactory.createPieChart(
                    "Jobs by Type",
                    dataset,
                    true,
                    true,
                    false
            );

            chart.getTitle().setFont(UIConstants.FONT_HEADER);
            return new ChartPanel(chart);
        } catch (Exception e) {
            return new ChartPanel(null);
        }
    }

    private ChartPanel createUsersByTypeChart() {
        try {
            Map<String, Integer> usersByType = jobService.getUsersByType();
            DefaultCategoryDataset dataset = new DefaultCategoryDataset();
            usersByType.forEach((key, value) -> dataset.addValue(value, "Count", key));

            JFreeChart chart = ChartFactory.createBarChart(
                    "Users by Type",
                    "Type",
                    "Count",
                    dataset
            );

            chart.getTitle().setFont(UIConstants.FONT_HEADER);
            return new ChartPanel(chart);
        } catch (Exception e) {
            return new ChartPanel(null);
        }
    }

    public void refreshData() {
        try {
            Map<String, Integer> stats = dashboardProcessor.getDashboardStats();
            
            totalUsersCard.setValue(String.valueOf(stats.get("totalUsers")));
            jobSeekersCard.setValue(String.valueOf(stats.get("jobSeekers")));
            recruitersCard.setValue(String.valueOf(stats.get("recruiters")));
            activeJobsCard.setValue(String.valueOf(stats.get("activeJobs")));
            appliesCard.setValue(String.valueOf(stats.get("totalApplies")));
            savesCard.setValue(String.valueOf(stats.get("totalSaves")));

            revalidate();
            repaint();
        } catch (Exception e) {
            DialogUtils.showError(this, "Lỗi", "Không thể tải dữ liệu dashboard: " + e.getMessage());
        }
    }
}
