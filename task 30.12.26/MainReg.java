import java.util.Scanner;
class Node {
    int registrationId;
    Node next;
    Node(int id) {
        registrationId = id;
        next = null;
    }
}
class Registration {
    Node head = null;
    void insertBeginning(int id) {
        Node newNode = new Node(id);
        newNode.next = head;
        head = newNode;
        System.out.println("Student Registered Successfully");
    }
    void insertEnd(int id) {
        Node newNode = new Node(id);
        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
        System.out.println("Student Registered Successfully");
    }
    void delete(int id) {
        if (head == null) {
            System.out.println("No Registrations Available");
            return;
        }
        if (head.registrationId == id) {
            head = head.next;
            System.out.println("Registration Cancelled Successfully");
            return;
        }
        Node temp = head;
        while (temp.next != null &&
               temp.next.registrationId != id) {
            temp = temp.next;
        }
        if (temp.next == null) {
            System.out.println("Registration ID " + id + " Not Found");
        } else {
            temp.next = temp.next.next;
            System.out.println("Registration Cancelled Successfully");
        }
    }
    void search(int id) {
        Node temp = head;
        while (temp != null) {
            if (temp.registrationId == id) {
                System.out.println("Registration ID " + id + " Found");
                return;
            }
            temp = temp.next;
        }
        System.out.println("Registration ID " + id + " Not Found");
    }
    void display() {
        if (head == null) {
            System.out.println("No Registrations Available");
            return;
        }
        Node temp = head;
        System.out.println("Registered Students:");
        while (temp != null) {
            System.out.print(temp.registrationId + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
}
public class MainReg {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Registration r = new Registration();
        int choice, id;
        while (true) {
            System.out.println("1.Register at Beggining");
            System.out.println("2.Register at End");
            System.out.println("3.Cancel Registration");
            System.out.println("4.Search Registration");
            System.out.println("5.Display Registrations");
            System.out.println("6.Exit");
            System.out.print("7.Enter Choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter Registration ID: ");
                    id = sc.nextInt();
                    r.insertBeginning(id);
                    break;
                case 2:
                    System.out.print("Enter Registration ID: ");
                    id = sc.nextInt();
                    r.insertEnd(id);
                    break;
                case 3:
                    System.out.print("Enter Registration ID: ");
                    id = sc.nextInt();
                    r.delete(id);
                    break;
                case 4:
                    r.display();
                    break;
                case 5:
                    System.out.println("Thank You");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
