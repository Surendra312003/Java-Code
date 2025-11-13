package Recursion;
public class Recursion {
    public static void print(int n) {
        if (n >10) {
            return;
        } 
            System.out.println(n);
            print(n + 1);
            
            // System.out.println(n);
        
    }

    public static void main(String[] args) {
        int n = 1;
        print(n);
    }
    
}
