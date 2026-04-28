package process_data;

import business_logic.JobService;
import business_logic.UserService;
import entity.JobPostActivity;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DashboardProcessor {
    private UserService userService = new UserService();
    private JobService jobService = new JobService();

    public Map<String, Integer> getDashboardStats() throws SQLException {
        Map<String, Integer> stats = new HashMap<>();
        stats.put("totalUsers", userService.countTotal());
        stats.put("jobSeekers", userService.countSeekers());
        stats.put("recruiters", userService.countRecruiters());
        stats.put("activeJobs", jobService.countActiveJobs());
        stats.put("totalApplies", jobService.countTotalApplies());
        stats.put("totalSaves", jobService.countTotalSaves());
        return stats;
    }

    public Map<String, Integer> getJobsByType() throws SQLException {
        return jobService.getJobsByType();
    }

    public Map<String, Integer> getJobsByLocation() throws SQLException {
        return jobService.getJobsByLocation();
    }

    public Map<String, Integer> getUsersByType() throws SQLException {
        return jobService.getUsersByType();
    }

    public List<JobPostActivity> getRecentJobs(int limit) throws SQLException {
        List<JobPostActivity> allJobs = jobService.getAllJobs();
        return allJobs.size() > limit ? allJobs.subList(0, limit) : allJobs;
    }

    public Map<String, Object> getDetailedDashboardData() throws SQLException {
        Map<String, Object> data = new HashMap<>();
        data.put("stats", getDashboardStats());
        data.put("jobsByType", getJobsByType());
        data.put("jobsByLocation", getJobsByLocation());
        data.put("usersByType", getUsersByType());
        data.put("recentJobs", getRecentJobs(5));
        data.put("lastUpdated", LocalDateTime.now());
        return data;
    }
}
