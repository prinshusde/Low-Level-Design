package goodDesign;

import java.util.List;

public class PriceCalculator {
    public double calSubTotal(List<CartItem> items){

        double subTotal = 0;
        for(CartItem item:items){
            subTotal+= item.getPrice()*item.getQuantity();
        }
        return subTotal;
    }


}
