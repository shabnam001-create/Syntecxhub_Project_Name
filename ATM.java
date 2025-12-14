
// ATM SYSTEM
import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        
        // Account details (one account for simplicity)
        String accountNum = "123456";  // Account number
        String pinCode = "1234";       // PIN code
        double balance = 5000.00;      // Starting balance
        boolean isLoggedIn = false;    // Login status
        
        System.out.println("=== ATM MACHINE ===");
        
        // Main program loop
        while (true) {
            
            // LOGIN SCREEN
            if (!isLoggedIn) {
                System.out.println("\n--- LOGIN ---");
                System.out.print("Account Number: ");
                String inputAcc = s.nextLine();
                System.out.print("PIN: ");
                String inputPin = s.nextLine();
                
                // Check login
                if (inputAcc.equals(accountNum) && inputPin.equals(pinCode)) {
                    isLoggedIn = true;
                    System.out.println("Login OK!");
                } else {
                    System.out.println("Wrong account or PIN!");
                }
            }
            
            // MAIN MENU (only if logged in)
            else {
                System.out.println("\n--- MENU ---");
                System.out.println("1. See Balance");
                System.out.println("2. Put Money In");
                System.out.println("3. Take Money Out");
                System.out.println("4. Change PIN");
                System.out.println("5. Logout");
                System.out.println("6. Exit");
                System.out.print("Choose (1-6): ");
                
                String choice = s.nextLine();
                
                // 1. CHECK BALANCE
                if (choice.equals("1")) {
                    System.out.println("Balance: $" + balance);
                }
                
                // 2. DEPOSIT MONEY
                else if (choice.equals("2")) {
                    System.out.print("How much to put in: $");
                    String amountStr = s.nextLine();
                    try {
                        double amount = Double.parseDouble(amountStr);
                        if (amount > 0) {
                            balance += amount;
                            System.out.println("Done! New balance: $" + balance);
                        } else {
                            System.out.println("Amount must be > 0");
                        }
                    } catch (Exception e) {
                        System.out.println("Enter valid number!");
                    }
                }
                
                // 3. WITHDRAW MONEY
                else if (choice.equals("3")) {
                    System.out.print("How much to take out: $");
                    String amountStr = s.nextLine();
                    try {
                        double amount = Double.parseDouble(amountStr);
                        if (amount <= 0) {
                            System.out.println("Amount must be > 0");
                        } else if (amount > balance) {
                            System.out.println("Not enough money!");
                        } else {
                            balance -= amount;
                            System.out.println("Take your cash! New balance: $" + balance);
                        }
                    } catch (Exception e) {
                        System.out.println("Enter valid number!");
                    }
                }
                
                // 4. CHANGE PIN
                else if (choice.equals("4")) {
                    System.out.print("Current PIN: ");
                    String current = s.nextLine();
                    if (current.equals(pinCode)) {
                        System.out.print("New PIN (4 numbers): ");
                        String newPin = s.nextLine();
                        if (newPin.length() == 4) {
                            pinCode = newPin;
                            System.out.println("PIN changed!");
                        } else {
                            System.out.println("PIN must be 4 numbers");
                        }
                    } else {
                        System.out.println("Wrong current PIN!");
                    }
                }
                
                // 5. LOGOUT
                else if (choice.equals("5")) {
                    isLoggedIn = false;
                    System.out.println("Logged out!");
                }
                
                // 6. EXIT PROGRAM
                else if (choice.equals("6")) {
                    System.out.println("Goodbye!");
                    break;  // Exit loop
                }
                
                // INVALID CHOICE
                else {
                    System.out.println("Pick 1-6 only!");
                }
            }
        }
        
        s.close();
    }
}