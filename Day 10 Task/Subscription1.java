class Subscription {
    String name;
    int days;
    double rate;
    String planType;
    double amount;
    Subscription(String name) {
        this.name = name;
        this.days = 7;
        this.rate = 100;
        calculateAmount();
    }
    Subscription(String name, int days) {
        this.name = name;
        this.days = days;
        this.rate = 90;
        calculateAmount();
    }
    Subscription(String name, int days, String planType) {
        this.name = name;
        this.days = days;
        this.planType = planType;
        if (planType.equalsIgnoreCase("Basic")) {
            this.rate = 80;
        } 
        else if (planType.equalsIgnoreCase("Premium")) {
            this.rate = 120;
        }
        calculateAmount();
    }
    void calculateAmount() {
        amount = days * rate;
        if (days > 15) {
            amount = amount - (amount * 0.10);
        }
    }
    void display() {
        System.out.println(name + ": " + (int)amount);
    }
}
public class Subscription1 {
    public static void main(String[] args) {
        Subscription s1 = new Subscription("Arun");
        Subscription s2 = new Subscription("Meera", 10);
        Subscription s3 = new Subscription("Ravi", 20, "Premium");
        s1.display();
        s2.display();
        s3.display();
        Subscription highest = s1;
        if (s2.amount > highest.amount) {
            highest = s2;
        }
        if (s3.amount > highest.amount) {
            highest = s3;
        }
        System.out.println("\nHighest Payer: " + highest.name);
    }
}