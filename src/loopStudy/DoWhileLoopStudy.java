package loopStudy;

public class DoWhileLoopStudy {

    public static void main (String[] args){
        // I want to print velociy 3 times

        int i = 100;
        do {
            System.out.println("velocity");
            i++;
        }
        while (i <= 102);

System.out.println("================================");
// I want  to print table of 6
        int m = 6;
                do {
                    System.out.println(m);
                    m = m+6;
                }
               while (m<=60);
        System.out.println("================================");
        //I want o prin table of6 in reverse order
         int n = 60;
         do{
             System.out.println(n);
             n = n -6;
         }
         while(n>=6);


    }
}
