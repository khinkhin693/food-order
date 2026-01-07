package entity;

import java.sql.Date;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Stock {

    private Long id;
    private Long productId; // FK
    private String productName; // ✅ add this field
    private Long insertQty;
    private Long remainQty;
    private double price;
    private double cost;
    private Date insertDate;
    private Date expiryDate;

    public Stock(Long productId, Long insertQty, Long remainQty, double price, double cost, Date insertDate, Date expiryDate) {
        super();
        this.productId = productId;
        this.insertQty = insertQty;
        this.remainQty = remainQty;
        this.price = price;
        this.cost = cost;
        this.insertDate = insertDate;
        this.expiryDate = expiryDate;
    }
    
    public Stock(Long id, Long productId, Long insertQty, Long remainQty, double price, double cost, Date insertDate, Date expiryDate) {
        super();
        this.id = id;
        this.productId = productId;
        this.insertQty = insertQty;
        this.remainQty = remainQty;
        this.price = price;
        this.cost = cost;
        this.insertDate = insertDate;
        this.expiryDate = expiryDate;
    }
}
