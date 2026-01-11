package Challenges;

public class Challenge70 {
    String name;
    int age;


    public Challenge70(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Student Details : name is "+name+" and age is "+age;
    }

    static void main() {
        Challenge70 Student1 = new Challenge70("Ashish Kumar", 20);
        System.out.println(Student1);
    }
}
