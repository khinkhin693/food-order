//package entity;
//
//import lombok.*;
//
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//public class Product {
//
//    private Long id;
//    private String name;
//    private String barcode;      
//    private Long categoryId;      // FK
//    private String categoryName;  // JOIN အတွက်
//    private byte[] image;
//    private Long remainQty;   // Stock remaining quantity
//    private double price;     // Stock price
//    private long totalQty;
//    // ✅ ဒီ property ကို ထည့်ပါ
//    private boolean likedByUser = false;
//    public long getTotalQty() {
//        return totalQty;
//    }
//    public void setTotalQty(long totalQty) {
//        this.totalQty = totalQty;
//    }
//
//
//    public Product(Long id, String name, String barcode, Long categoryId, byte[] image) {
//        this.id = id;
//        this.name = name;
//        this.barcode = barcode;
//        this.categoryId = categoryId;
//        this.image = image;
//    }
//
//    public Product(String name, String barcode, Long categoryId, byte[] image) {
//        this.name = name;
//        this.barcode = barcode;
//        this.categoryId = categoryId;
//        this.image = image;
//    }
//}
package entity;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    private Long id;
    private String name;
    private String barcode;
    private Long categoryId;
    private String categoryName;
    private byte[] image;
    private Long remainQty;
    private double price;
    private long totalQty;
    private boolean likedByUser = false;
    private int soldQty;

    public int getSoldQty() {
        return soldQty;
    }

    public void setSoldQty(int soldQty) {
        this.soldQty = soldQty;
    }


    public Product(Long id, String name, String barcode, Long categoryId, byte[] image) {
        this.id = id;
        this.name = name;
        this.barcode = barcode;
        this.categoryId = categoryId;
        this.image = image;
    }
    public Product(String name, String barcode, Long categoryId, byte[] image) {
        this.name = name;
        this.barcode = barcode;
        this.categoryId = categoryId;
        this.image = image;
    }
}

