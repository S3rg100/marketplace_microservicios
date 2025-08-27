package com.microservicios.marketplacemicroservicios.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private Long id;
    private String email;
    private String password;
    private String name;
    private String imgUrl;
    private Integer active;   // 0 / 1
    private Date creationDate;
}
