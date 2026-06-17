import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("=== KASTUR CONTRACTORS ===");
        
        System.out.print("Tender Reference: ");
        String ref = input.nextLine();
        
        System.out.print("Contract Value (UGX): ");
        double value = input.nextDouble();
        input.nextLine();
        
        Project project = new Project(ref, value);
        
        System.out.println("--- BIDDING ---");
        Bidder winner = null;
        double lowestBid = Double.MAX_VALUE;
        
        for (int i = 1; i <= 4; i++) {
            System.out.println("Bidder " + i);
            System.out.print("Name: ");
            String name = input.nextLine();
            
            double bid = 0;
            while (bid <= 0) {
                System.out.print("Bid Amount (UGX): ");
                bid = input.nextDouble();
                input.nextLine();
                if (bid <= 0) {
                    System.out.println("Bid must be positive!");
                }
            }
            
            if (bid < lowestBid) {
                lowestBid = bid;
                winner = new Bidder(name, bid);
            }
        }
        
        project.setWinner(winner);
        System.out.println("WINNER: " + winner.getName() + " - UGX " + winner.getAmount());
        
        System.out.println("--- PROJECT MONITORING ---");
        while (!project.isComplete()) {
            System.out.println(" PROJECT STATUS ");
            System.out.println("Tender: " + project.getTenderRef());
            System.out.println("Contract: UGX " + project.getContractValue());
            System.out.println("Payments: UGX " + project.getPayments());
            System.out.println("Expenses: UGX " + project.getExpenses());
            System.out.println("Balance: UGX " + project.getBalance());
            System.out.println("Winner: " + project.getWinner().getName());
            
            System.out.println("\n1. Add Payment");
            System.out.println("2. Add Expense");
            System.out.println("3. Show Profit/Loss");
            System.out.println("4. Exit");
            System.out.print("Choice: ");
            int choice = input.nextInt();
            
            if (choice == 1) {
                System.out.print("Payment Amount: ");
                double payment = input.nextDouble();
                project.addPayment(payment);
                System.out.println("Payment recorded!");
                
                if (project.isComplete()) {
                    System.out.println(" PROJECT COMPLETE!!!! ");
                    System.out.println("Profit/Loss: UGX " + project.getProfitLoss());
                    if (project.getProfitLoss() > 0) {
                        System.out.println("STATUS: PROFIT");
                    } else if (project.getProfitLoss() < 0) {
                        System.out.println("STATUS: LOSS");
                    } else {
                        System.out.println("STATUS: BREAK EVEN");
                    }
                }
            } else if (choice == 2) {
                System.out.print("Expense Amount: ");
                double expense = input.nextDouble();
                project.addExpense(expense);
                System.out.println("Expense recorded!");
            } else if (choice == 3) {
                System.out.println("Profit/Loss: UGX " + project.getProfitLoss());
            } else if (choice == 4) {
                break;
            }
        }
    }
}