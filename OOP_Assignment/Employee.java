public class Employee {

    // Attributes
    String name;
    int age;
    double salary;

    public static void main(String[] args) {

        Employee emp1 = new Employee();

        emp1.name = "Mohamed";
        emp1.age = 22;
        emp1.salary = 1500.50;

        System.out.println("Employee Name: " + emp1.name);
        System.out.println("Employee Age: " + emp1.age);
        System.out.println("Employee Salary: " + emp1.salary);
    }
}