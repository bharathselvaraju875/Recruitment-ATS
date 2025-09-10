package JavaAssignment1;
import java.util.Date;

public class Job {
    private String jobId;
    private String title;
    private String dept;
    private String location;
    private boolean open;
    private Date postedOn;

    public Job(String jobId, String title, String dept, String location, boolean open) {
        this.jobId = jobId;
        this.title = title;
        this.dept = dept;
        this.location = location;
        this.open = open;
        this.postedOn = new Date();
    }

    public String getJobId() { return jobId; }
    public String getTitle() { return title; }
    public String getDept() { return dept; }
    public String getLocation() { return location; }
    public boolean isOpen() { return open; }
    public Date getPostedOn() { return postedOn; }

    public void setTitle(String title) { this.title = title; }
    public void setDept(String dept) { this.dept = dept; }
    public void setLocation(String location) { this.location = location; }
    public void closeJob() { this.open = false; }
    public void openJob() { this.open = true; }

    @Override
    public String toString() {
        return String.format("[Job %s] %s (%s) - %s - %s",
                jobId, title, dept, location, open ? "OPEN" : "CLOSED");
    }
}

