package hazem.fawry;

public abstract class product {
    private String name;
    private double price;
    private int quantity;

    public product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }
public product reduceQuantity(int amount) {
        this.quantity-=amount;
    return null;
}
    public abstract boolean IsExpire();
    public abstract boolean IsShippable();;


}
