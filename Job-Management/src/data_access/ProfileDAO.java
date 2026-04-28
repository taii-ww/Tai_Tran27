package data_access;

import Connection.DatabaseConnection;
import entity.JobSeekerProfile;
import entity.RecruiterProfile;
import entity.Skills;
import schema.SQLQueries;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProfileDAO {

    private Connection getConn() {
        return DatabaseConnection.getInstance().getConnection();
    }

    // =========== JOB SEEKER ===========
    public List<JobSeekerProfile> getAllSeekers() throws SQLException {
        List<JobSeekerProfile> list = new ArrayList<>();
        try (PreparedStatement ps = getConn().prepareStatement(SQLQueries.GET_ALL_SEEKER_PROFILES);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapSeeker(rs));
        }
        return list;
    }

    public JobSeekerProfile getSeekerById(int id) throws SQLException {
        try (PreparedStatement ps = getConn().prepareStatement(SQLQueries.GET_SEEKER_BY_ID)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapSeekerFull(rs);
            }
        }
        return null;
    }

    public List<JobSeekerProfile> searchSeekers(String keyword) throws SQLException {
        List<JobSeekerProfile> list = new ArrayList<>();
        String kw = "%" + keyword + "%";
        try (PreparedStatement ps = getConn().prepareStatement(SQLQueries.SEARCH_SEEKERS)) {
            ps.setString(1, kw); ps.setString(2, kw);
            ps.setString(3, kw); ps.setString(4, kw);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapSeeker(rs));
            }
        }
        return list;
    }

    public boolean updateSeeker(JobSeekerProfile p) throws SQLException {
        try (PreparedStatement ps = getConn().prepareStatement(SQLQueries.UPDATE_SEEKER_PROFILE)) {
            ps.setString(1, p.getFirstName());
            ps.setString(2, p.getLastName());
            ps.setString(3, p.getCity());
            ps.setString(4, p.getState());
            ps.setString(5, p.getCountry());
            ps.setString(6, p.getEmploymentType());
            ps.setString(7, p.getWorkAuthorization());
            ps.setInt(8, p.getUserAccountId());
            return ps.executeUpdate() > 0;
        }
    }

    // =========== SKILLS ===========
    public List<Skills> getSkillsBySeeker(int seekerId) throws SQLException {
        List<Skills> list = new ArrayList<>();
        try (PreparedStatement ps = getConn().prepareStatement(SQLQueries.GET_SKILLS_BY_SEEKER)) {
            ps.setInt(1, seekerId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Skills s = new Skills();
                    s.setId(rs.getInt("id"));
                    s.setName(rs.getString("name"));
                    s.setExperienceLevel(rs.getString("experienceLevel"));
                    s.setYearsOfExperience(rs.getString("yearsOfExperience"));
                    s.setJobSeekerProfile(seekerId);
                    list.add(s);
                }
            }
        }
        return list;
    }

    public boolean deleteSkill(int skillId) throws SQLException {
        try (PreparedStatement ps = getConn().prepareStatement(SQLQueries.DELETE_SKILL)) {
            ps.setInt(1, skillId);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean insertSkill(Skills s) throws SQLException {
        try (PreparedStatement ps = getConn().prepareStatement(SQLQueries.INSERT_SKILL)) {
            ps.setString(1, s.getName());
            ps.setString(2, s.getExperienceLevel());
            ps.setString(3, s.getYearsOfExperience());
            ps.setInt(4, s.getJobSeekerProfile());
            return ps.executeUpdate() > 0;
        }
    }

    // =========== RECRUITER ===========
    public List<RecruiterProfile> getAllRecruiters() throws SQLException {
        List<RecruiterProfile> list = new ArrayList<>();
        try (PreparedStatement ps = getConn().prepareStatement(SQLQueries.GET_ALL_RECRUITER_PROFILES);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapRecruiter(rs));
        }
        return list;
    }

    public RecruiterProfile getRecruiterById(int id) throws SQLException {
        try (PreparedStatement ps = getConn().prepareStatement(SQLQueries.GET_RECRUITER_BY_ID)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRecruiterFull(rs);
            }
        }
        return null;
    }

    public List<RecruiterProfile> searchRecruiters(String keyword) throws SQLException {
        List<RecruiterProfile> list = new ArrayList<>();
        String kw = "%" + keyword + "%";
        try (PreparedStatement ps = getConn().prepareStatement(SQLQueries.SEARCH_RECRUITERS)) {
            ps.setString(1, kw); ps.setString(2, kw);
            ps.setString(3, kw); ps.setString(4, kw);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapRecruiter(rs));
            }
        }
        return list;
    }

    public boolean updateRecruiter(RecruiterProfile p) throws SQLException {
        try (PreparedStatement ps = getConn().prepareStatement(SQLQueries.UPDATE_RECRUITER_PROFILE)) {
            ps.setString(1, p.getFirstName());
            ps.setString(2, p.getLastName());
            ps.setString(3, p.getCompany());
            ps.setString(4, p.getCity());
            ps.setString(5, p.getState());
            ps.setString(6, p.getCountry());
            ps.setInt(7, p.getUserAccountId());
            return ps.executeUpdate() > 0;
        }
    }

    // =========== MAPPERS ===========
    private JobSeekerProfile mapSeeker(ResultSet rs) throws SQLException {
        JobSeekerProfile p = new JobSeekerProfile();
        p.setUserAccountId(rs.getInt("userAccountId"));
        p.setFirstName(rs.getString("firstName"));
        p.setLastName(rs.getString("lastName"));
        p.setCity(rs.getString("city"));
        p.setState(rs.getString("state"));
        p.setCountry(rs.getString("country"));
        p.setEmploymentType(rs.getString("employmentType"));
        p.setWorkAuthorization(rs.getString("workAuthorization"));
        try { p.setResume(rs.getString("resume")); } catch (SQLException ignored) {}
        try { p.setEmail(rs.getString("email")); } catch (SQLException ignored) {}
        return p;
    }

    private JobSeekerProfile mapSeekerFull(ResultSet rs) throws SQLException {
        JobSeekerProfile p = mapSeeker(rs);
        try { p.setProfilePhoto(rs.getString("profilePhoto")); } catch (SQLException ignored) {}
        return p;
    }

    private RecruiterProfile mapRecruiter(ResultSet rs) throws SQLException {
        RecruiterProfile p = new RecruiterProfile();
        p.setUserAccountId(rs.getInt("userAccountId"));
        p.setFirstName(rs.getString("firstName"));
        p.setLastName(rs.getString("lastName"));
        p.setCompany(rs.getString("company"));
        p.setCity(rs.getString("city"));
        p.setState(rs.getString("state"));
        p.setCountry(rs.getString("country"));
        try { p.setEmail(rs.getString("email")); } catch (SQLException ignored) {}
        return p;
    }

    private RecruiterProfile mapRecruiterFull(ResultSet rs) throws SQLException {
        RecruiterProfile p = mapRecruiter(rs);
        try { p.setProfilePhoto(rs.getString("profilePhoto")); } catch (SQLException ignored) {}
        return p;
    }
}