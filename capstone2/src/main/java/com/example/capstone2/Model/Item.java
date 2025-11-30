package com.example.capstone2.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Item {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotEmpty(message = "the name cannot be empty")
    @Size(min=3,message = "the name must be of a length of 3 at least")
    @Column(columnDefinition = "varchar(10) not null")
    private String name;
    @JsonFormat
    @Column(columnDefinition = "date not null")
    private LocalDate expiryDate;
    @NotEmpty(message = "the condition cannot be empty")
    @Size(min=3,message = "the condition must be of a length of 3 at least")
    @Pattern(regexp = "^(new|good|fair|poor)$",message = "the condition must (new|good|fair|poor)")
    @Column(columnDefinition = "varchar(5) not null")
    private String itemCondition;
    @NotNull(message = "the quantity cannot be null")
    @PositiveOrZero(message = "the quantity must be zero or positive value")
    @Column(columnDefinition = "int not null")
    private Integer quantity;
    @Column(nullable = false)
    private Integer categoryId;
    @Column(nullable = false)
    private Integer userId;

}
