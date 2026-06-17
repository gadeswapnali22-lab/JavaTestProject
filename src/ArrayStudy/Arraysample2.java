package ArrayStudy;

import org.w3c.dom.ls.LSOutput;

import java.util.Arrays;

public class Arraysample2 {
    public static void main(String[] args){
        int rollnumber[] = {2, 6, 21, 34, 8, 9, 3, 7, 65};
        //System.out.println(rollnumber[3]);
        System.out.println("===================================");
        for (int i= 0; i<=rollnumber.length-1; i++){
            System.out.println(rollnumber[i]);
        }
        System.out.println("===================================");
Arrays.sort(rollnumber);
        for (int i= 0; i<=rollnumber.length-1; i++){
            System.out.println(rollnumber[i]);
        }
        System.out.println("===================================");
        for(int i  = rollnumber.length-1; i>=0; i--){
            System.out.println(rollnumber[i]);
        }
        System.out.println("===============================");
        String names[] ={"Sachin", "Sourabh", "Rahul","Yuvraj"};
        char classRooms[]={'a','b','c','d','e'};
        int test[] = {2, 6, 21, 34, 8, 9, 3, 7, 65};
        System.out.println("=============================");
    }
}




