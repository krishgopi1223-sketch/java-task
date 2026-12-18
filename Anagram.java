
import java.util.Scanner;
class Anagram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first sentence: ");
        String s1 = sc.nextLine().toLowerCase().replace(" ", "");
        System.out.print("Enter second sentence: ");
        String s2 = sc.nextLine().toLowerCase().replace(" ", "");
        if (s1.length() == s2.length()) {
            char[] a = s1.toCharArray();
            char[] b = s2.toCharArray();
            java.util.Arrays.sort(a);
            java.util.Arrays.sort(b);
            if (java.util.Arrays.equals(a, b))
                System.out.println("Both sentences are Anagrams");
            else
                System.out.println("Not Anagrams");
        } else {
            System.out.println("Not Anagrams");
        }
        sc.close();
    }
}
