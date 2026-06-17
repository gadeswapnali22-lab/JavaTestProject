package controlStatements;

public class ElseIfstudy {

    public static void main(String[] args) {
        //if marks greater than or equals to 66 then dist
        //if marks greater than or equals to 60 then first class
        //if marks greater than or equals to 40 you are in pass class
        //else you are fail
        int marks = 1;
        if (marks >= 66) {
            System.out.println("you are in distinction");
        } else if (marks >= 60) {
            System.out.println("you are in first class");
        } else if (marks >= 40) {
            System.out.println("you are in pass");

        } else {
            System.out.println("you are in fail");

            System.out.println("=========================================");

        }
        //if signal is red then stop
        //if signal is yellow then stop
        //if signal is green then stop
        //else provide valid signal colour
        String signal = "Black";
        if (signal == "red") {
            System.out.println("Stop");
        } else if (signal == "yellow") {
            System.out.println("Wait");
        } else if (signal == "green") {
            System.out.println("Go");

        } else {
            System.out.println("provide valid signal colour");
        }

    }
}
