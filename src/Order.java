import java.util.Arrays;
import java.util.Objects;

public class Order {
    String customer;
    int[] productBacket;

    public Order (String customer, int[] productBacket) {
        this.customer = customer;
        this.productBacket = productBacket;
    }
    @Override
    public String toString() {
        return "Покупатель - " + customer + ", корзина: " + Arrays.toString(productBacket);
    }
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Order order = (Order) o;
        return Objects.equals(customer, order.customer) && Objects.equals(productBacket, order.productBacket);
    }
}
