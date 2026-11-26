public class Student {

    // Attributes
    String name;
    int mark;

    // Method
    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Mark: " + mark);
    }

    public static void main(String[] args) {

        // Creating the first object
        Student student1 = new Student();

        student1.name = "Lerato";
        student1.mark = 82;

        // Calling the method
        student1.displayInfo();

    }
}