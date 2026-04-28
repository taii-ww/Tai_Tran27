package business_logic;

import data_access.ProfileDAO;
import entity.JobSeekerProfile;
import entity.RecruiterProfile;
import entity.Skills;

import java.sql.SQLException;
import java.util.List;

public class ProfileService {
    private ProfileDAO profileDAO = new ProfileDAO();

    // ===== JOB SEEKER =====
    public List<JobSeekerProfile> getAllSeekers() throws SQLException {
        return profileDAO.getAllSeekers();
    }

    public JobSeekerProfile getSeekerById(int id) throws SQLException {
        return profileDAO.getSeekerById(id);
    }

    public List<JobSeekerProfile> searchSeekers(String keyword) throws SQLException {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllSeekers();
        }
        return profileDAO.searchSeekers(keyword.trim());
    }

    public boolean updateSeeker(JobSeekerProfile profile) throws SQLException {
        if (profile.getFirstName() == null || profile.getFirstName().trim().isEmpty()) {
            throw new IllegalArgumentException("Tên không được để trống");
        }
        return profileDAO.updateSeeker(profile);
    }

    // ===== SKILLS =====
    public List<Skills> getSkillsBySeeker(int seekerId) throws SQLException {
        return profileDAO.getSkillsBySeeker(seekerId);
    }

    public boolean addSkill(int seekerId, String name, String level, String years) throws SQLException {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Tên kỹ năng không được để trống");
        }
        Skills skill = new Skills();
        skill.setName(name.trim());
        skill.setExperienceLevel(level);
        skill.setYearsOfExperience(years);
        skill.setJobSeekerProfile(seekerId);
        return profileDAO.insertSkill(skill);
    }

    public boolean deleteSkill(int skillId) throws SQLException {
        return profileDAO.deleteSkill(skillId);
    }

    // ===== RECRUITER =====
    public List<RecruiterProfile> getAllRecruiters() throws SQLException {
        return profileDAO.getAllRecruiters();
    }

    public RecruiterProfile getRecruiterById(int id) throws SQLException {
        return profileDAO.getRecruiterById(id);
    }

    public List<RecruiterProfile> searchRecruiters(String keyword) throws SQLException {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllRecruiters();
        }
        return profileDAO.searchRecruiters(keyword.trim());
    }

    public boolean updateRecruiter(RecruiterProfile profile) throws SQLException {
        if (profile.getFirstName() == null || profile.getFirstName().trim().isEmpty()) {
            throw new IllegalArgumentException("Tên không được để trống");
        }
        return profileDAO.updateRecruiter(profile);
    }
}