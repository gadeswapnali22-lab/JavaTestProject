package methodStudy;

public class H {
    public static void main(String[] args) {
// to create object from same class
        //classname.object name = new object name
        H a = new H();
        a.test1();
        a.test2();
//non  staticmethodfrom another class
        NonStaticMethod nonStaticMethod = new NonStaticMethod();
        nonStaticMethod.test3();




    }

    public void test1() {//Non static method
        System.out.println("non static method test1 from class A");
    }

        public void test2() {
            System.out.println("Non static method test2 from class A");
        }


}
