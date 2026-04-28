package entity;

/**
 * Entity ánh xạ bảng job_seeker_profile
 */
public class JobSeekerProfile {
    private int userAccountId;
    private String firstName;
    private String lastName;
    private String city;
    private String country;
    private String state;
    private String employmentType;
    private String workAuthorization;
    private String profilePhoto;
    private String resume;
    private String email; // JOIN từ users

    public JobSeekerProfile() {}

    public int getUserAccountId() { return userAccountId; }
    public void setUserAccountId(int userAccountId) { this.userAccountId = userAccountId; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getFullName() { return firstName + " " + lastName; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getEmploymentType() { return employmentType; }
    public void setEmploymentType(String employmentType) { this.employmentType = employmentType; }

    public String getWorkAuthorization() { return workAuthorization; }
    public void setWorkAuthorization(String workAuthorization) { this.workAuthorization = workAuthorization; }

    public String getProfilePhoto() { return profilePhoto; }
    public void setProfilePhoto(String profilePhoto) { this.profilePhoto = profilePhoto; }

    public String getResume() { return resume; }
    public void setResume(String resume) { this.resume = resume; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}