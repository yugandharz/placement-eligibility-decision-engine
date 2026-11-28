public class PercentageRule extends EligibilityRule{     // class of percentage rules
    @Override
    public  String getRuleMethod(){                       //get the which rule method using like percentage
        return "percentage";
    }
    @Override
    public  boolean check(Candidate candidate, Job job) {      // performing and returning the rule and the result
        return candidate.getPercentage() >= job.getMinimumPercentage();
    }

}
