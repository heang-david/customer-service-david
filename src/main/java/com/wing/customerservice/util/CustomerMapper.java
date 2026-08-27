package com.wing.customerservice.util;

import com.wing.customerservice.model.CustomerDto;
//import com.wing.customerservice.model.CustomerSummary;
import com.wing.customerservice.model.Customer;


public class CustomerMapper {
    public static CustomerDto toDto(Customer customer) {
        if (customer == null) {
            throw new IllegalArgumentException("Customer must not be null");
        }
        return CustomerDto.builder()
                .id(customer.getId())
                .firstName(customer.getFirstName())
                .lastName(customer.getLastName())
                .phoneNumber(customer.getPhoneNumber())
                .email(customer.getEmail())
                .nationalId(customer.getNationalId())
                .dateOfBirth(customer.getDateOfBirth())
                .createdDate(customer.getCreatedDate())
                .status(customer.getStatus())
                .build();
    }

    public static Customer toEntity(CustomerDto dto) {
        if (dto == null) {
            throw new IllegalArgumentException("CustomerDto must not be null");
        }
        return Customer.builder()
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .phoneNumber(dto.getPhoneNumber())
                .email(dto.getEmail())
                .nationalId(dto.getNationalId())
                .dateOfBirth(dto.getDateOfBirth())
                .build();
    }
//
//    public static CustomerSummary toSummary(Customer customer) {
//        if (customer == null) {
//            throw new IllegalArgumentException("Customer must not be null");
//        }
//        return CustomerSummary.builder()
//                .id(customer.getId())
//                .firstName(customer.getFirstName())
//                .lastName(customer.getLastName())
//                .build();
//    }
}
