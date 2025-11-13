public class ArrayFunctions {
    // arrays to the fuction arguments
    // -->  variables may not reflect in main function
    // --> array may reflect by refrence

    public static void update(int arr[], int a) {
        a = 10;
        for (int i = 0; i < arr.length; i++) {
            // arr[i]=arr[i]+1 OR arr[i]+=1;
            arr[i]++;
        }
    }

    public static void main(String[] args) {
        int arr[] = { 48, 77, 64 };
        int nonchangeble = 5;
        update(arr, nonchangeble);
        System.out.println(nonchangeble);
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

    }

}



