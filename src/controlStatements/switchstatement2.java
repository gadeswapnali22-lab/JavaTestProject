package controlStatements;

public class switchstatement2 {
    public static void main(String[] args) {
        String season = "Summer";

        switch (season) {
            case "Summer":
                System.out.println("turn on AC");
                break;

            case "Winter":
                System.out.println("turn on Heater");
                break;

            case "Rainy":
                System.out.println("turn on umbrella");
                break;
            default: System.out.println("pleas eenter valid season name");
                break;



        }


    }
}
