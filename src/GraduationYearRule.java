public class GraduationYearRule extends EligibilityRule{     //creating the class of graduation year rules
    @Override
    public  String getRuleMethod(){                         //get the which rule method using 
        return "Graduation Year";
    }
    @Override
    public  boolean check(Candidate candidate, Job job) {       // performing and returning the rule and the result
        return candidate.getGraduationYear() == job.getRequiredGraduationYear();
    }
    
}
