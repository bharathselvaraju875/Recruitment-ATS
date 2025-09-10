package JavaAssignment1;
public class NonTechApplicant extends Applicant {
    private String domainExpertise;
    private boolean certification;

    public NonTechApplicant(String appId, String name, String email, int yearsExperience, java.util.List<String> skills, String desiredRole,
                             String domainExpertise, boolean certification) {
        super(appId, name, email, yearsExperience, skills, desiredRole);
        this.domainExpertise = domainExpertise;
        this.certification = certification;
    }

    public String getDomainExpertise() { return domainExpertise; }
    public boolean hasCertification() { return certification; }

    @Override
    public double evaluate(Job job) {
        double base = super.evaluate(job);
        if (domainExpertise != null && job.getDept() != null && job.getDept().equalsIgnoreCase(domainExpertise)) base += 1.5;
        if (certification) base += 1.0;
        return base;
    }
}

