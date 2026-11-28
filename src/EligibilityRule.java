public abstract class EligibilityRule {           //Creating abstract class for eligibility rules 

    public abstract String getRuleMethod();       //Creating this abstract method for getting the which method we are using
    public abstract boolean check(Candidate candidate, Job job); //check the given rules througth this method

}


