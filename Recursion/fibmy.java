package Recursion;

public class fibmy {
    public static void fib(int n,int a,int b) {
        if (n >= 10) {
            return;
        }
        int temp = a + b;
        System.out.print(" "+temp);
        a = b;
        b = temp;
        fib(n+1, a, b);
        
    }
    public static void main(String[] args) {
        fib(1, 0, 1);
    }
    
}
