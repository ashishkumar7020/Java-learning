package Challenges.Challenge79;

public class EmployeeTest {
    static void main() {
        Employee emp = new Employee(20,"Ashish Kumar", 100000);

        System.out.println(emp.getEmployeeDetails());

        emp.setName("Ashi");
        System.out.println(emp.getEmployeeDetails());
    }
}
