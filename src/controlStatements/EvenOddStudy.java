package controlStatements;

public class EvenOddStudy {

    public static void main(String[] args) {
        // what is even - divided 2 -remainder == 0
        // what is odd
        //System.out.println(9/2);//4
        //system.out.println(9%2);//1
        int number = 4;
        if (number % 2 == 0) {
            System.out.println("Given number is even");
        } else {
            System.out.println("Given number is Odd");
        }
    }

}
