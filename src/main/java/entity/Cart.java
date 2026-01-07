package entity;

import java.sql.Date;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Cart {
    private Long id;
    private Long user_id;
    private Long product_id;
    private double price;
    private int qty;
    private Date orderDate;

    public Cart(Long user_id, Long product_id, double price, int qty, Date orderDate) {
        this.user_id = user_id;
        this.product_id = product_id;
        this.price = price;
        this.qty = qty;
        this.orderDate = orderDate;
    }
}
