package entity;

/**
 * Entity ánh xạ bảng recruiter_profile
 */
public class RecruiterProfile {
    private int userAccountId;
    private String firstName;
    private String lastName;
    private String company;
    private String city;
    private String country;
    private String state;
    private String profilePhoto;
    private String email; // JOIN từ users

    public RecruiterProfile() {}

    public int getUserAccountId() { return userAccountId; }
    public void setUserAccountId(int userAccountId) { this.userAccountId = userAccountId; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getFullName() { return firstName + " " + lastName; }

    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getProfilePhoto() { return profilePhoto; }
    public void setProfilePhoto(String profilePhoto) { this.profilePhoto = profilePhoto; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}