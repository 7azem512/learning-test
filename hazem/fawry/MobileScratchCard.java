package hazem.fawry;

public class MobileScratchCard extends product{

    public MobileScratchCard(String name, double price, int quantity) {
        super(name, price, quantity);
    }

    @Override
    public boolean IsExpire() {
        return false;
    }

    @Override
    public boolean IsShippable() {
        return false;
    }
}
