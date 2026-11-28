public class BacklogRule extends EligibilityRule {    // creating the class of backlog rules 
    @Override
    public  String getRuleMethod(){                    //get the which rule method using 
        return "Backlogs";
    }
    @Override
    public  boolean check(Candidate candidate, Job job) {       // performing and returning the rule and the result
        return candidate.getBacklogs() >= job.getMaximumBacklogs();
    }
}

