package Banking;

import java.util.Scanner;

// Notes: This still has some bugs, but i don't want to sleep late at night so I tried my best for only a 1-day deadline. Thank you.

public class Driver {
    public static void main(String args[]) {

        Scanner scnr = new Scanner(System.in);
        Bank bank = new Bank("Rofi Banking");

        boolean repeat = true;
        int option;

        while (repeat) {
            System.out.println("------------Welcome to " + bank.getBankName() + "\'s Banking System------------");
            System.out.println("Who are you?:");
            System.out.println("1. Bank Admin");
            System.out.println("2. Bank Customer");
            System.out.println("3. Exit");
            System.out.print("for Admin --type 1--, for Customer --type 2--, or for exit --type 3--: ");

            option = scnr.nextInt();
            scnr.nextLine();

            switch (option) {

                case 1:
                    System.out.println("------Welcome Admin------");
                    System.out.println("1. Add Customer");
                    System.out.println("2. Search Customer");
                    System.out.println("3. Delete a Customer");
                    System.out.println("4. Display Customers");
                    System.out.println("5. Create an Account for a Customer");
                    System.out.print("Select Option: ");

                    int adminOption = scnr.nextInt();
                    scnr.nextLine();

                    switch (adminOption) {

                        case 1: // ADD CUSTOMER
                            while (true) {
                                System.out.print("Enter the first name: ");
                                String fname = scnr.nextLine();

                                System.out.print("Enter the last name: ");
                                String lname = scnr.nextLine();

                                bank.addCustomer(fname, lname);
                                System.out.println("New customer added.");
                                System.out.println("Exit to menu or continue adding? (type: exit/cont)");
                                String choice = scnr.nextLine();

                                if (!choice.equals("cont"))
                                    break;
                            }
                            break;

                        case 2: // SEARCH CUSTOMER
                            while (true) {
                                System.out.print("Enter the FIRST NAME the customer you are searching for: ");
                                String customerFirstName = scnr.nextLine();

                                boolean found = false;

                                for (int i = 0; i < bank.getNumberOfCustomers(); i++) {
                                    if (bank.getCustomer(i).getFirstName().equalsIgnoreCase(customerFirstName)) {

                                        System.out.println("Customer first name and last name: " +
                                                bank.getCustomer(i).getFirstName() + " " +
                                                bank.getCustomer(i).getLastName());

                                        if (bank.getCustomer(i).getAccount() != null)
                                            System.out.println("Current Balance: " + bank.getCustomer(i).getAccount().getBalance());
                                        else
                                            System.out.println("Customer has no account yet.");

                                        found = true;
                                        break;
                                    }
                                }

                                if (!found)
                                    System.out.println("None matched.");

                                System.out.println("Search completed.");
                                System.out.println("Exit to menu or still searching? (type: exit/cont)");
                                String choice1 = scnr.nextLine();

                                if (!choice1.equals("cont"))
                                    break;
                            }
                            break;

                        case 3: // DELETE CUSTOMER
                            while (true) {
                                System.out.print("Enter the FIRST NAME of the customer you want to remove from system: ");
                                String customerFirstName1 = scnr.nextLine();

                                boolean found = false;

                                for (int i = 0; i < bank.getNumberOfCustomers(); i++) {
                                    if (bank.getCustomer(i).getFirstName().equalsIgnoreCase(customerFirstName1)) {

                                        System.out.println("Customer first name and last name: " +
                                                bank.getCustomer(i).getFirstName() + " " +
                                                bank.getCustomer(i).getLastName());

                                        bank.removeCustomer(i);
                                        System.out.println("Customer successfully removed.");
                                        found = true;
                                        break;
                                    }
                                }

                                if (!found)
                                    System.out.println("None matched.");

                                System.out.println("Exit to menu or still searching? (type: exit/cont)");
                                String choice2 = scnr.nextLine();

                                if (!choice2.equals("cont"))
                                    break;
                            }
                            break;

                        case 4: // DISPLAY CUSTOMERS
                            while (true) {

                                if (bank.getNumberOfCustomers() == 0) {
                                    System.out.println("No customers exist yet.");
                                    break;
                                }

                                System.out.println("This is the list of currently available customers in the bank: ");
                                for (int i = 0; i < bank.getNumberOfCustomers(); i++) {
                                    System.out.println("Customer first name and last name: " +
                                            bank.getCustomer(i).getFirstName() + " " +
                                            bank.getCustomer(i).getLastName());

                                    if (bank.getCustomer(i).getAccount() != null)
                                        System.out.println("Customer balance: " + bank.getCustomer(i).getAccount().getBalance());
                                    else
                                        System.out.println("Customer has no account yet.");
                                }

                                System.out.println("Display completed.");
                                System.out.println("Exit to menu or want to display customer list again? (type: exit/cont");
                                String choice3 = scnr.nextLine();

                                if (!choice3.equals("cont"))
                                    break;
                            }
                            break;

                        case 5: // CREATE ACCOUNT
                            while (true) {
                                System.out.print("Enter the FIRST NAME of the customer you want to create an account for: ");
                                String createCustomerAccountName = scnr.nextLine();

                                boolean found = false;

                                for (int i = 0; i < bank.getNumberOfCustomers(); i++) {
                                    if (bank.getCustomer(i).getFirstName().equalsIgnoreCase(createCustomerAccountName)) {

                                        if (bank.getCustomer(i).getAccount() != null) {
                                            System.out.println("Customer already has an account.");
                                        } else {
                                            bank.getCustomer(i).setAccount(new Account(0));
                                            System.out.println("Created an account for " +
                                                    bank.getCustomer(i).getFirstName() +
                                                    " with initial balance: 0.");
                                        }

                                        found = true;
                                        break;
                                    }
                                }

                                if (!found)
                                    System.out.println("None matched.");

                                System.out.println("Account creation successful.");
                                System.out.println("Exit to menu or want to create account for other customers? (type: exit/cont");
                                String choice4 = scnr.nextLine();

                                if (!choice4.equals("cont"))
                                    break;
                            }
                            break;
                    }
                    break;

                case 2: // CUSTOMER

                    if (bank.getNumberOfCustomers() == 0) {
                        System.out.println("No customer exist in this bank yet, ask the admin to add yourself.");
                        break;
                    }

                    System.out.println("------Welcome Customer------");
                    System.out.print("Enter your FIRST name: ");
                    String userFirstName = scnr.nextLine();

                    int customerIndex = -1;
                    for (int i = 0; i < bank.getNumberOfCustomers(); i++) {
                        if (userFirstName.equalsIgnoreCase(bank.getCustomer(i).getFirstName())) {
                            customerIndex = i;
                            break;
                        }
                    }

                    if (customerIndex == -1) {
                        System.out.println("Account not created yet, please create an account by asking the admin.");
                        break;
                    }

                    int i = customerIndex;

                    if (bank.getCustomer(i).getAccount() == null) {
                        System.out.println("Please ask the admin to create an account first.");
                        break;
                    }

                    System.out.println("Account for this customer is already created.");
                    System.out.println("Please proceed to selecting the options.");
                    System.out.println("1. See Balance");
                    System.out.println("2. Deposit");
                    System.out.println("3. Withdraw");
                    System.out.println("4. Transfer (to a different account)");
                    System.out.println("Select Option: ");

                    int customerOption = scnr.nextInt();
                    scnr.nextLine();

                    switch (customerOption) {

                        case 1:
                            System.out.println("Current balance: " + bank.getCustomer(i).getAccount().getBalance());
                            break;

                        case 2:
                            System.out.print("Enter amount of deposit: ");
                            double depositAmount = scnr.nextDouble();
                            scnr.nextLine();

                            if (depositAmount <= 0) {
                                System.out.println("Invalid deposit amount.");
                                break;
                            }

                            bank.getCustomer(i).getAccount().deposit(depositAmount);
                            System.out.println("Updated balance: " + bank.getCustomer(i).getAccount().getBalance());
                            break;

                        case 3:
                            System.out.print("Enter amount of withdraw: ");
                            double withdrawAmount = scnr.nextDouble();
                            scnr.nextLine();

                            if (withdrawAmount <= 0) {
                                System.out.println("Invalid withdraw amount.");
                                break;
                            }

                            if (!bank.getCustomer(i).getAccount().withdraw(withdrawAmount)) {
                                System.out.println("Insufficient amount of money in your account.");
                                System.out.println("Current balance you have: " + bank.getCustomer(i).getAccount().getBalance());
                            } else {
                                System.out.println("Updated balance: " + bank.getCustomer(i).getAccount().getBalance());
                            }
                            break;

                        default:
                            System.out.println("Please enter appropriate value.");
                    }
                    break;

                case 3:
                    System.out.println("Thank you for choosing " + bank.getBankName() + "!");
                    System.out.println("See you later.");
                    repeat = false;
                    scnr.close();
                    break;

                default:
                    System.out.println("Please enter appropriate value.");
            }
        }
    }
}