package hazem.fawry;

public class cheese extends product implements ShippableItem {
    private double weight  ;
    private Boolean expired;

    public cheese(String name, double price, int quantity, Boolean expired,double weight) {
        super(name, price, quantity);
        this.weight = weight;
        this.expired = expired;
    }

    @Override
    public boolean IsExpire() {
      return  expired;
    }

    @Override
    public boolean IsShippable() {
      return  true;
    }

    @Override
    public double getWeight() {
       return weight;
    }
}
