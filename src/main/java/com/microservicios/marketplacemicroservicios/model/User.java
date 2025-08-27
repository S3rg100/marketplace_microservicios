package com.microservicios.marketplacemicroservicios.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.sql.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "USERS") // User is an oracle reserved word
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "EMAIL", nullable = false, length = 320, unique = true)
    private String email;

    @Column(name = "PASSWORD", nullable = false, length = 255)
    private String password;

    @Column(name = "NAME", nullable = false, length = 120)
    private String name;

    @Column(name = "IMG_URL", length = 500)
    private String imgUrl;

    @Column(name = "ACTIVE", nullable = false)
    private Integer active;  // 0 = inactive, 1 = active

    @Column(name = "CREATION_DATE", insertable = false, updatable = false)
    private Date creationDate;
}
