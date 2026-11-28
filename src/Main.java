import  java.util.Scanner;                              //importing the scanner file 
public class Main {
    public static void main(String[] args) {             //compiler starts  here which is the main
        Scanner scanner = new Scanner(System.in);

        String name = scanner.next();                    //Getting the Candidate details througth scanner
        double percentage = scanner.nextDouble();
        int backlogs = scanner.nextInt();
        int graduationYear = scanner.nextInt();

        Candidate candidate = new Candidate(name, percentage, backlogs, graduationYear);  // Creating the Candidate object
        Job job = new Job("infosys", "Java Developer", 65.0, 0, 2026);       // Creating the job object     

        EligibilityChecker checker = new EligibilityChecker();               //creating the eligibilitychecker object

        System.out.println("================================");              //Printing the details
        System.out.println(" PLACEMENT ELIGIBILTY RESULT ");
        System.out.println("================================");
        System.out.println();
        System.out.println("Candidate: " + candidate.getName());
        System.out.println("Company: " + job.getCompany());
        System.out.println("Role: " + job.getRole());
        System.out.println();
        
        boolean eligible = checker.check(candidate, job);                    //assaining the result of eligibility checker to variable eligible

        System.out.println();
        if (eligible) {                                                      //printing eligible or not
            System.out.println("Final Result: ELIGIBLE");
        } else {
            System.out.println("Final Result: NOT ELIGIBLE");
        }
        System.out.println();
        System.out.println("================================");
        scanner.close();
    }
}
