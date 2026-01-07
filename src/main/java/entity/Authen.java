package entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Authen {

    private Long id;
    private String userName;
    private String email;
    private String password;
    private Role role;

    // Create new Authen with default role USER
    public Authen(String userName, String email, String password) {
        this.userName = userName;
        this.email = email;
        this.password = password;
        this.role = Role.USER;
    }
}
