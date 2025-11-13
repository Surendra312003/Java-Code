import java.util.*;
public class Arrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        // defining Array Syntax
        // type arrayname[]=new type[size];


        int n = sc.nextInt();

        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();

         }
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i]);
        }
        
        // lenear Search or searching
        int key = sc.nextInt();
        for (int i = 0; i < n; i++) {
            if (arr[i] == key) {
                System.out.println("array index is " + i);

            }
        }
    }

    public static List<Integer> asList(Integer[] integers) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'asList'");
    }
}
