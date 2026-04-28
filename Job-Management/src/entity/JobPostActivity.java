package entity;

import java.time.LocalDateTime;

/**
 * Entity ánh xạ bảng job_post_activity
 */
public class JobPostActivity {
    private int jobPostId;
    private String jobTitle;
    private String jobType;
    private String descriptionOfJob;
    private String salary;
    private String remote;
    private LocalDateTime postedDate;
    private boolean isActive;
    private int jobCompanyId;
    private int jobLocationId;
    private int postedById;

    // JOIN fields
    private String companyName;
    private String companyLogo;
    private String locationCity;
    private String locationCountry;
    private String locationState;
    private String postedByEmail;

    public JobPostActivity() {}

    public int getJobPostId() { return jobPostId; }
    public void setJobPostId(int jobPostId) { this.jobPostId = jobPostId; }

    public String getJobTitle() { return jobTitle; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }

    public String getJobType() { return jobType; }
    public void setJobType(String jobType) { this.jobType = jobType; }

    public String getDescriptionOfJob() { return descriptionOfJob; }
    public void setDescriptionOfJob(String descriptionOfJob) { this.descriptionOfJob = descriptionOfJob; }

    public String getSalary() { return salary; }
    public void setSalary(String salary) { this.salary = salary; }

    public String getRemote() { return remote; }
    public void setRemote(String remote) { this.remote = remote; }

    public LocalDateTime getPostedDate() { return postedDate; }
    public void setPostedDate(LocalDateTime postedDate) { this.postedDate = postedDate; }

    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }

    public int getJobCompanyId() { return jobCompanyId; }
    public void setJobCompanyId(int jobCompanyId) { this.jobCompanyId = jobCompanyId; }

    public int getJobLocationId() { return jobLocationId; }
    public void setJobLocationId(int jobLocationId) { this.jobLocationId = jobLocationId; }

    public int getPostedById() { return postedById; }
    public void setPostedById(int postedById) { this.postedById = postedById; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public String getCompanyLogo() { return companyLogo; }
    public void setCompanyLogo(String companyLogo) { this.companyLogo = companyLogo; }

    public String getLocationCity() { return locationCity; }
    public void setLocationCity(String locationCity) { this.locationCity = locationCity; }

    public String getLocationCountry() { return locationCountry; }
    public void setLocationCountry(String locationCountry) { this.locationCountry = locationCountry; }

    public String getLocationState() { return locationState; }
    public void setLocationState(String locationState) { this.locationState = locationState; }

    public String getPostedByEmail() { return postedByEmail; }
    public void setPostedByEmail(String postedByEmail) { this.postedByEmail = postedByEmail; }

    public String getFullLocation() {
        return locationCity + ", " + locationCountry;
    }
}