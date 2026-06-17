package loopStudy;

public class WhileLoop {
    public static void main(String[] args) {
        // I want to print velocity msg 5 times
        String test= "Velocity";
        //intilization=1 condition<=5 updation ++
        int a = 1; //inttilization
        while(a<=5)// condition//1,2,3
        {
            //body
            System.out.println(test);
            //updation
            a++; //2,3,4,5
        }

        System.out.println("======================================");
        //I want oprint table of 3
        int b = 3; // intilization
        while(b<=30)// condition
        {
            System.out.println(b);
            b=b+3;

        }
        System.out.println("======================================");
        //Iwant to print table of 3in reverse order
        int y = 30;
        while (y>=3){
            System.out.println(y);
            y = y-3;
        }

    }
}
