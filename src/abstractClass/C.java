package abstractClass;

public class C extends B {
    public static void main(String[] args) {
        C c = new C();
        c.show1();
        c.show2();
        c.show3();
        c.show4();
        c.show5();
        c.show6();
        c.show7();

    }

    @Override
    public void show3() {
        System.out.println("show3 method implemented in c class");
    }

    @Override
    public void show6() {
        System.out.println("show6 method implemented in c class");
    }

    @Override
    public void show7() {
        System.out.println("show7 method implemented in c class");
    }

    public void show4() {
        System.out.println("show4 method implemented in class c");
    }

    public void show5() {
        System.out.println("show5 method implemented in class c");
    }
}
