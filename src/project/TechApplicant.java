package project;

public class TechApplicant extends Applicant {
    public TechApplicant(int appId, String name, String email, int experience, String skills) {
        super(appId, name, email, experience, skills);
    }
    
    @Override
    public void evaluate() {
        if (skills.toLowerCase().contains("java")) {
            setScore(getExperience() * 15);
        } else {
            setScore(getExperience() * 10);
        }
    }
}

