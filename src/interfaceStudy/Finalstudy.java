package interfaceStudy;

public class Finalstudy {
    public static void main (String[] args){
        int a = 10;
        System.out.println(a);
        a = a + 1;
        System.out.println(a);

        final int b = 9;
        System.out.println(b);
    }

    public void test1() {
        System.out.println("test1 method from final study class");
    }
    final void tes2(){
        System.out.println("test2 method from final study class");
    }
    private void test3(){
        System.out.println("test3 method from final study class");
    }
}
