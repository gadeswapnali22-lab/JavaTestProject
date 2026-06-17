package constructorStudy;

public class B {
    int a ; // variale declration
    int b ; // vriable declaration
    public B() {

        //userdefined cnstructor

        a = 10;
        b = 10;
        System.out.println("value of is " + a);
        System.out.println("value od b is " + b);
    }
    public B (int x, int y){
        a = x;
        b = y;
        System.out.println("value of a is "+a);
        System.out.println("value of b is "+b);

    }

    public static void main(String[] args){
        B b = new B();
        b.add();
        B b1= new B (8,2);
        b1.add();
        B b3 = new B (400, 99);
                b3.add();



    }
   public void add(){
        int sum = a + b;
                System.out.println("sum is "+sum);

}
}
