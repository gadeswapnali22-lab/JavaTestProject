package interfaceStudy;

public class MyClass implements Myinterface {
 public static void main (String[]args){
     MyClass myClass = new MyClass();
     myClass.test1();
     myClass.test2();

 }

    @Override
    public void test2() {
        System.out.println("interface method implemented in class");
    }

    @Override
    public void test1() {
        System.out.println("interface method implemented in class");
    }

    @Override
    public void test4() {

    }

    public void test3(){
     System.out.println("Own method from myclass");
    }

}
