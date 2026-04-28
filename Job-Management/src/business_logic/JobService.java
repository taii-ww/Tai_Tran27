package business_logic;

import data_access.JobDAO;
import entity.JobPostActivity;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public class JobService {
    private JobDAO jobDAO = new JobDAO();

    public List<JobPostActivity> getAllJobs() throws SQLException {
        return jobDAO.getAllJobs();
    }

    public JobPostActivity getJobById(int id) throws SQLException {
        return jobDAO.getJobById(id);
    }

    public List<JobPostActivity> searchJobs(String keyword) throws SQLException {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllJobs();
        }
        return jobDAO.searchJobs(keyword.trim());
    }

    public boolean updateJob(JobPostActivity job) throws SQLException {
        if (job.getJobTitle() == null || job.getJobTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("Tiêu đề công việc không được để trống");
        }
        return jobDAO.updateJob(job);
    }

    public boolean toggleJobStatus(int jobPostId) throws SQLException {
        return jobDAO.toggleJobStatus(jobPostId);
    }

    public boolean deleteJob(int jobPostId) throws SQLException {
        return jobDAO.deleteJob(jobPostId);
    }

    public int countAppliesForJob(int jobPostId) throws SQLException {
        return jobDAO.countAppliesForJob(jobPostId);
    }

    public int countSavesForJob(int jobPostId) throws SQLException {
        return jobDAO.countSavesForJob(jobPostId);
    }

    public Map<String, Integer> getJobsByType() throws SQLException {
        return jobDAO.getJobsByType();
    }

    public Map<String, Integer> getJobsByLocation() throws SQLException {
        return jobDAO.getJobsByLocation();
    }

    public Map<String, Integer> getUsersByType() throws SQLException {
        return jobDAO.getUsersByType();
    }

    public int countActiveJobs() throws SQLException {
        return jobDAO.countQuery(
            "SELECT COUNT(*) FROM job_post_activity WHERE isActive = 1"
        );
    }

    public int countTotalApplies() throws SQLException {
        return jobDAO.countQuery(
            "SELECT COUNT(*) FROM job_seeker_apply"
        );
    }

    public int countTotalSaves() throws SQLException {
        return jobDAO.countQuery(
            "SELECT COUNT(*) FROM job_seeker_save"
        );
    }
}