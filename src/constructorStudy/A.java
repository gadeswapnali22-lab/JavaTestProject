package constructorStudy;

public class A {
    public static void main(String[]args){
        A a = new A(12);
        A a1 = new A();


    }
    //{
    //default constructor
    //}
    //consructor is a special method // constructor name - same as class name
    //construcor does not have return vaule(void)
    public A() {
        //user defined onstructor (Zero parameter)
        //constructor will be called automatically when wecreate object of a class
        System.out.println("called user defined constructor - Zero paramter");

    }
    public A(int a) {
        System.out.println("called user defined constructor with single parameter");
    }


}

