package project;

public class Applicant {
    protected int appId;
    protected String name;
    protected String email;
    protected int experience; 
    protected String skills;
    private int score;   
    private String stage;

    public Applicant(int appId, String name, String email, int experience, String skills) {
        this.appId = appId;
        this.name = name;
        this.email = email;
        this.experience = experience;
        this.skills = skills;
        this.stage = "Applied";
        this.score = 0;
    }

    public int getAppId() { return appId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public int getExperience() { return experience; }
    public String getSkills() { return skills; }
    public String getStage() { return stage; }
    public int getScore() { return score; }

    protected void setScore(int score) { this.score = score; }
    protected void setStage(String stage) { this.stage = stage; }

    public void advanceStage() {
        if (stage.equals("Applied")) stage = "Screening";
        else if (stage.equals("Screening")) stage = "Interview";
        else if (stage.equals("Interview")) stage = "Offer";
        else System.out.println(name + " is already at final stage.");
    }

    public void printApplicant() {
        System.out.println("ID: " + appId );
        System.out.println( " Name: " + name);
        System.out.println( " Email: " + email);
        System.out.println( " Exp: " + experience + "yrs");
        System.out.println( " Skills: " + skills);
        System.out.println( " Stage: " + stage); 
        System.out.println( " Score: " + score);
    }

    public void evaluate() {
        setScore(experience * 10);
    }
}

