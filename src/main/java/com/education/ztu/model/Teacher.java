package model;

public class Teacher extends Person {
    
    private static int counter = 0;

    private Car car;
    private String university;
    private String subject;
    private int experienceYears;

    public Teacher()
    {
        super();
        this.car = new Car("unknown");
        this.university = "unknown";
        this.subject = "unknown";
        this.experienceYears = 0;
        addFullInfo();
        counter++;
    }

    public Teacher(String firstname, String lastname, Integer age, Gender gender, Location location, Car car, String university, String subject)
    {
        super(firstname, lastname, age, gender, location);
        this.car = car;
        this.university = university;
        this.subject = subject;
        addFullInfo();
        counter++;
    }

    public int showCounter()
    {
       return counter;
    }

    @Override
    public void getOccupation()
    {
        System.out.println("teacher");
    }

    protected void addFullInfo()
    {
        super.updateFullInfo();
        this.fullInfo += "\ncar: " + this.car +
                        "\nuniversity: " + this.university + 
                        "\nsubject: " + this.subject;
    }

    public String getFullInfo()
    {
        return this.fullInfo;
    }

    public void setUniversity(String university)
    {
        this.university = university;
        addFullInfo();
    }

    public String getUniversity()
    {
        return this.university;
    }

    public void setSubject(String subject)
    {
        this.subject = subject;
        addFullInfo();
    }

    public String getSubject()
    {
        return this.subject;
    }

    public void setCar(Car car)
    {
        this.car = car;
        addFullInfo();
    }

    public Car getCar()
    {
        return this.car;
    }

    public void setExperienceYears(int experienceYears)
    {
        this.experienceYears = experienceYears;
        addFullInfo();
    }

    public int getExperienceYears()
    {
        return this.experienceYears;
    }
}
