public class EligibilityChecker {        //Creating the eligibility rule objects of percentage,backlog and year rules
    EligibilityRule eligibilityRule[] = {new PercentageRule(), new BacklogRule(), new GraduationYearRule()};

    public boolean  check(Candidate candidate, Job job) {
        boolean eligible = true;                 //assume the eligible is true
        for(int i= 0; i<eligibilityRule.length; i++){
            boolean pass = eligibilityRule[i].check(candidate, job);       //checking the rules of every object rule and assaining to pass
            if(pass) {                        //if pass is true print pass and if false return fail
                System.out.println(eligibilityRule[i].getRuleMethod() + ": PASS");
            } else {
                System.out.println(eligibilityRule[i].getRuleMethod() + ": FAIL");
                eligible = false;           // when the compiler into the else statement it becames false that return fail
            }
        }
        return eligible;       //returning the result
    }
}
