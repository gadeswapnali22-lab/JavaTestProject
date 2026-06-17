package methodStudy;

public class MathOperation {
    public static void main(String[] args) {
        MathOperation mathOperation = new MathOperation();
        mathOperation.addition();
        sub();
        B.div();
        B b = new B();
        b.mul();


    }

    public void addition() {
        int a;
        a = 10;
        int b = 10;
        int sum = a + b;
        System.out.println("sum is " + sum);
    }

    public static void sub()

    {
        int x;
        x = 10;
        int y = 9;
        int sub = x - y;
        System.out.println("sub is " + sub);


    }
}
