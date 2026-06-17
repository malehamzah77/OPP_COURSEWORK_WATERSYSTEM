public class Customer {
    private double consumption;
    private String band;
    private double rate;
    private double fixedCharge;
    private double totalBill;

    public Customer(double consumption) {
        this.consumption = consumption;
        determineBand();
        calculateBill();
    }

    private void determineBand() {
        if (consumption <= 5) {
            band = "LIFELINE";
            rate = 1000;
            fixedCharge = 2000;
        } else if (consumption <= 20) {
            band = "DOMESTIC LOW";
            rate = 2500;
            fixedCharge = 4000;
        } else if (consumption <= 50) {
            band = "DOMESTIC HIGH";
            rate = 3800;
            fixedCharge = 7500;
        } else if (consumption <= 100) {
            band = "COMMERCIAL";
            rate = 4500;
            fixedCharge = 15000;
        } else if (consumption <= 300) {
            band = "INDUSTRIAL";
            rate = 5200;
            fixedCharge = 40000;
        } else {
            band = "INSTITUTIONAL";
            rate = 6000;
            fixedCharge = 90000;
        }
    }

    private void calculateBill() {
        totalBill = (consumption * rate) + fixedCharge;
    }

    public double getConsumption() {
        return consumption;
    }

    public String getBand() {
        return band;
    }

    public double getRate() {
        return rate;
    }

    public double getFixedCharge() {
        return fixedCharge;
    }

    public double getTotalBill() {
        return totalBill;
    }
}