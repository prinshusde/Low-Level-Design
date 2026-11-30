package goodDesign;

public class MySqlOrderRepository {
    public Order save(double total, String email) {

        System.out.println("Order saved to MySQL");

        return new Order(1, total, email);
    }

    public Order find(int id) {
        return null;
    }
}
