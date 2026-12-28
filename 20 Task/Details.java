import java.util.Scanner;

class Employee {
    int id;
    String name;
    double salary;
    double bonus;

    void acceptDetails() {
        Scanner sc = new Scanner(System.in);

        id = sc.nextInt();
        sc.nextLine();

        name = sc.nextLine();
        salary = sc.nextDouble();
        bonus = sc.nextDouble();
    }

    double calculateSalary() {
        return salary + bonus;
    }

    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Basic Salary: " + (int)salary);
        System.out.println("Bonus: " + (int)bonus);
        System.out.println("Total Salary: " +
            (int)calculateSalary());
    }
}

public class Details {
    public static void main(String[] args) {
        Employee e = new Employee();
        e.acceptDetails();
        e.display();
    }
}