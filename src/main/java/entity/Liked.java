//package entity;
//
//import lombok.AllArgsConstructor;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import lombok.Setter;
//
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//public class Liked {
//
//	private Long id;
//	private Long product_id; //proudcts FK
//	private Long user_id;
//	
//	public Liked(Long product_id, Long user_id) {
//		super();
//		this.product_id = product_id;
//		this.user_id = user_id;
//	}
//}
package entity;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Liked {
    private Long id;
    private Long product_id;
    private Long user_id;

    public Liked(Long product_id, Long user_id) {
        this.product_id = product_id;
        this.user_id = user_id;
    }
}

