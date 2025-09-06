package project;

public class Application {
    private Applicant applicant;
    private Job job;
    private String remarks;

    public Application(Applicant applicant, Job job) {
        this.applicant = applicant;
        this.job = job;
        this.remarks = "";
    }

    // Getters and Setters
    public Applicant getApplicant() { return applicant; }
    public Job getJob() { return job; }
    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }

    public void printApplication() {
        System.out.println("Applicant " + applicant.getName() + " applied for " + job.getTitle() +
                " [" + applicant.getStage() + ", Score: " + applicant.getScore() + "]");
    }
}
