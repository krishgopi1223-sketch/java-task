import java.util.Scanner;
public class UndoLastWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String str = sc.nextLine();
        int i = str.length() - 1;
        while (i >= 0 && str.charAt(i) == ' ') {
            i--;
        }
        while (i >= 0 && str.charAt(i) != ' ') {
            i--;
        }
        String result = str.substring(0, i);
        System.out.println(result);
    }
}