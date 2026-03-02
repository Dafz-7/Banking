package Banking;

import java.util.ArrayList;

public class Bank {
    private ArrayList<Customer> customers = new ArrayList<>();
    private String bankName;
    private static int numberOfCustomers;

    public Bank(String bankName) {
        this.bankName = bankName;
    }

    public void addCustomer(String f, String l) {
        customers.add(new Customer(f, l));
        numberOfCustomers++;
    }

    public int getNumberOfCustomers() {
        return numberOfCustomers;
    }

    public Customer getCustomer(int index) {
        return customers.get(index);
    }

    public Customer removeCustomer(int index) {
        return customers.remove(index);
    }

    public String getBankName() {
        return bankName;
    }
}
