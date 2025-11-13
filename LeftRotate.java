import java.util.*; 

public class LeftRotate {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        int arr[] = { 1, 2, 3, 4, 5 };
        int n = arr.length;
        int r = sc.nextInt();
        for (int j = 0; j < r; j++) {
            int left = arr[0];
            for (int i = 1; i < n; i++) {
                arr[i - 1] = arr[i];
            }
            arr[n - 1] = left;
        }
        for (int i = 0; i < n; i++) {
            System.out.print(" " + arr[i]);
        }
    }

}

// tc=O(n) ,sc=O(1);
