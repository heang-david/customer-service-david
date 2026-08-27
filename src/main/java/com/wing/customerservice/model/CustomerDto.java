package com.wing.customerservice.model;

import lombok.*;


import java.time.LocalDate;
import java.time.LocalDateTime;


@Setter
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CustomerDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String email;
    private String nationalId;
    private LocalDate dateOfBirth;
    private LocalDateTime createdDate;
    private Status status;
}
