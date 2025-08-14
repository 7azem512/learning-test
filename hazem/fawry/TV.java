package hazem.fawry;



public class TV extends product implements ShippableItem{
    private double weight;

    public TV(String name, double price, int quantity,double weight) {
        super(name, price, quantity);
        this.weight = weight;
    }


    @Override
    public double getWeight() {
        return weight;
    }

    @Override
    public boolean IsExpire() {
        return false;
    }

    @Override
    public boolean IsShippable() {
        return true;
    }
}
