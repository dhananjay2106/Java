public class fact{
    public static boolean sorted(int arr[]){
        for(int i=0; i<arr.length; i++){
            if(arr[i]>arr[i+1]){
                return false;
            }
        }
        return true;
    }
}
public static void main (String args[]){
        int arr[] = {10,9,8,7,6,5,4,3,2,1} ;
       if(sorted(arr)==true){
           System.out.println("Array is sorted");
       }
       else{
           System.out.println("Array is not sorted");
       }
    }
