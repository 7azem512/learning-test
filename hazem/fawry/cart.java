package hazem.fawry;

import java.util.HashMap;
import java.util.Map;

public class cart {
    private Map<product, Integer> items;

    public cart() {
       items = new HashMap<>();
    }
    public void addItem(product product, int quantity) {
        if(quantity <=0){
            System.out.println("Invalid Quantity");
                return;
        }
        if(product.getQuantity()<quantity){
            System.out.println("Invalid Quantity");
            return;
        }
        items.put(product,items.getOrDefault(product,0)+quantity);
        System.out.println("Item added");

    }
    public  Map<product, Integer> getItems() {
        return items;
    }
    public Boolean IsEmpty(){
        return items.isEmpty();
    }
    public void clear(){
        items.clear();
    }
}
