public class Candidate {
    private String name;                                //creating private instance variables of candidate details
    private double percentage;
    private int backlogs;
    private int graduationYear;

    public Candidate(String name, double percentage, int backlogs, int graduationYear) {
        this.name = name;                              //Asssaining the values to instance variable, using the this keyword
        this.percentage = percentage;
        this.backlogs = backlogs;
        this.graduationYear = graduationYear;
    }
    public String getName() {                          //getter methods for private variables
        return name;
    }

    public double getPercentage() {
        return percentage;
    }

    public int getBacklogs() {
        return backlogs;
    }

    public int getGraduationYear() {
        return graduationYear;
    }
}
