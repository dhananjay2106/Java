import java.util.*;
public class java {
    public static int print(int x ,int n){
        if(n == 0){
            return 1;
        }
        print(x, n-1);
        double result = x * Math.pow(x,n-1);
        return (int) result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int n = sc.nextInt();
        System.out.println(print(x,n));
    }
}
