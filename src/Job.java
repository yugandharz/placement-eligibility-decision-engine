public class Job {                                             //Creating job details
    private String company;                                    //creating private instance variables of details
    private String role;
    private double minimumPercentage;
    private int maximumBacklogs;
    private int requiredGraduationYear;

    public Job(String company, String role, double minimumPercentage, int maximumBacklogs, int requiredGraduationYear) {
        this.company = company;                                //Assaining the values to private variables
        this.role = role;
        this.minimumPercentage = minimumPercentage;
        this.maximumBacklogs = maximumBacklogs;
        this.requiredGraduationYear = requiredGraduationYear;
    }

    public String getCompany(){                                //Creating getter methods for job class for getting the values
        return company;
    }

    public String getRole(){
        return role;
    }

    public double getMinimumPercentage(){
        return minimumPercentage;
    }

    public int getMaximumBacklogs() {
        return maximumBacklogs;
    }

    public int getRequiredGraduationYear(){
        return requiredGraduationYear;
    }
}
