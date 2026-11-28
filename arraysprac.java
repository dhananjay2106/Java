import java.util.*;
public class arraysprac{
    public static void maxsum(int arr[]){
        int currsum = 0;
        int maxsum = Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            int start = i;
            for( int j=i; j<arr.length; j++){
                int end = j;
                for(int k=start; k<=end; k++){
                    currsum += arr[k];
                }
                if(currsum > maxsum){
                    maxsum = currsum;
                }
                currsum = 0;
            }
        }
        System.out.println(maxsum);
    }
    public static void main(String args[]){
        int arr[] = {5,4,3,2,1};
        maxsum(arr);
    }
}