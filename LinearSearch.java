// import java.util.*;
// public class LinearSearch {
//     public static void linearsearch(int arr[], int key) {
//         int Key = key;
//         for (int i = 0; i < arr.length; i++) {
//             if (arr[i] == Key) {
//                 System.out.println("key found at index is:" + i);
//             }
//         }
        
//     }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int arr[] = { 10, 20, 30, 40, 50, 60 };
//         int n = sc.nextInt();
//         linearsearch(arr, n);    
//     }
    
// }



//    Largest element in array

public class LinearSearch
{
	public static void main(String[] args) {
	    int arr[]={40,50,30,10,70};
	    int max=arr[0];
	    for(int i=1;i<arr.length;i++){
	        if(arr[i]>max){
	           max=arr[i];
	        }
	    }
		System.out.println(max);
	}
}