package com.example.capstone2.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class DonationEvent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotEmpty(message = "the name cannot be empty")
    @Size(min=3,message = "the name must be of a length of 3 at least")
    @Column(columnDefinition = "varchar(10) not null")
    private String name;
    @NotEmpty(message = "the description cannot be empty")
    @Size(min=8,message = "the description must be of a length of 8 at least")
    @Column(columnDefinition = "varchar(30) not null")
    private String description;
    @JsonFormat
    @Column(columnDefinition = "date not null")
    private LocalDate startDate;
    @JsonFormat
    @Column(columnDefinition = "date not null")
    private LocalDate endDate;
    @NotEmpty(message = "the location cannot be empty")
    @Column(columnDefinition = "varchar(15) not null")
    private String location;
    @Column(nullable = false)
    private Integer dropPointId;

}
