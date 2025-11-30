package com.example.capstone2.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotEmpty(message = "the name cannot be empty")
    @Size(min=3,message = "the name must be of a length of 3 at least")
    @Column(columnDefinition = "varchar(10) not null")
    private String name;
    @NotEmpty(message = "the username cannot be empty")
    @Size(min=5,message = "the username must be of a length of 5 at least")
    @Column(columnDefinition = "varchar(10) not null")
    private String username;
    @NotEmpty(message = "the email cannot be empty")
    @Size(min=5,message = "the email must be of a length of 5 at least")
    @Column(columnDefinition = "varchar(25) not null")
    private String email;
    @NotEmpty(message = "the password cannot be empty")
    @Size(min=6,message = "the password must be of a length of 6 at least")
    @Pattern(regexp = "^(?=.*[a-zA-Z])(?=.*\\d).+$",message = "the password must contain both digits and characters")
    @Column(columnDefinition = "varchar(12) not null")
    private String password;
    @NotNull(message = "the age cannot be null")
    @Column(columnDefinition = "int not null")
    private Integer age;
    @NotEmpty(message = "the role cannot be empty")
    @Size(min=5,message = "the role must be of a length of 5 at least")
    @Pattern(regexp = "^(employee|volunteer)$",message = "the role must be employee or volunteer ")
    @Column(columnDefinition = "varchar(9) not null")
    private String role;

}
