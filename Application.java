package JavaAssignment1;
import java.util.*;

public class Application {
    private String applicationId;
    private Applicant applicant;
    private Job job;
    private Stage stage;
    private double score;
    private List<String> remarks;
    private Date appliedOn;

    public Application(String applicationId, Applicant applicant, Job job) {
        this.applicationId = applicationId;
        this.applicant = applicant;
        this.job = job;
        this.stage = Stage.APPLIED;
        this.score = 0.0;
        this.remarks = new ArrayList<>();
        this.appliedOn = new Date();
    }

    public String getApplicationId() { return applicationId; }
    public Applicant getApplicant() { return applicant; }
    public Job getJob() { return job; }
    public Stage getStage() { return stage; }
    public double getScore() { return score; }
    public List<String> getRemarks() { return Collections.unmodifiableList(remarks); }

    public void advanceStage() {
        switch (stage) {
            case APPLIED: stage = Stage.SCREENING; break;
            case SCREENING: stage = Stage.INTERVIEW; break;
            case INTERVIEW: stage = Stage.OFFER; break;
            default: break;
        }
    }

    public void setStage(Stage s) { this.stage = s; }
    public void setScore(double score) { this.score = score; }
    public void addRemark(String r) { this.remarks.add(r); }
    public Date getAppliedOn() { return appliedOn; }

    @Override
    public String toString() {
        return String.format("App[%s] %s -> %s | stage=%s | score=%.2f",
                applicationId, applicant.getName(), job.getTitle(), stage, score);
    }
}
