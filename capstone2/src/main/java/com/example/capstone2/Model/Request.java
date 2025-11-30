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
public class Request {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotEmpty(message = "the status cannot be empty")
    @Size(min=3,message = "the status must be of a length of 3 at least")
    @Pattern(regexp = "^(approved|pending|rejected|completed|cancelled)",message = "the status must be (approved|pending|rejected|completed|cancelled)")
    @Column(columnDefinition = "varchar(10) not null")
    private String status;
    @JsonFormat
    @Column(columnDefinition = "date not null")
    private LocalDate CreationDate;
    @Column(nullable = false)
    private Integer itemId;
    @Column(nullable = false)
    private Integer userId;
    @Column(nullable = false)
    private Integer dropPointId;
}
