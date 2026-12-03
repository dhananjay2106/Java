import java.util.*;
public class arraylistss{
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<Integer>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        
        int max = Collections.max(list);
        System.out.println("The maximum value in the ArrayList is: " + max);
    }
}