package controlStatements;

public class SwitchStatement3 {
    public static void main(String[] args) {
        char div = 'B';
        switch (div) {
            case 'A': System.out.println("English medium");
            break;
            case 'B': System.out.println("Semi English");
                break;
            case 'c': System.out.println("Marathi Medium");
                break;
          default: System.out.println("Enter Div in between A to C");
                break;



        }
    }
}
