import java.util.LinkedHashMap;
import java.util.Map;

public class ExamSettings {

    private static final int EXAM_YEAR;
    private static final int REGISTRATION_FEE;
    private static final Map<String, String> GRADING_POLICY = new LinkedHashMap<>();

    static {
        System.out.println("[STATIC BLOCK] ExamSettings: loading central configuration...");
        EXAM_YEAR = 2026;
        REGISTRATION_FEE = 140000;
        GRADING_POLICY.put("Distinction", "80 - 100 marks");
        GRADING_POLICY.put("Credit", "60 - 79 marks");
        GRADING_POLICY.put("Pass", "40 - 59 marks");
        GRADING_POLICY.put("Fail", "0 - 39 marks");
        System.out.println("[STATIC BLOCK] ExamSettings: configuration loaded.");
    }

    public static int getExamYear() {
        return EXAM_YEAR;
    }

    public static int getRegistrationFee() {
        return REGISTRATION_FEE;
    }

    public static void displaySettings() {
        System.out.println("Exam year        : " + EXAM_YEAR);
        System.out.printf("Registration fee : UGX %,d%n", REGISTRATION_FEE);
        System.out.println("Grading policy   :");
        for (Map.Entry<String, String> entry : GRADING_POLICY.entrySet()) {
            System.out.println("   " + entry.getKey() + " = " + entry.getValue());
        }
    }
}
