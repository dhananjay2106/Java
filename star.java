public class star {
    public static boolean palindrome(String str) {
        int n = str.length();
        for (int i = 0; i < n / 2; i++) {
            if (str.charAt(i) != str.charAt(n - i - 1)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String args[]) {
        String str = "racecar";
        if (palindrome(str)) {
            System.out.println("palindrome");
        } else {
            System.out.println("not a palindrome");
        }
    }
}