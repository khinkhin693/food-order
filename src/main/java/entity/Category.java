package entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Category {

	private Long id;
	private String name;
	private String description;
	
	
	public Category(String name, String description) {
		super();
		this.name = name;
		this.description = description;
	}
}
