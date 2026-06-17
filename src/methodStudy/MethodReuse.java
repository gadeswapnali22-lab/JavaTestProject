package methodStudy;

public class MethodReuse {
    public static void main(String[] args) {
        MethodReuse methodReuse = new MethodReuse();
        methodReuse.addition ();
        methodReuse.addition(11, 45);
        methodReuse.addition(8);


    }

    public void addition() {
        int a = 12;
        int b = 13;
        int sum = a + b;
        System.out.println("Addition is " + sum);

    }

    public void addition(int a, int b) {
        int sum = a + b;
        System.out.println("sum is " + sum);

    }

    public void addition(int a) {

        int sum = 100 + a;
        System.out.println("Sum is " + sum);

    }
}
