package entity;

import java.sql.Date;
import java.util.Base64;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CartView {

    private Long cartId;
    private Long productId;
    private String productName;
    private byte[] image;
    private int qty;
    private double price;
    private double subTotal;
    private String username;
    private Date orderDate;

    // ================== JSP Image Display ==================
    // image (byte[]) -> Base64 String
    public String getImageBase64() {
        if (image == null) {
            return "";
        }
        return Base64.getEncoder().encodeToString(image);
    }

    // ================== Auto Calculate Subtotal (Optional) ==================
    public double getCalculatedSubTotal() {
        return qty * price;
    }
}
