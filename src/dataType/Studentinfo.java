package dataType;

public class Studentinfo {
    public static void main(String[] args) {
        // name, rollnum, div, marks, attendance(true...>present false..>absent)
        // variable declartion
        String name;
        int rollnum; 
        char div;
        float marks;
        boolean attendance;
        //variable intialization
        name = "Swapnali Gade";
        rollnum = 26;
        div = 'A';
        marks = 99.99f;
        attendance = true;
        //Use
        System.out.println("My name is " + name);
        System.out.println("My roll number is " + rollnum);
        System.out.println("My division is " + div);
        System.out.println("My marks are " + marks);
        System.out.println("My attendance is " + attendance);


    }


}
