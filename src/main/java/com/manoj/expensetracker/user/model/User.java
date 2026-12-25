package com.manoj.expensetracker.user.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import lombok.Data;

@Table(name = "users")
@Entity
@Data
public class User {
    @SequenceGenerator (
            name = "user_id_seq",
            sequenceName = "user_id_seq",
            initialValue = 100,
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "user_id_seq"
    )
    @Id
    private Long user_id;

    @Column(name = "name",nullable = false , length = 100)
    private String name;

    @Column(name = "age",nullable = false)
    @Min(value = 18,message = "Age must be greater than 18")
    private Integer age;

    @Column(name = "email" , nullable = false , unique = true,length = 100)
    @Email
    private String email;

    @Column(name = "phone_number" , nullable = false,length = 15 ,unique = true)
    private String phoneNumber;
}
