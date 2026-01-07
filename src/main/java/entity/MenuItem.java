package entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

	//============================== Create MenuItem  ========================================
	public class MenuItem {
		long itemId;
		long resturantId;
		String name;
		Double price;
		String description;

	//================================ MenuItemDAO ဆီပို့ရန် =======================================
	public MenuItem (Long itemId, Long resturantId, String name, Double price, String description) {
		this.itemId = itemId;
		this.resturantId = resturantId;
		this.name = name;
		this.price = price;
		this.description = description;	
	}
	
	
}