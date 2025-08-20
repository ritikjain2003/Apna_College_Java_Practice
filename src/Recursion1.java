public class Recursion1 {
    public static int calculatePower(int x,int n) {
        if (n == 0) {
            return 1;
        }
        if (x == 1) {
            return 0;
        }

//        int xPownm1 = calculatePower(x, n - 1);
//        int xPown = x * xPownm1;
//        return xPown;

        if(n%2==0){
            return calculatePower(x,n/2) * calculatePower(x,n/2);
        }
        else{
            return calculatePower(x,n/2) * calculatePower(x,n/2) * x;
        }
    }

        public static void main(String[] args){
            int x = 2, n = 5;
            int ans  = calculatePower(x,n);
            System.out.println(ans);
        }



//    public static void PrintSum(int i , int n , int sum){
//        if(i==n){
//            sum+= i ;
//            System.out.println(sum);
//            return;
//        }
//        sum += i;
//        PrintSum(i+1, n, sum);
//

//        if(n==6){
//            return;
//
//        }
//        System.out.println(n);
//        PrintNum(n+1);


//    public static int calfactorial(int n){
//        if(n==1 || n==0){
//            return 1;
//        }
//        int fact_nm1 = calfactorial(n-1);
//        int fact_n = n * fact_nm1;
//        return fact_n;
//
//    }
//    public static void main(String[] args){
//        int n = 5;
//        int ans  = calfactorial(n);
//        System.out.println(n);
//
//    }
//public static void printFib(int a, int b , int n){
//        if(n==0){
//            return;
//        }
//        int c = a+b;
//        System.out.println(c);
//        printFib(b,c,n-1);
//
//    }
//    public static void main(String[] args){
//        int a = 0 , b = 1;
//        System.out.println(a);
//        System.out.println(b);
//        int n = 20;
//        printFib(a,b,n-2);
//
//    }
}
