package model;

public class Student extends Person {

    private static int counter = 0;

    private int course;
    private String speciality;
    private String university;
    private float examGrade;
    private String educationForm;
    private int reprimandCount;

    public Student()
    {
        super();
        this.course = 1;
        this.speciality = "unknown";
        this.university = "unknown";
        this.examGrade = 0.0f;
        this.educationForm = educationForm();
        this.reprimandCount = 0;
        updateFullInfo();
        counter++;
    }

    public Student(String firstname, String lastname, Integer age, Gender gender, Location location, int course, String speciality, String university, float examGrade)
    {
        super(firstname, lastname, age, gender, location);
        this.course = course;
        this.speciality = speciality;
        this.university = university;
        this.examGrade = examGrade;
        this.educationForm = educationForm();
        updateFullInfo();
        counter++;
    }

    public int showCounter()
    {
       return counter;
    }

    @Override
    public void getOccupation()
    {
        System.out.println("student");
    }

    protected void updateFullInfo()
    {
        super.updateFullInfo();
        this.fullInfo += "\ncourse: " + this.course + 
                        "\nspeciality: " + this.speciality + 
                        "\nuniversity: " + this.university + 
                        "\nexamGrade: " + this.examGrade +
                        "\neducationForm: " + this.educationForm + 
                        "\nreprimandCount: " + this.reprimandCount;
    }

    public String getFullInfo()
    {
        return this.fullInfo;
    }

    public void setCourse(int course)
    {
        this.course = course;
        updateFullInfo();
    }

    public int getCourse()
    {
        return this.course;
    }

    public void setSpeciality(String speciality)
    {
        this.speciality = speciality;
        updateFullInfo();
    }

    public String getSpeciality()
    {
        return this.speciality;
    }

    public void setUniversity(String university)
    {
        this.university = university;
        updateFullInfo();
    }

    public String getUniversity()
    {
        return this.university;
    }

    public void setExamGrade(float examGrade)
    {
        this.examGrade = examGrade;
        updateFullInfo();
    }

    public float getExamGrade()
    {
        return this.examGrade;
    }

    private String educationForm()
    {
        if(this.examGrade <= 175.0)
            return "contract";
        return "budget";
    }

    public String getEducationForm()
    {
        return this.educationForm;
    }

    public void setEducationForm(String educationForm)
    {
        this.educationForm = educationForm;
        updateFullInfo();
    }

    public void withdraw()
    {
        this.course = 0;
        this.educationForm = "";
        this.speciality = "";
        this.university = "";
        updateFullInfo();
    }

    public void addReprimand()
    {
        this.reprimandCount++;
        if(reprimandCount == 4)
            withdraw();
        updateFullInfo();
    }
}