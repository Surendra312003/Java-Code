package Recursion;

public class stringRev {
   
    public static void reverse(char arr[],int n,int i){
        if(i>=n/2){
            return ;
        }
        
        char temp=arr[i];
        arr[i]=arr[n-i-1];
        arr[n-i-1]=temp;
        reverse(arr,n,i+1);
        
        
    }
	public static void main(String[] args) {
	    String str="madam";
	    char arr[]=str.toCharArray();
	    int n=str.length();
	    reverse(arr,n,0);
	    for(int i=0;i<n;i++){
	        System.out.print(" "+arr[i]);
	    }
	    
	}
}
    

