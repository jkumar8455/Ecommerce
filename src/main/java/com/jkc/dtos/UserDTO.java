package com.jkc.dtos;


import lombok.Data;

import java.util.List;

@Data
public class UserDTO {
    private Integer id;
    private String username;
    private String password;
    private List<String> roles;
}
