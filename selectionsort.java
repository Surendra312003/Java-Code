public class selectionsort {
    public static void main(String[] args) {
        int arr[] = { 7, 4, 10, 8, 3, 1 };
        for (int i = 0; i < arr.length; i++) {
            int min = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[min]) {
                    min = j;

                }

            }
            if (min != i) {
                int temp = arr[i];
                arr[i] = arr[min];
                arr[min] = temp;
            }
            System.out.print(" "+arr[i]);

        }
        
    }
    
}
