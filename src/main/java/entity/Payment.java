package entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Payment {

    private Long id;
    private String method;      // Cash, KBZPay, WavePay
    private String description;

    public Payment(String method, String description) {
        this.method = method;
        this.description = description;
    }
}
