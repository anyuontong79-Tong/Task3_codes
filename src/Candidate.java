public class Candidate {

    private static final String[] CENTRES = {"Kampala Central Centre", "Gulu Centre", "Mbarara Centre"};
    private static int candidatesCreated = 0;


    static {
        System.out.println("[STATIC BLOCK] Candidate class loaded (runs only once).");
    }

    private final String name;
    private final String school;
    private final int candidateNumber;
    private String registrationStatus;
    private String examCentre;
    {
        registrationStatus = "PENDING";
        examCentre = CENTRES[candidatesCreated % CENTRES.length];
        System.out.println("[INSTANCE BLOCK] Defaults set: status = " + registrationStatus
                + ", centre = " + examCentre);
    }


    public Candidate(String name, String school) {
        candidatesCreated++;
        this.name = name;
        this.school = school;
        this.candidateNumber = ExamSettings.getExamYear() * 1000 + candidatesCreated;
        System.out.println("[CONSTRUCTOR] Candidate created: " + name + " (" + school
                + "), number " + candidateNumber);
    }

    public void payRegistrationFee() {
        registrationStatus = "REGISTERED";
        System.out.printf("%s paid UGX %,d -> status is now %s%n",
                name, ExamSettings.getRegistrationFee(), registrationStatus);
    }

    public void displayDetails() {
        System.out.println("Candidate No. : " + candidateNumber);
        System.out.println("Name          : " + name);
        System.out.println("School        : " + school);
        System.out.println("Status        : " + registrationStatus);
        System.out.println("Exam centre   : " + examCentre);
    }
}
