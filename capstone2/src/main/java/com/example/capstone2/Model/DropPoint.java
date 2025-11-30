package com.example.capstone2.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class DropPoint {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotEmpty(message = "the name cannot be empty")
    @Size(min=3,message = "the name must be of a length of 3 at least")
    @Column(columnDefinition = "varchar(25) not null")
    private String name;
    @NotEmpty(message = "the type cannot be empty")
    @Size(min=4,message = "the type must be of a length of 4 at least")
    @Column(columnDefinition = "varchar(15) not null")
    private String type;
    @Column(columnDefinition = "datetime  not null")
    @JsonFormat
    private LocalDateTime openHours;
    @Column(columnDefinition = "datetime  not null")
    @JsonFormat
    private LocalDateTime closingHours;

}
