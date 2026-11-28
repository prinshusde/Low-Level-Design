

import java.math.BigDecimal;

public class InvoiceCalculator {
     // Invoice calculate has a relationship with Invoice class, so we can use it as a parameter in the method.
    public BigDecimal calculateTotal(Invoice invoice) {

        BigDecimal taxRate = new BigDecimal("0.18");

        BigDecimal tax = invoice.getSubtotal()
                .multiply(taxRate);

        return invoice.getSubtotal().add(tax);
    }
}