package Challenges.Challenge79;

public class Employee {


    private String name;
    private int age;
    private double salary;

    Employee(int age, String name, double salary) {
        this.age = age;
        this.name = name;
        this.salary = salary;
    }



    String getEmployeeDetails(){
        return "Employee Details :\n Name :"+name+
                " Age : "+age+
                " Salary :"+salary;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

}
