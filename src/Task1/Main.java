package Task1;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Customer> customers = new ArrayList<>();
        Customer littleJohn = new Customer("Little", "John", "LittleJohnBuilds");
        Customer bob = new Customer("Bob", "The Builder", "HandymanNumber1");
        Customer handyManny = new Customer("Manny", "Handyman", "HandyManny");

        customers.add(littleJohn);
        customers.add(bob);
        customers.add(handyManny);


        printCustomers(customers);

    }

    public static void printCustomers(ArrayList customers) {
        for(Object customer : customers) {
            System.out.println(customer.toString());
        }
    }
}
