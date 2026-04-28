package process_data;

import entity.JobPostActivity;
import entity.JobSeekerProfile;
import entity.User;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public class DataFilter {

    public static List<User> filterUsersByType(List<User> users, int userTypeId) {
        return users.stream()
            .filter(u -> u.getUserTypeId() == userTypeId)
            .collect(Collectors.toList());
    }

    public static List<User> filterActiveUsers(List<User> users) {
        return users.stream()
            .filter(User::isActive)
            .collect(Collectors.toList());
    }

    public static List<User> filterInactiveUsers(List<User> users) {
        return users.stream()
            .filter(u -> !u.isActive())
            .collect(Collectors.toList());
    }

    public static List<JobPostActivity> filterActiveJobs(List<JobPostActivity> jobs) {
        return jobs.stream()
            .filter(JobPostActivity::isActive)
            .collect(Collectors.toList());
    }

    public static List<JobPostActivity> filterJobsByLocation(List<JobPostActivity> jobs, String city) {
        return jobs.stream()
            .filter(j -> j.getLocationCity() != null && j.getLocationCity().equalsIgnoreCase(city))
            .collect(Collectors.toList());
    }

    public static List<JobPostActivity> filterJobsByType(List<JobPostActivity> jobs, String jobType) {
        return jobs.stream()
            .filter(j -> j.getJobType() != null && j.getJobType().equalsIgnoreCase(jobType))
            .collect(Collectors.toList());
    }

    public static List<JobPostActivity> filterJobsByCompany(List<JobPostActivity> jobs, String companyName) {
        return jobs.stream()
            .filter(j -> j.getCompanyName() != null && j.getCompanyName().equalsIgnoreCase(companyName))
            .collect(Collectors.toList());
    }

    public static List<JobPostActivity> filterJobsByRemote(List<JobPostActivity> jobs, boolean remote) {
        String remoteStr = remote ? "Có" : "Không";
        return jobs.stream()
            .filter(j -> j.getRemote() != null && j.getRemote().equals(remoteStr))
            .collect(Collectors.toList());
    }

    public static List<JobSeekerProfile> filterSeekersByCity(List<JobSeekerProfile> seekers, String city) {
        return seekers.stream()
            .filter(s -> s.getCity() != null && s.getCity().equalsIgnoreCase(city))
            .collect(Collectors.toList());
    }

    public static List<JobSeekerProfile> filterSeekersByEmploymentType(List<JobSeekerProfile> seekers, String type) {
        return seekers.stream()
            .filter(s -> s.getEmploymentType() != null && s.getEmploymentType().equalsIgnoreCase(type))
            .collect(Collectors.toList());
    }
}
