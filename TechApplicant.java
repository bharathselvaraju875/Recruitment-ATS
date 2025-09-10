package JavaAssignment1;
import java.util.*;

public class TechApplicant extends Applicant {
    private List<String> programmingLanguages;
    private boolean hasOpenSourceContributions;

    public TechApplicant(String appId, String name, String email, int yearsExperience, List<String> skills, String desiredRole,
                         List<String> programmingLanguages, boolean hasOpenSourceContributions) {
        super(appId, name, email, yearsExperience, skills, desiredRole);
        this.programmingLanguages = new ArrayList<>(programmingLanguages);
        this.hasOpenSourceContributions = hasOpenSourceContributions;
    }

    public List<String> getProgrammingLanguages() { return Collections.unmodifiableList(programmingLanguages); }
    public void addProgrammingLanguage(String lang) { this.programmingLanguages.add(lang); }
    public boolean hasOpenSource() { return hasOpenSourceContributions; }

    @Override
    public double evaluate(Job job) {
        double base = super.evaluate(job);
        base += programmingLanguages.size() * 0.8;
        if (hasOpenSourceContributions) base += 1.5;
        if (job.getTitle().toLowerCase().contains("engineer") || job.getTitle().toLowerCase().contains("developer")) base += 1.0;
        return base;
    }
}
