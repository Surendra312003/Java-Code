
package Recursion;
import java.util.*;


public class fib {
    public static int Fib(int n) {
        if (n <= 1) {
            return n;
        }
        int l = Fib(n - 1);
        int s = Fib(n - 2);
        return l+s;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
       System.out.println(Fib(n)); 

        
    }
    
}
