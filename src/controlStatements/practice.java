package controlStatements;

public class practice {
   public static void main(String[]args){
    String username = "swapnali123";
    String password = "12345";

if (username == "swapnali123")

    {

        System.out.println("Username is correct enter password");

        if (password == "12345") {
            System.out.println("Username and password are correct login succes");
        } else {
            System.out.println("password is incorrect,check again");
        }
    }
else{
        System.out.println("Username and password are incorrect login success");
    }
    }
}
