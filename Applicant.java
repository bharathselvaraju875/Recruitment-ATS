package JavaAssignment1;
import java.util.*;

public class Applicant {
    protected String appId;
    protected String name;
    protected String email;
    protected int yearsExperience;
    protected List<String> skills;
    protected String desiredRole;

    public Applicant(String appId, String name, String email, int yearsExperience, List<String> skills, String desiredRole) {
        this.appId = appId;
        this.name = name;
        this.email = email;
        this.yearsExperience = yearsExperience;
        this.skills = new ArrayList<>(skills);
        this.desiredRole = desiredRole;
    }

    public String getAppId() { return appId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public int getYearsExperience() { return yearsExperience; }
    public List<String> getSkills() { return Collections.unmodifiableList(skills); }
    public String getDesiredRole() { return desiredRole; }

    public void setEmail(String email) { this.email = email; }
    public void addSkill(String skill) { this.skills.add(skill); }
    public boolean hasSkill(String skill) { return skills.stream().anyMatch(s -> s.equalsIgnoreCase(skill)); }

    public double evaluate(Job job) {
        double score = yearsExperience * 1.0;
        if (job.getTitle() != null && desiredRole != null && job.getTitle().equalsIgnoreCase(desiredRole)) score += 2.0;
        return score;
    }

    @Override
    public String toString() {
        return String.format("%s (%s) - %d yrs - skills:%s", name, appId, yearsExperience, skills);
    }
}

