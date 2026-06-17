public class Project {
    private String tenderRef;
    private double contractValue;
    private double payments;
    private double expenses;
    private Bidder winner;
    private double balance;

    public Project(String tenderRef, double contractValue) {
        this.tenderRef = tenderRef;
        this.contractValue = contractValue;
        this.payments = 0;
        this.expenses = 0;
        this.balance = contractValue;
    }

    public void setWinner(Bidder winner) {
        this.winner = winner;
    }

    public void addPayment(double amount) {
        payments += amount;
        balance = contractValue - payments;
        if (balance < 0) balance = 0;
    }

    public void addExpense(double amount) {
        expenses += amount;
    }

    public double getProfitLoss() {
        return payments - expenses;
    }

    public String getTenderRef() {
        return tenderRef;
    }

    public double getContractValue() {
        return contractValue;
    }

    public double getPayments() {
        return payments;
    }

    public double getExpenses() {
        return expenses;
    }

    public double getBalance() {
        return balance;
    }

    public Bidder getWinner() {
        return winner;
    }

    public boolean isComplete() {
        return balance <= 0;
    }
}