package controlStatements;

public class NestedIfElsestudy {
    public static void main(String[] args) {
        //if user name is correct -- please enter password
        //if password  is correct -- login success - inbox
        //else password is incorrect -please check your password
        //else username is incorrect -please check your username

        String username = "test123";
        String password = "test@123";
        if (username == "test123") {

            System.out.println("username is correct, please enter pssword");
            if (password == "test@123") {
                System.out.println("password is correct, login success");
            } else {
                System.out.println("password is incorrect, login failed");
            }
        } else {
            System.out.println("username is incorrect");
        }
    }
}