package com.sapo.edu.demo.entity;

import javax.persistence.*;
import java.util.Date;
import lombok.*;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String phone;

    @Temporal(TemporalType.DATE)
    private Date birthDate;
}
