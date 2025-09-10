package JavaAssignment1;
import java.util.*;
import java.util.stream.Collectors;

public class ATSService {
    private Map<String, Job> jobs = new HashMap<>();
    private Map<String, Applicant> applicants = new HashMap<>();
    private Map<String, Application> applications = new HashMap<>();

    private int jobCounter = 100;
    private int applicantCounter = 1000;
    private int applicationCounter = 5000;

    // Add job posting
    public Job addJob(String title, String dept, String location) {
        String jobId = "J" + jobCounter++;
        Job job = new Job(jobId, title, dept, location, true);
        jobs.put(jobId, job);
        return job;
    }

    // Add applicant
    public Applicant addApplicant(Applicant applicant) {
        applicants.put(applicant.getAppId(), applicant);
        return applicant;
    }

    public Applicant createTechApplicant(String name, String email, int years, List<String> skills, String role, List<String> langs, boolean openSource) {
        String appId = "A" + applicantCounter++;
        TechApplicant tech = new TechApplicant(appId, name, email, years, skills, role, langs, openSource);
        return addApplicant(tech);
    }

    public Applicant createNonTechApplicant(String name, String email, int years, List<String> skills, String role, String domain, boolean cert) {
        String appId = "A" + applicantCounter++;
        NonTechApplicant nontech = new NonTechApplicant(appId, name, email, years, skills, role, domain, cert);
        return addApplicant(nontech);
    }

    // Apply for a job
    public Application apply(Applicant applicant, Job job) {
        String appId = "AP" + applicationCounter++;
        Application app = new Application(appId, applicant, job);
        applications.put(appId, app);
        return app;
    }

    // Advance stage for application
    public void advanceApplication(Application app) {
        app.advanceStage();
    }

    // Search applicants by skill
    public List<Applicant> searchApplicants(String skill) {
        return applicants.values().stream()
                .filter(a -> a.hasSkill(skill))
                .collect(Collectors.toList());
    }

    // Search applicants by years of experience
    public List<Applicant> searchApplicants(int minYears) {
        return applicants.values().stream()
                .filter(a -> a.getYearsExperience() >= minYears)
                .collect(Collectors.toList());
    }

    // Search applicants by keyword in name/email/role
    public List<Applicant> searchApplicantsByKeyword(String keyword) {
        String key = keyword.toLowerCase();
        return applicants.values().stream()
                .filter(a -> a.getName().toLowerCase().contains(key)
                        || a.getEmail().toLowerCase().contains(key)
                        || a.getDesiredRole().toLowerCase().contains(key))
                .collect(Collectors.toList());
    }

    // Run screening for all applications for a job
    public void runScreening(String jobId) {
        System.out.println("Running screening for job " + jobId);
        for (Application app : applications.values()) {
            if (app.getJob().getJobId().equals(jobId) && app.getStage() == Stage.APPLIED) {
                double baseScore = app.getApplicant().evaluate(app.getJob());
                double finalScore = baseScore + Math.random() * 2; // add some randomness
                app.setScore(finalScore);
                app.addRemark("Passed automated screening");
                app.advanceStage();
            }
        }
    }

    // Rank applications by score for a job
    public List<Application> rankByScore(String jobId) {
        return applications.values().stream()
                .filter(a -> a.getJob().getJobId().equals(jobId))
                .sorted(Comparator.comparingDouble(Application::getScore).reversed())
                .collect(Collectors.toList());
    }

    // Print job pipeline by stage
    public void printPipeline(String jobId) {
        System.out.println("--- Job Pipeline for " + jobId + " ---");
        for (Stage s : Stage.values()) {
            System.out.println("--- " + s + " ---");
            for (Application app : applications.values()) {
                if (app.getJob().getJobId().equals(jobId) && app.getStage() == s) {
                    System.out.println(app);
                }
            }
        }
    }

    // List all applications
    public void listApplications() {
        for (Application app : applications.values()) {
            System.out.println(app);
        }
    }
}

