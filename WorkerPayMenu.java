package sample;

import java.util.Scanner;

// Base class
class Worker {
    String name;
    double rate;

    public Worker(String name, double rate) {
        this.name = name;
        this.rate = rate;
    }

    public double computePay(int hours) {
        return rate * hours;
    }
}

// DailyWorker subclass
class DailyWorker extends Worker {
    int days;

    public DailyWorker(String name, double rate, int days) {
        super(name, rate);
        this.days = days;
    }

    public double computePay(int hoursPerDay) {
        return rate * hoursPerDay * days;
    }
}

// SalariedWorker subclass
class SalariedWorker extends Worker {
    public SalariedWorker(String name, double rate) {
        super(name, rate);
    }

    public double computePay(int ignored) {
        return rate * 40; // Fixed 40-hour week
    }
}

// Main class with menu
public class WorkerPayMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Worker Pay Menu =====");
            System.out.println("1. Daily Worker Pay");
            System.out.println("2. Salaried Worker Pay");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter Name: ");
                    String n = sc.nextLine();

                    System.out.print("Enter Rate per Hour: ");
                    double r = sc.nextDouble();

                    System.out.print("Enter Days Worked: ");
                    int d = sc.nextInt();

                    System.out.print("Enter Hours per Day: ");
                    int h = sc.nextInt();

                    double totalPay = new DailyWorker(n, r, d).computePay(h);
                    System.out.println("Total Pay for " + n + ": ₹" + totalPay);
                }

                case 2 -> {
                    System.out.print("Enter Name: ");
                    String n = sc.nextLine();

                    System.out.print("Enter Rate per Hour: ");
                    double r = sc.nextDouble();

                    double totalPay = new SalariedWorker(n, r).computePay(0);
                    System.out.println("Total Pay for " + n + " (40 hrs fixed): ₹" + totalPay);
                }

                case 3 -> System.out.println("Exiting... Thank you!");

                default -> System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 3);

        sc.close();
    }
}
