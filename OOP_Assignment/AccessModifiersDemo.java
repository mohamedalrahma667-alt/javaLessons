class StudentInfo {

    public String name = "Lerato";

    private int mark = 82;

    protected String department = "Software Engineering";

    String university = "ULK";

    public int getMark() {
        return mark;
    }
}

public class AccessModifiersDemo {

    public static void main(String[] args) {

        StudentInfo student = new StudentInfo();

        // Accessing public attribute
        System.out.println("Name: " + student.name);

        // Accessing private attribute through getter
        System.out.println("Mark: " + student.getMark());

        // Accessing protected attribute
        System.out.println("Department: " + student.department);

        // Accessing default attribute
        System.out.println("University: " + student.university);
    }
}