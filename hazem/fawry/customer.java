package hazem.fawry;

public class customer {
    private String name;
    private double balance;

    public customer(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }
    public void deductBalance(double amount) {
       if(balance < amount) {
           System.out.println("not enough balance");
       }
       else {
           balance -= amount;
       }

    }
}
