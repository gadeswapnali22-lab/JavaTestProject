package methodStudy;

public class StudentInformation {
    public static void main(String[] args) {
        studentData();
        studentData("daivik", 60, 'B', 80.88f, true);
        studentData("Sagar", 70, 'c', 77.77f, true);


    }

    public static void studentData() {
        String name = "Swapnali";
        int rollno = 9;
        char div ='A';
        float marks = 99.99f;
        boolean result = true;
        System.out.println("My name is " + name);
        System.out.println("My rollno is " + rollno);
        System.out.println("My division is " + div);
        System.out.println("My marks are " + marks);
        System.out.println("My result is " + result);

    }

    public static void studentData(String name, int rollno, char div, float marks, boolean result) {
        System.out.println("=================================== ");
        System.out.println("My name is " + name);
        System.out.println("My rollno is " + rollno);
        System.out.println("My division are " + div);
        System.out.println("My marks are " + marks);
        System.out.println("My result is " + result);
        System.out.println("================================== ");

    }
}
