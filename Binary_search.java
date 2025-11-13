import java.util.*;
public class Binary_search
{
    public static int Binarysearch(int arr[],int data,int n){
        int l=0;
        int r=n-1;
        while(l<=r){
            int mid=(l+r)/2;
            if(data==arr[mid]){
                return mid;
            }
            else if(data<arr[mid]){
                r=mid-1;
            }else{
                l=mid+1;
            }
           
        }
         return -1;
    }
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    int arr[]={40,50,60,70,80};
	    
	    int data=sc.nextInt();
	    int n=arr.length;
	    int result=Binarysearch(arr,data,n);
	    if (result != -1) {
            System.out.println("Data found at index: " + result);
        } else {
            System.out.println("Data not found");
        }
	}
}