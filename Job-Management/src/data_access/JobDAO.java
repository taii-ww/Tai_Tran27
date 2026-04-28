package data_access;

import Connection.DatabaseConnection;
import entity.JobPostActivity;
import schema.SQLQueries;

import java.sql.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class JobDAO {

    private Connection getConn() {
        return DatabaseConnection.getInstance().getConnection();
    }

    public List<JobPostActivity> getAllJobs() throws SQLException {
        List<JobPostActivity> list = new ArrayList<>();
        try (PreparedStatement ps = getConn().prepareStatement(SQLQueries.GET_ALL_JOBS);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapJobSummary(rs));
        }
        return list;
    }

    public JobPostActivity getJobById(int id) throws SQLException {
        try (PreparedStatement ps = getConn().prepareStatement(SQLQueries.GET_JOB_BY_ID)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapJobFull(rs);
            }
        }
        return null;
    }

    public List<JobPostActivity> searchJobs(String keyword) throws SQLException {
        List<JobPostActivity> list = new ArrayList<>();
        String kw = "%" + keyword + "%";
        try (PreparedStatement ps = getConn().prepareStatement(SQLQueries.SEARCH_JOBS)) {
            ps.setString(1, kw); ps.setString(2, kw);
            ps.setString(3, kw); ps.setString(4, kw);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapJobSummary(rs));
            }
        }
        return list;
    }

    public boolean toggleJobStatus(int jobPostId) throws SQLException {
        try (PreparedStatement ps = getConn().prepareStatement(SQLQueries.TOGGLE_JOB_STATUS)) {
            ps.setInt(1, jobPostId);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean updateJob(JobPostActivity j) throws SQLException {
        try (PreparedStatement ps = getConn().prepareStatement(SQLQueries.UPDATE_JOB)) {
            ps.setString(1, j.getJobTitle());
            ps.setString(2, j.getJobType());
            ps.setString(3, j.getRemote());
            ps.setString(4, j.getSalary());
            ps.setString(5, j.getDescriptionOfJob());
            ps.setBoolean(6, j.isActive());
            ps.setInt(7, j.getJobPostId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteJob(int jobPostId) throws SQLException {
        try (PreparedStatement ps = getConn().prepareStatement(SQLQueries.DELETE_JOB)) {
            ps.setInt(1, jobPostId);
            return ps.executeUpdate() > 0;
        }
    }

    public int countAppliesForJob(int jobPostId) throws SQLException {
        try (PreparedStatement ps = getConn().prepareStatement(SQLQueries.COUNT_APPLIES_FOR_JOB)) {
            ps.setInt(1, jobPostId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }

    public int countSavesForJob(int jobPostId) throws SQLException {
        try (PreparedStatement ps = getConn().prepareStatement(SQLQueries.COUNT_SAVES_FOR_JOB)) {
            ps.setInt(1, jobPostId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }

    public Map<String, Integer> getJobsByType() throws SQLException {
        Map<String, Integer> map = new LinkedHashMap<>();
        try (PreparedStatement ps = getConn().prepareStatement(SQLQueries.JOBS_BY_TYPE);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) map.put(rs.getString("jobType"), rs.getInt("cnt"));
        }
        return map;
    }

    public Map<String, Integer> getJobsByLocation() throws SQLException {
        Map<String, Integer> map = new LinkedHashMap<>();
        try (PreparedStatement ps = getConn().prepareStatement(SQLQueries.JOBS_BY_LOCATION);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) map.put(rs.getString("city"), rs.getInt("cnt"));
        }
        return map;
    }

    public Map<String, Integer> getUsersByType() throws SQLException {
        Map<String, Integer> map = new LinkedHashMap<>();
        try (PreparedStatement ps = getConn().prepareStatement(SQLQueries.USERS_BY_TYPE);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) map.put(rs.getString("userTypeName"), rs.getInt("cnt"));
        }
        return map;
    }

    // ➕ THÊM METHOD NÀY
    public int countQuery(String sql) throws SQLException {
        try (PreparedStatement ps = getConn().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            return rs.next() ? rs.getInt(1) : 0;
        }
    }

    private JobPostActivity mapJobSummary(ResultSet rs) throws SQLException {
        JobPostActivity j = new JobPostActivity();
        j.setJobPostId(rs.getInt("jobPostId"));
        j.setJobTitle(rs.getString("jobTitle"));
        j.setJobType(rs.getString("jobType"));
        j.setRemote(rs.getString("remote"));
        j.setSalary(rs.getString("salary"));
        j.setActive(rs.getBoolean("isActive"));
        j.setCompanyName(rs.getString("companyName"));
        j.setLocationCity(rs.getString("locationCity"));
        j.setLocationState(rs.getString("locationState"));
        j.setPostedByEmail(rs.getString("postedByEmail"));
        Timestamp ts = rs.getTimestamp("postedDate");
        if (ts != null) j.setPostedDate(ts.toLocalDateTime());
        return j;
    }

    private JobPostActivity mapJobFull(ResultSet rs) throws SQLException {
        JobPostActivity j = mapJobSummary(rs);
        j.setDescriptionOfJob(rs.getString("descriptionOfJob"));
        j.setJobCompanyId(rs.getInt("jobCompanyId"));
        j.setCompanyLogo(rs.getString("companyLogo"));
        j.setJobLocationId(rs.getInt("jobLocationId"));
        try { j.setLocationCountry(rs.getString("locationCountry")); } catch (SQLException ignored) {}
        j.setPostedById(rs.getInt("postedById"));
        return j;
    }
}
