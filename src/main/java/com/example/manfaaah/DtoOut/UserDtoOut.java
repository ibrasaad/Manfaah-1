package com.example.manfaaah.DtoOut;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserDtoOut {


    private Integer id;

    private String username;

    private String email;

    private String fullName;

    private String phone_Number;

    private String role;
}
