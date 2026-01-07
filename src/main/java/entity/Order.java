//package entity;
//
//import java.sql.Date;
//import lombok.AllArgsConstructor;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import lombok.Setter;
//
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//	//============================== Create Order ==========================================
//	public class Order {
//		private Long id;
//		private String order_no;
//		private int user_id;
//		private int payment_id;
//		private double final_total;
//		private Date order_date;
//
//		public Order(String order_no, int user_id, int payment_id, double final_total, Date order_date) {
//			super();
//			this.order_no = order_no;
//			this.user_id = user_id;
//			this.payment_id = payment_id;
//			this.final_total = final_total;
//			this.order_date = order_date;
//		}
//}


package entity;

import java.sql.Date;
import java.util.List;

public class Order {
    private String order_no;
    private int user_id;
    private String user_name; // ✅ add this for user name display
    private int payment_id;
    private double final_total;
    private Date order_date;
    private List<OrderDetail> orderDetails; // getter & setter လည်းလုပ်ရမယ်

    public Order() {}

    public List<OrderDetail> getOrderDetails() {
		return orderDetails;
	}

	public void setOrderDetails(List<OrderDetail> orderDetails) {
		this.orderDetails = orderDetails;
	}

	public Order(String order_no, int user_id, int payment_id, double final_total, Date order_date) {
        this.order_no = order_no;
        this.user_id = user_id;
        this.payment_id = payment_id;
        this.final_total = final_total;
        this.order_date = order_date;
    }

    // Getters & Setters
    public String getOrder_no() { return order_no; }
    public void setOrder_no(String order_no) { this.order_no = order_no; }

    public int getUser_id() { return user_id; }
    public void setUser_id(int user_id) { this.user_id = user_id; }

    public String getUser_name() { return user_name; }
    public void setUser_name(String user_name) { this.user_name = user_name; }

    public int getPayment_id() { return payment_id; }
    public void setPayment_id(int payment_id) { this.payment_id = payment_id; }

    public double getFinal_total() { return final_total; }
    public void setFinal_total(double final_total) { this.final_total = final_total; }

    public Date getOrder_date() { return order_date; }
    public void setOrder_date(Date order_date) { this.order_date = order_date; }
  

}
