import java.util.*;
public class Javabasics {
  static int arr[] = {1, 2, 3, 4, 5};
  static int key = 2;
  public static void main(String[] args) {
   for (int i=0 ; i<arr.length ; i++){
    if( arr[i] == key){
      System.out.println("key found at " + i);
      break;
    }
    else{
      System.out.println("key not found");
    }
   }
  }
}
