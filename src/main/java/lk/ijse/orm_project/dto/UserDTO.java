package lk.ijse.orm_project.dto;

import lk.ijse.orm_project.entity.UserRole;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString

public class UserDTO {
    private Long userId;
    private String username;
    private String password;
    private UserRole role;
    private String email;
    private String phone;
}
