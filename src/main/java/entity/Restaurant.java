package entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

//============================== Create Restaurant ========================================
public class Restaurant {
	long resturantId;
	String name;
	String address;
	String contact;
	Long ownerId;

//================================ ResturantDAO ဆီပို့ရန် =======================================
	public Restaurant (String name, String address, String contact, Long ownerId) {
		this.name = name;
		this.address = address;
		this.contact = contact;
		this.ownerId = ownerId; //FK
	}
}
