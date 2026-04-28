package com.jobportal.repository;

import com.jobportal.entity.IRecruiterJobs;
import com.jobportal.entity.JobPostActivity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.List;

public interface JobPostActivityRepository extends JpaRepository<JobPostActivity, Integer> {

    @Query(value = "SELECT COUNT(s.userId) as totalCandidates, j.jobPostId, j.jobTitle, l.id as locationId, l.city, l.state, l.country, c.id as companyId, c.name " +
            "FROM job_post_activity j " +
            "INNER JOIN job_location l ON j.jobLocationId = l.id " +
            "INNER JOIN job_company c ON j.jobCompanyId = c.id " +
            "LEFT JOIN job_seeker_apply s ON s.job = j.jobPostId " +
            "WHERE j.postedById = :recruiter " +
            "GROUP BY j.jobPostId, j.jobTitle, l.id, l.city, l.state, l.country, c.id, c.name",
            nativeQuery = true)
    List<IRecruiterJobs> getRecruiterJobs(@Param("recruiter") int recruiter);

    @Query(value = "SELECT * FROM job_post_activity j INNER JOIN job_location l ON j.jobLocationId = l.id " +
            "WHERE j.jobTitle LIKE %:job% " +
            "AND (l.city LIKE %:location% OR l.country LIKE %:location% OR l.state LIKE %:location%) " +
            "AND (j.jobType IN(:type)) " +
            "AND (j.remote IN(:remote))",
            nativeQuery = true)
    List<JobPostActivity> searchWithoutDate(@Param("job") String job,
                                            @Param("location") String location,
                                            @Param("remote") List<String> remote,
                                            @Param("type") List<String> type);

    @Query(value = "SELECT * FROM job_post_activity j INNER JOIN job_location l ON j.jobLocationId = l.id " +
            "WHERE j.jobTitle LIKE %:job% " +
            "AND (l.city LIKE %:location% OR l.country LIKE %:location% OR l.state LIKE %:location%) " +
            "AND (j.jobType IN(:type)) " +
            "AND (j.remote IN(:remote)) " +
            "AND (j.postedDate >= :date)",
            nativeQuery = true)
    List<JobPostActivity> search(@Param("job") String job,
                                 @Param("location") String location,
                                 @Param("remote") List<String> remote,
                                 @Param("type") List<String> type,
                                 @Param("date") LocalDate searchDate);
}