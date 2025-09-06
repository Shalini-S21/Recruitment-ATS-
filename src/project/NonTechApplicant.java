package project;

public class NonTechApplicant extends Applicant {
    public NonTechApplicant(int appId, String name, String email, int experience, String skills) {
        super(appId, name, email, experience, skills);
    }

    @Override
    public void evaluate() {
        if (skills.toLowerCase().contains("management")) {
            setScore(getExperience() * 12);
        } else {
            setScore(getExperience() * 8);
        }
    }
}
