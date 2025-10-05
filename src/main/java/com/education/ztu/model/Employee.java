package model;

public class Employee extends Person {

    private static int counter = 0;

    private Car car;
    private String company;
    private String position;
    private float salary;

    public Employee()
    {
        super();
        this.car = new Car("Unknown");
        this.company = "Unknown";
        this.position = "Unknown";
        this.salary = 0.0f;
        addFullInfo();
        counter++;
    }

    public Employee(String firstname, String lastname, Integer age, Gender gender, Location location, Car car, String company, String position, float salary)
    {
        super(firstname, lastname, age, gender, location);
        this.car = car;
        this.company = company;
        this.position = position;
        this.salary = salary;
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
        System.out.println("employee");
    }

    protected void addFullInfo()
    {
        super.updateFullInfo();
        this.fullInfo += "\ncar: " + this.car.getBrand() +
                        "\ncompany: " + this.company + 
                        "\nposition: " + this.position;
    }


    public String getFullInfo()
    {
        return this.fullInfo;
    }

    public void setCompany(String company)
    {
        this.company = company;
        addFullInfo();
    }

    public String getCompany()
    {
        return this.company;
    }

    public void setPosition(String position)
    {
        this.position = position;
        addFullInfo();
    }

    public String getPosition()
    {
        return this.position;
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

    public void setSalary(float salary)
    {
        this.salary = salary;
        addFullInfo();
    }

    public float getSalary()
    {
        return this.salary;
    }
}
