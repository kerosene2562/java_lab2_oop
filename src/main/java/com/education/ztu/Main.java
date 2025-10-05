import model.Location;
import interfaces.Human;
import model.Car;
import model.Employee;
import model.Gender;
import model.Student;
import model.Person;

public class Main 
{
    public static void main(String[] args) 
    {
        Student student = new Student("Sasha", "Romanets", 21, Gender.male, Location.Zhytomyr, 3, "Computer Science", "ZDTU", 152.5f);
        System.out.println(student.getFullInfo());
        student.setExamGrade(155.0f);
        System.out.println("Total Students: " + student.showCounter());

        student.sayName();
        student.sayAge();
        student.sayGender();
        student.sayLocation();
        student.whoIAm();
        student.getOccupation();
        System.out.println(student.getFullInfo());

        Student student2 = new Student("Yarik", "Marchuk", 20, Gender.male, Location.Zhytomyr, 3, "Computer Science", "ZDTU", 130.5f);
        System.out.println(student2.getFullInfo());
        System.out.println("Total Students: " + student.showCounter());

        Car camry = new Car("Toyota");
        Car audi = new Car("Audi");

        Employee employee = new Employee("Vadim", "Lishchinskiy", 22, Gender.male, Location.Kyiv, audi, "KUUF", "Manager" , 5000.0f);
        System.out.println(employee.getFullInfo());
        employee.setSalary(5500.0f);
        System.out.println("Updated Salary: " + employee.getSalary());
        System.out.println("Total Employees: " + employee.showCounter());
        Employee employee2 = new Employee("Anastasia", "Kroshko", 22, Gender.female, Location.Zhytomyr, camry, "FEGG", "Developer", 6000.0f); 
        System.out.println(employee2.getFullInfo());
        System.out.println("Total Employees: " + employee2.showCounter());

        if (employee instanceof Person) {
            System.out.println("This employee is a person.");
        }
        if (student instanceof Human) {
            System.out.println("This student is a human.");
        }
    }
}