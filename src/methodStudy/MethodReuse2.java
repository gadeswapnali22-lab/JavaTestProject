package methodStudy;

public class MethodReuse2 {public static void main(String[]args){
    MethodReuse2 methodReuse2 = new MethodReuse2();
    methodReuse2.add();

    methodReuse2.subt(30, 20 );
}

public void add() {
    int a = 12;
    int b = 13;
    int sum = a + b;
    System.out.println("Addition is " + sum);
}

public void subt(int s, int w){
    int sub = s- w;
    System.out.println("Subtraction is "+sub);

}
}
