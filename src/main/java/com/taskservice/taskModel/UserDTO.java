package com.taskservice.taskModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDTO {


    private String id;
    private String fullName;
    private String email;
    private String password;
    private String role;
    private String mobile;

}
