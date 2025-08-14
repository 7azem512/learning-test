package hazem.fawry;

public class biscuits extends product implements ShippableItem {
private double weight;
private Boolean expired;

    public biscuits(String name, double price, int quantity , Boolean expired, double weight) {
        super(name, price, quantity);
        this.weight = weight;
        this.expired = expired;
    }

    @Override
    public double getWeight() {
     return weight;
    }

    @Override
    public boolean IsExpire() {
      return expired;
    }

    @Override
    public boolean IsShippable() {
    return true;
}
}
