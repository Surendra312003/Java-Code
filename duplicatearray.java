public class duplicatearray {
    // Function to remove duplicates from sorted array
    public static int removeDuplicates(int arr[]) {
        if (arr.length == 0) return 0;

        int j = 0; // pointer for unique elements

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != arr[j]) {
                j++;
                arr[j] = arr[i];
            }
        }
        return j + 1; // new length of array without duplicates
    }

    public static void main(String[] args) {
        int arr[] = { 1, 1, 2, 2, 2, 3, 3 };

        int n = removeDuplicates(arr);

        System.out.print("Array without duplicates: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
