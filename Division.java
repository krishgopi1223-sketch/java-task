import java.util.Scanner;
public class Division {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.print("Enter a number: ");
int num = sc.nextInt();
System.out.print("Enter divisor (5 or 7): ");
int divisor = sc.nextInt();
if (divisor == 5 || divisor == 7) {
System.out.println("Result = " + (num / divisor));
} else {
System.out.println("Please enter only 5 or 7");
}
sc.close();
}
}
