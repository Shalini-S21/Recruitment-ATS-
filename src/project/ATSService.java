package project;

public class ATSService {
    private Job[] jobs = new Job[10];
    private Applicant[] applicants = new Applicant[20];
    private Application[] applications = new Application[20];
    private int jobCount = 0, applicantCount = 0, appCount = 0;

    public void postJob(Job job) {
        jobs[jobCount++] = job;
        System.out.println("Job posted: " + job.getTitle());
    }

    // Add applicant
    public void addApplicant(Applicant applicant) {
        applicants[applicantCount++] = applicant;
        System.out.println("Applicant added: " + applicant.getName());
    }

    public void apply(Applicant applicant, Job job) {
        Application application = new Application(applicant, job);
        applications[appCount++] = application;
        System.out.println(applicant.getName() + " applied for " + job.getTitle());
    }

    public void searchApplicants(String skill) {
        System.out.println("Searching by skill: " + skill);
        for (int i = 0; i < applicantCount; i++) {
            if (applicants[i].getSkills().toLowerCase().contains(skill.toLowerCase())) {
                applicants[i].printApplicant();
            }
        }
    }

    public void searchApplicants(int minExp) {
        System.out.println("Searching by experience >= " + minExp);
        for (int i = 0; i < applicantCount; i++) {
            if (applicants[i].getExperience() >= minExp) {
                applicants[i].printApplicant();
            }
        }
    }

    public void printApplications() {
        for (int i = 0; i < appCount; i++) {
            applications[i].printApplication();
        }
    }

    public void topCandidates() {
        Applicant top = null;
        for (int i = 0; i < applicantCount; i++) {
            if (top == null || applicants[i].getScore() > top.getScore()) {
                top = applicants[i];
            }
        }
        System.out.println("Top Candidate: " + top.getName() + " with score " + top.getScore());
    }
}

