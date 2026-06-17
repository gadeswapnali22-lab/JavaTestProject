package accessSpecifier;

import java.security.PrivateKey;

public class A {

    // Private
    //Default
    //protected
    //public
    private int l = 10;
    int m = 20;
    protected int n = 30;
    public int o = 40;

    public static void main(String[] args) {


        A a = new A();
        a.test1();
        a.test2();
        a.test3();
        a.test4();

    }

    private void test1() {
        System.out.println("A is the private method of test 1");
    }

    void test2() {
        System.out.println("A is the default method of test 2");
    }

    protected void test3() {
        System.out.println("A is the protected method of test 3");
    }

    public void test4() {
        System.out.println("A is the public method of test 4");
    }

}
