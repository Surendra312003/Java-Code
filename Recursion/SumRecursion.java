package Recursion;
public class SumRecursion {
    public static void sum(int n,int s) {
        if (n < 1) {
            System.out.println(s);
            return ;
        }
        sum(n - 1,s+n);


        
    }

    public static void main(String[] args) {
        int n = 10;
        int s = 0;
        sum(n,s);
        
    }
    
}
