import java.util.Scanner;

class Bank {
    private static int nextAccountNumber = 1001;
    private String name;
    private String address;
    private int accountNumber;
    private double balance;

    // Constructor to initialize depositor data
    public Bank(String name, String address, double balance) {
        this.name = name;
        this.address = address;
        this.balance = balance;
        this.accountNumber = nextAccountNumber++;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void displayInfo() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Name          : " + name);
        System.out.println("Address       : " + address);
        System.out.println("Balance       : " + balance);
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Amount deposited successfully.");
        } else {
            System.out.println("Invalid amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Amount withdrawn successfully.");
        } else {
            System.out.println("Invalid or insufficient balance.");
        }
    }

    public void changeAddress(String newAddress) {
        this.address = newAddress;
        System.out.println("Address updated successfully.");
    }
}

public class BankApplication {
    public static void main(String[] args) {
        System.out.println("NAME: ANVESHA");
        System.out.println("COURSE: B.TECH(CSE)");
        System.out.println("SEMESTER: 04");
        System.out.println("ROLL NUMBER: 14");
        System.out.println("UNIVERSITY ROLL NUMBER: 2394023");
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of depositors: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // consume newline

        Bank[] accounts = new Bank[n];

        // 1. Enter details for each depositor
        for (int i = 0; i < n; i++) {
            System.out.println("Enter details for depositor " + (i + 1));
            System.out.print("Name    : ");
            String name = scanner.nextLine();
            System.out.print("Address : ");
            String address = scanner.nextLine();
            System.out.print("Balance : ");
            double balance = scanner.nextDouble();
            scanner.nextLine(); // consume newline
            accounts[i] = new Bank(name, address, balance);
        }

        boolean exit = false;

        while (!exit) {
            System.out.println("\n--- BANK MENU ---");
            System.out.println("1. Display info of a depositor");
            System.out.println("2. Deposit amount");
            System.out.println("3. Withdraw amount");
            System.out.println("4. Change address");
            System.out.println("5. Display all accounts");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter account number: ");
                    int acc = scanner.nextInt();
                    scanner.nextLine();
                    Bank accObj = findAccount(accounts, acc);
                    if (accObj != null) {
                        accObj.displayInfo();
                    } else {
                        System.out.println("Account not found.");
                    }
                }
                case 2 -> {
                    System.out.print("Enter account number: ");
                    int acc = scanner.nextInt();
                    System.out.print("Enter amount to deposit: ");
                    double amt = scanner.nextDouble();
                    scanner.nextLine();
                    Bank accObj = findAccount(accounts, acc);
                    if (accObj != null) {
                        accObj.deposit(amt);
                        accObj.displayInfo();
                    } else {
                        System.out.println("Account not found.");
                    }
                }
                case 3 -> {
                    System.out.print("Enter account number: ");
                    int acc = scanner.nextInt();
                    System.out.print("Enter amount to withdraw: ");
                    double amt = scanner.nextDouble();
                    scanner.nextLine();
                    Bank accObj = findAccount(accounts, acc);
                    if (accObj != null) {
                        accObj.withdraw(amt);
                        accObj.displayInfo();
                    } else {
                        System.out.println("Account not found.");
                    }
                }
                case 4 -> {
                    System.out.print("Enter account number: ");
                    int acc = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter new address: ");
                    String newAddress = scanner.nextLine();
                    Bank accObj = findAccount(accounts, acc);
                    if (accObj != null) {
                        accObj.changeAddress(newAddress);
                        accObj.displayInfo();
                    } else {
                        System.out.println("Account not found.");
                    }
                }
                case 5 -> {
                    for (Bank b : accounts) {
                        b.displayInfo();
                    }
                }
                case 6 -> exit = true;
                default -> System.out.println("Invalid choice. Try again.");
            }
        }

        scanner.close();
    }

    // Helper method to find account by account number
    private static Bank findAccount(Bank[] accounts, int accNumber) {
        for (Bank b : accounts) {
            if (b.getAccountNumber() == accNumber) {
                return b;
            }
        }
        return null;
    }
}
