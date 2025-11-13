public class secondlarge {
    public static void main(String[] args) {
        int arr[]={80,90,100,10,20,30,40,50};
	    int n=arr.length;
	    int max=0;
	    int sec=-1;
	    for(int i=0;i<n;i++){
	        if(arr[i]>max){
	            max=arr[i];
	        }
	    }
	    for(int i=0;i<n;i++){
	        if(arr[i]>sec && arr[i]!=max){
	            sec=arr[i];
	        }
	    }
        System.out.println(sec);
    }

}
    
