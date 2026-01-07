package entity;

import java.sql.Date;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderDetail {
	
	private Long id;
	private String order_no;
	private int user_id;
	private int product_id;
	private int qty;
	private double price;
	private double unit_price;
	private double sub_total;
	private Date order_date;
	private String productName; // getter & setter

	
	public OrderDetail(String order_no, int user_id, int product_id, int qty,  double price,double unit_price,double sub_total, Date order_date) {
		super();
		this.order_no=order_no;
		this.user_id=user_id;
		this.product_id=product_id;
		this.qty=qty;
		this.price=price;
		this.unit_price=unit_price;
		this.sub_total=sub_total;
		this.order_date = order_date;
	}

}
