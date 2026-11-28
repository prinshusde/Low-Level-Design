package goodDesign;

import goodDesign.BillPaymentService;

public class Main {
    public static void main(String args[]){
       SavingsAccount sv = new SavingsAccount(1000);

        BillPaymentService bill = new BillPaymentService();

        bill.payBill(sv,100);
    }
}
