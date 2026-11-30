package goodDesign;

import java.util.HashMap;
import java.util.Map;

public interface OrderRepository {

    Order save(double total, String email);

    Order find(int id);

}
