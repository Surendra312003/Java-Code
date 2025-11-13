package Recursion;

public class arrReverseRec {
    public static void reverse(int arr[], int i, int n) {
        // with single pointer
        if (i >= n / 2) {
            return;
        }
        int temp = arr[i];
        arr[i] = arr[n - 1 - i];
        arr[n - 1 - i] = temp;
        reverse(arr, i + 1, n );

    }

    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5 };
        int n = arr.length;
        reverse(arr, 0, n);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(" "+arr[i]);
        }
        
    }
    
}
