import java.math.BigDecimal;


public class Main{
    public static void main(String args[]){
    //    InvoiceManager invr = new InvoiceManager();
    //    double total = invr.calculateTotal(100);
    //    invr.saveInvoice(total);
    //    invr.sendInvoiceEmail(total, "abc@gmail.com");


         InvoiceService inv = new InvoiceService(new InvoiceCalculator(), new InvoiceRepository(), new InvoiceEmailSender());

            inv.issueInvoice(new Invoice(
                new BigDecimal("100"), "adi@gmail.com"));
    }

    
}