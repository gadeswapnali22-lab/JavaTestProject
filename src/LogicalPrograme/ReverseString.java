package LogicalPrograme;

public class ReverseString {
    public static void main(String[] args) {
        String s ="pune";
        String rev = "";
        //inti = maxindex ------>s.lenght()-1 update -1 condition >=0
        for (int i = s.length()-1; i>= 0; i--)
        {
            char t = s.charAt(i);//e,n,u,P
            rev = rev + t;//     e =""+e
            //en=e+n
            //enu=en+u
            //enuP=enu+P

        }

       System.out.println(rev);
System.out.println("===================================");

String S2 = "Swapnali";
String reverse = "";

        for (int i = S2.length()-1; i>=0; i--)
        {
            char M = S2.charAt(i);
                    reverse = reverse + M;

        }
        System.out.println(reverse);


}
}
