package project;
public class ATSAppMain {
    public static void main(String[] args) {
        ATSService service = new ATSService();

        Job j1 = new Job(1, "Software Engineer", "IT", "Chennai", "Open");
        Job j2 = new Job(2, "HR Manager", "HR", "Bangalore", "Open");
        service.postJob(j1);
        service.postJob(j2);

        Applicant a1 = new TechApplicant(101, "Shalini", "shalini@mail.com", 7, "Java, Data Structures and Algorithms");
        Applicant a2 = new TechApplicant(102, "Sharmila", "sharmila@mail.com", 5, "Python, Java");
        Applicant a3 = new NonTechApplicant(103, "Aathi", "aathi@mail.com", 4, "Management, Communication");

        service.addApplicant(a1);
        service.addApplicant(a2);
        service.addApplicant(a3);

        service.apply(a1, j1);
        service.apply(a2, j1);
        service.apply(a3, j2);

        a1.evaluate();
        a2.evaluate();
        a3.evaluate();

        service.printApplications();

        a1.advanceStage();
        a1.advanceStage();
        a1.printApplicant();

        service.searchApplicants("java");
        service.searchApplicants(4);

        service.topCandidates();
    }
}
