package project;
public class Job {
    private int jobId;
    private String title;
    private String dept;
    private String location;
    private String status;

    public Job(int jobId, String title, String dept, String location, String status) {
        this.jobId = jobId;
        this.title = title;
        this.dept = dept;
        this.location = location;
        this.status = status;
    }

    public int getJobId() { return jobId; }
    public String getTitle() { return title; }
    public String getDept() { return dept; }
    public String getLocation() { return location; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    
    public void printJob() {
        System.out.println(" Job ID: " + jobId ); 
        System.out.println(" Title: " + title );
        System.out.println( " Dept: " + dept); 
        System.out.println( " Location: " + location);
        System.out.println( " Status: " + status);
    }

    public void closeJob() { this.status = "Closed"; }
}
