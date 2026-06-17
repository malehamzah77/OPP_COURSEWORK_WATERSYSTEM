import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Customer> customers = new ArrayList<>();
        
        System.out.println("=== NWSC WATER BILLING ===");
        
        System.out.print("Enter number of customers: ");
        int count = input.nextInt();
        
        for (int i = 1; i <= count; i++) {
            System.out.println("\nCustomer " + i);
            System.out.print("Enter consumption (m3): ");
            double consumption = input.nextDouble();
            
            Customer c = new Customer(consumption);
            customers.add(c);
            
            System.out.println("Band: " + c.getBand());
            System.out.println("Total Bill: UGX " + c.getTotalBill());
        }
        
        System.out.println("\n=== BILLING SUMMARY ===");
        int lifeline = 0, low = 0, high = 0, commercial = 0, industrial = 0, institutional = 0;
        double totalRevenue = 0;
        
        for (Customer c : customers) {
            totalRevenue += c.getTotalBill();
            switch(c.getBand()) {
                case "LIFELINE": lifeline++; break;
                case "DOMESTIC LOW": low++; break;
                case "DOMESTIC HIGH": high++; break;
                case "COMMERCIAL": commercial++; break;
                case "INDUSTRIAL": industrial++; break;
                case "INSTITUTIONAL": institutional++; break;
            }
        }
        
        System.out.println("LIFELINE: " + lifeline);
        System.out.println("DOMESTIC LOW: " + low);
        System.out.println("DOMESTIC HIGH: " + high);
        System.out.println("COMMERCIAL: " + commercial);
        System.out.println("INDUSTRIAL: " + industrial);
        System.out.println("INSTITUTIONAL: " + institutional);
        System.out.println("Total Revenue: UGX " + totalRevenue);
        System.out.println("Average Bill: UGX " + (totalRevenue / customers.size()));
    }
}