package methodStudy;

public class StaticMethod {
    public static void main(String[] args) {
        //to call static method from class //call by methodname();

        test1();
        test2();
        test3();
//to call static method from another class - use classname.methodname();

        StaticMethod2.a();
        StaticMethod2.b();
        StaticMethod2.c();

    }


    public static void test1() {
        System.out.println("Hi all this is static test1 method");
    }

    public static void test2() {
        System.out.println("Hi all this is static test2 method");
    }

    public static void test3() {
        System.out.println("Hi all this is static test3 method");
    }
}
