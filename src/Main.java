//import java.util.*;
//public class Main {
//    public static void main(String[] args){
//    Scanner sc = new Scanner(System.in);
//    int n = sc.nextInt();
//    if((n%2)!=0){
//        System.out.println("Weird");
//    }
//
//    else if(n%2==0){
//        if ((n >= 2 && n <= 5) || (n > 20)) {
//            System.out.println("Not Weird");
//        } else {
//            System.out.println("Weird");
//        }
//    }
//}
//}
import java.util.Scanner;

public class Main {

    public static void main(String []argh)
    {



        Scanner sc = new Scanner(System.in);
        int t=sc.nextInt();

        for(int i=0;i<t;i++)
        {

            try
            {
                long x=sc.nextLong();
                System.out.println(x+" can be fitted in:");
                if(x>=-128 && x<=127)System.out.println("* byte");
                    //Complete the code
                else if(x>=-32768 && x<=32767){
                    System.out.println("*byte\n* short");
                } else if(x>=-2147483648 && x<= 2147483647){
                    System.out.println("* byte\n* short\n* int");
                }else if(x>=-92233720368547L && x<=9223372036854775807L){
                    System.out.println("* byte\n* short\n* int\n* long");
                }
            }
            catch(Exception e)
            {
                System.out.println(sc.next()+" can't be fitted anywhere.");
            }

        }
    }
}