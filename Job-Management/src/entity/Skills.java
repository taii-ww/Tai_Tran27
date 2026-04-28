package entity;

/**
 * Entity ánh xạ bảng skills
 */
public class Skills {
    private int id;
    private String name;
    private String experienceLevel;
    private String yearsOfExperience;
    private int jobSeekerProfile;

    public Skills() {}

    public Skills(int id, String name, String experienceLevel, String yearsOfExperience, int jobSeekerProfile) {
        this.id = id;
        this.name = name;
        this.experienceLevel = experienceLevel;
        this.yearsOfExperience = yearsOfExperience;
        this.jobSeekerProfile = jobSeekerProfile;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getExperienceLevel() { return experienceLevel; }
    public void setExperienceLevel(String experienceLevel) { this.experienceLevel = experienceLevel; }

    public String getYearsOfExperience() { return yearsOfExperience; }
    public void setYearsOfExperience(String yearsOfExperience) { this.yearsOfExperience = yearsOfExperience; }

    public int getJobSeekerProfile() { return jobSeekerProfile; }
    public void setJobSeekerProfile(int jobSeekerProfile) { this.jobSeekerProfile = jobSeekerProfile; }

    @Override
    public String toString() { return name + " (" + experienceLevel + " - " + yearsOfExperience + ")"; }
}