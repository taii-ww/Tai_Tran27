package schema;

public class SQLQueries {

    // ===================== DASHBOARD =====================
    public static final String COUNT_TOTAL_USERS       = "SELECT COUNT(*) FROM users";
    public static final String COUNT_JOB_SEEKERS       = "SELECT COUNT(*) FROM users WHERE userTypeId = 2";
    public static final String COUNT_RECRUITERS        = "SELECT COUNT(*) FROM users WHERE userTypeId = 1";
    public static final String COUNT_ACTIVE_JOBS       = "SELECT COUNT(*) FROM job_post_activity WHERE isActive = 1";
    public static final String COUNT_ACTIVE_USERS      = "SELECT COUNT(*) FROM users WHERE isActive = 1";  // ➕ THÊM
    public static final String COUNT_TOTAL_APPLIES     = "SELECT COUNT(*) FROM job_seeker_apply";
    public static final String COUNT_TOTAL_SAVES       = "SELECT COUNT(*) FROM job_seeker_save";

    public static final String JOBS_BY_TYPE =
        "SELECT jobType, COUNT(*) as cnt FROM job_post_activity GROUP BY jobType";

    public static final String JOBS_BY_LOCATION =
        "SELECT jl.city, COUNT(*) as cnt FROM job_post_activity jp " +
        "JOIN job_location jl ON jp.jobLocationId = jl.id GROUP BY jl.city";

    public static final String USERS_BY_TYPE =
        "SELECT ut.userTypeName, COUNT(u.userId) as cnt FROM users_type ut " +
        "LEFT JOIN users u ON u.userTypeId = ut.userTypeId GROUP BY ut.userTypeName";

    public static final String RECENT_JOBS =
        "SELECT TOP 5 jp.jobTitle, jc.name as companyName, jp.postedDate " +
        "FROM job_post_activity jp JOIN job_company jc ON jp.jobCompanyId = jc.id " +
        "ORDER BY jp.postedDate DESC";

    // ===================== USERS =====================
    public static final String GET_ALL_USERS =
        "SELECT u.userId, u.email, u.isActive, u.registrationDate, u.userTypeId, ut.userTypeName " +
        "FROM users u JOIN users_type ut ON u.userTypeId = ut.userTypeId " +
        "ORDER BY u.userId";

    public static final String GET_USER_BY_ID =
        "SELECT u.userId, u.email, u.isActive, u.password, u.registrationDate, u.userTypeId, ut.userTypeName " +
        "FROM users u JOIN users_type ut ON u.userTypeId = ut.userTypeId WHERE u.userId = ?";

    public static final String SEARCH_USERS =
        "SELECT u.userId, u.email, u.isActive, u.registrationDate, u.userTypeId, ut.userTypeName " +
        "FROM users u JOIN users_type ut ON u.userTypeId = ut.userTypeId " +
        "WHERE (u.email LIKE ? OR ut.userTypeName LIKE ?) ORDER BY u.userId";

    public static final String INSERT_USER =
        "INSERT INTO users (email, isActive, password, registrationDate, userTypeId) VALUES (?,?,?,GETDATE(),?)";

    public static final String UPDATE_USER =
        "UPDATE users SET email=?, isActive=?, userTypeId=? WHERE userId=?";

    public static final String UPDATE_USER_PASSWORD =
        "UPDATE users SET password=? WHERE userId=?";

    public static final String TOGGLE_USER_STATUS =       // ➕ THÊM
        "UPDATE users SET isActive = CASE WHEN isActive=1 THEN 0 ELSE 1 END WHERE userId=?";

    public static final String DELETE_USER =
        "DELETE FROM users WHERE userId=?";

    public static final String GET_ALL_USER_TYPES =
        "SELECT userTypeId, userTypeName FROM users_type";

    public static final String GET_USERS_BY_TYPE =       // ➕ THÊM
        "SELECT ut.userTypeName, COUNT(u.userId) as cnt FROM users_type ut " +
        "LEFT JOIN users u ON u.userTypeId = ut.userTypeId GROUP BY ut.userTypeName";

    // ===================== JOB SEEKER PROFILE =====================
    public static final String GET_ALL_SEEKER_PROFILES =
        "SELECT jsp.userAccountId, jsp.firstName, jsp.lastName, jsp.city, jsp.state, jsp.country, " +
        "jsp.employmentType, jsp.workAuthorization, jsp.resume, u.email " +
        "FROM job_seeker_profile jsp JOIN users u ON jsp.userAccountId = u.userId ORDER BY jsp.userAccountId";

    public static final String GET_SEEKER_BY_ID =
        "SELECT jsp.*, u.email FROM job_seeker_profile jsp " +
        "JOIN users u ON jsp.userAccountId = u.userId WHERE jsp.userAccountId = ?";

    public static final String SEARCH_SEEKERS =
        "SELECT jsp.userAccountId, jsp.firstName, jsp.lastName, jsp.city, jsp.state, jsp.country, " +
        "jsp.employmentType, jsp.workAuthorization, jsp.resume, u.email " +
        "FROM job_seeker_profile jsp JOIN users u ON jsp.userAccountId = u.userId " +
        "WHERE (jsp.firstName LIKE ? OR jsp.lastName LIKE ? OR u.email LIKE ? OR jsp.city LIKE ?) " +
        "ORDER BY jsp.userAccountId";

    public static final String UPDATE_SEEKER_PROFILE =
        "UPDATE job_seeker_profile SET firstName=?, lastName=?, city=?, state=?, country=?, " +
        "employmentType=?, workAuthorization=? WHERE userAccountId=?";

    public static final String GET_SKILLS_BY_SEEKER =
        "SELECT id, name, experienceLevel, yearsOfExperience FROM skills WHERE jobSeekerProfile = ?";

    public static final String DELETE_SKILL =
        "DELETE FROM skills WHERE id=?";

    public static final String INSERT_SKILL =
        "INSERT INTO skills (name, experienceLevel, yearsOfExperience, jobSeekerProfile) VALUES (?,?,?,?)";

    // ===================== RECRUITER PROFILE =====================
    public static final String GET_ALL_RECRUITER_PROFILES =
        "SELECT rp.userAccountId, rp.firstName, rp.lastName, rp.company, rp.city, rp.state, rp.country, u.email " +
        "FROM recruiter_profile rp JOIN users u ON rp.userAccountId = u.userId ORDER BY rp.userAccountId";

    public static final String GET_RECRUITER_BY_ID =
        "SELECT rp.*, u.email FROM recruiter_profile rp " +
        "JOIN users u ON rp.userAccountId = u.userId WHERE rp.userAccountId = ?";

    public static final String SEARCH_RECRUITERS =
        "SELECT rp.userAccountId, rp.firstName, rp.lastName, rp.company, rp.city, rp.state, rp.country, u.email " +
        "FROM recruiter_profile rp JOIN users u ON rp.userAccountId = u.userId " +
        "WHERE (rp.firstName LIKE ? OR rp.lastName LIKE ? OR rp.company LIKE ? OR u.email LIKE ?) " +
        "ORDER BY rp.userAccountId";

    public static final String UPDATE_RECRUITER_PROFILE =
        "UPDATE recruiter_profile SET firstName=?, lastName=?, company=?, city=?, state=?, country=? WHERE userAccountId=?";

    // ===================== JOBS =====================
    public static final String GET_ALL_JOBS =
        "SELECT jp.jobPostId, jp.jobTitle, jp.jobType, jp.postedDate, jp.remote, jp.salary, jp.isActive, " +
        "jc.name as companyName, jl.city as locationCity, jl.state as locationState, u.email as postedByEmail " +
        "FROM job_post_activity jp " +
        "JOIN job_company jc ON jp.jobCompanyId = jc.id " +
        "JOIN job_location jl ON jp.jobLocationId = jl.id " +
        "JOIN users u ON jp.postedById = u.userId " +
        "ORDER BY jp.postedDate DESC";

    public static final String GET_JOB_BY_ID =
        "SELECT jp.*, jc.name as companyName, jc.logo as companyLogo, " +
        "jl.city as locationCity, jl.state as locationState, jl.country as locationCountry, " +
        "u.email as postedByEmail " +
        "FROM job_post_activity jp " +
        "JOIN job_company jc ON jp.jobCompanyId = jc.id " +
        "JOIN job_location jl ON jp.jobLocationId = jl.id " +
        "JOIN users u ON jp.postedById = u.userId WHERE jp.jobPostId = ?";

    public static final String SEARCH_JOBS =
        "SELECT jp.jobPostId, jp.jobTitle, jp.jobType, jp.postedDate, jp.remote, jp.salary, jp.isActive, " +
        "jc.name as companyName, jl.city as locationCity, jl.state as locationState, u.email as postedByEmail " +
        "FROM job_post_activity jp " +
        "JOIN job_company jc ON jp.jobCompanyId = jc.id " +
        "JOIN job_location jl ON jp.jobLocationId = jl.id " +
        "JOIN users u ON jp.postedById = u.userId " +
        "WHERE (jp.jobTitle LIKE ? OR jc.name LIKE ? OR jl.city LIKE ? OR jp.jobType LIKE ?) " +
        "ORDER BY jp.postedDate DESC";

    public static final String TOGGLE_JOB_STATUS =
        "UPDATE job_post_activity SET isActive = CASE WHEN isActive=1 THEN 0 ELSE 1 END WHERE jobPostId=?";

    public static final String UPDATE_JOB =
        "UPDATE job_post_activity SET jobTitle=?, jobType=?, remote=?, salary=?, descriptionOfJob=?, isActive=? WHERE jobPostId=?";

    public static final String DELETE_JOB =
        "DELETE FROM job_post_activity WHERE jobPostId=?";

    public static final String COUNT_APPLIES_FOR_JOB =
        "SELECT COUNT(*) FROM job_seeker_apply WHERE job=?";

    public static final String COUNT_SAVES_FOR_JOB =
        "SELECT COUNT(*) FROM job_seeker_save WHERE job=?";
}