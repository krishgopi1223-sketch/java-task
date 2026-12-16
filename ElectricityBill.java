import java.util.Scanner;
public class 

                                          ElectricityBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int start;
        int end;
        int units;
        int Sum = 0;
        int temp;
        System.out.print("Enter starting reading: ");
        start = sc.nextInt();
        System.out.print("Enter ending reading: ");
        end = sc.nextInt();
        units = end - start;
        System.out.println("Starting Reading: " + start);
        System.out.println("Ending Reading: " + end);
        System.out.println("Electricity Units: " + units);
        temp = units;
        while (temp > 0) {
            Sum = Sum + temp % 10;
            temp = temp / 10;
        }                                                                                                                                                                                                                       
        System.out.println("Sum of digits: " + Sum);                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     
        sc.close();
    }
}