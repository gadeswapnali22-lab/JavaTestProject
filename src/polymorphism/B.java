package polymorphism;

public class B extends A{
    public static void main(String [] args){
        B b = new B();
        A a = new A();
        a.addition();
        b.addition();
    }

    public void addition(){
        int a = 10;
        int b = 20;
        int sum = a + b;
        System.out.println("addition is "+sum);
    }
}
