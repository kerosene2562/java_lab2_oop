package model;

import interfaces.Human;

public abstract class Person implements Human {

    protected String firstname;
    protected String lastname;
    protected Integer age;
    protected Gender gender;
    protected Location location;
    protected String fullInfo = "";

    public Person()
    {
        this("sasha", "romanets", 21, Gender.male, Location.Zhytomyr);
    }

    public Person(String firstname, String lastname, Integer age, Gender gender, Location location)
    {
        this.firstname = firstname;
        this.lastname = lastname;
        this.age = age;
        this.gender = gender;
        this.location = location;
        updateFullInfo();
    }

    protected void updateFullInfo()
    {
        this.fullInfo = "name: " + this.firstname + " " + this.lastname +
                        "\nage: " + this.age +
                        "\ngender: " + this.gender +
                        "\nlocation: " + this.location;
    }

    public void sayLocation()
    {
        System.out.println(this.location);
    }

    public void sayName()
    {
        System.out.println(this.firstname);
    }

    public void whoIAm()
    {
        System.out.println();
    }

    public void sayAge()
    {
        System.out.println(this.age);
    }

    public void sayGender()
    {
        System.out.println(this.gender);
    }

    public abstract void getOccupation();

    public void setFirstname(String firstname)
    {
        this.firstname = firstname;
    }

    public String getFirstname()
    {
        return this.firstname;
    }

    public void setLastname(String lastname)
    {
        this.lastname = lastname;
    }

    public String getLastname()
    {
        return this.lastname;
    }

    public void setAge(Integer age)
    {
        this.age = age;
    }   

    public Integer getAge()
    {
        return this.age;
    }

    public void setGender(Gender gender)
    {
        this.gender = gender;
    }

    public Gender getGender()
    {
        return this.gender;
    }

    public void setLocation(Location location)
    {
        this.location = location;   
    }

    public Location getLocation()
    {
        return this.location;
    }

    public String getFullInfo()
    {
        return this.fullInfo;
    }
}
