package interfaceStudy;
import abstractClass.B;
public class Demo extends Finalstudy {
    public static void main(String[] args) {
        Demo demo = new Demo();
        demo.test2();
        demo.test1();
    }


    public void test1() {
        System.out.println("test1 method from demo class");
    }

    public void test2() {
        System.out.println("test2 method from demo class");
    }
}