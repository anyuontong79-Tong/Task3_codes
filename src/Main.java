public class Main {

    public static void main(String[] args) {
        System.out.println("[MAIN] Application started. No Candidate objects exist yet.");

        System.out.println("\n--- Step 1: load general examination settings ---");
        ExamSettings.displaySettings();

        System.out.println("\n--- Step 2: register the FIRST candidate ---");
        Candidate first = new Candidate("Aber Grace", "Gulu High School");
        first.payRegistrationFee();

        System.out.println("\n--- Step 3: register the SECOND candidate ---");
        Candidate second = new Candidate("Mukasa Brian", "Kings College Budo");

        System.out.println("\n--- Step 4: register the THIRD candidate ---");
        Candidate third = new Candidate("Tumusiime Esther", "Mbarara High School");
        third.payRegistrationFee();

        System.out.println("\n--- Final candidate details ---");
        first.displayDetails();
        System.out.println();
        second.displayDetails();
        System.out.println();
        third.displayDetails();
    }
}
