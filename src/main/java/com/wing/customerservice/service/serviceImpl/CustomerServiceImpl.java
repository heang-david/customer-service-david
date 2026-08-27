package com.wing.customerservice.service.serviceImpl;

import com.wing.customerservice.exception.*;
import com.wing.customerservice.model.Customer;
import com.wing.customerservice.model.CustomerDto;
import com.wing.customerservice.model.Status;
import com.wing.customerservice.repository.CustomerRepository;
import com.wing.customerservice.service.CustomerService;
import com.wing.customerservice.util.CustomerMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;

    @Override
    public List<CustomerDto> getAllCustomer() {

        return customerRepository.findAll().stream().map(CustomerMapper::toDto).toList();
    }

    @Override
    public CustomerDto getCustomerById(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.CUSTOMER_NOT_FOUND, "ACCOUNT " + id + " Not Found"));

        return CustomerMapper.toDto(customer);
    }

    @Transactional
    @Override
    public CustomerDto createNewCustomer(CustomerDto dto) {
        if (customerRepository.existsByEmail(dto.getEmail())) {
            throw new BusinessException(ErrorCode.DUPLICATE_RESOURCE, "email in use: " + dto.getEmail());
        }
        if (customerRepository.existsByNationalId(dto.getNationalId())) {
            throw new BusinessException(ErrorCode.DUPLICATE_RESOURCE, "National Id in use: " + dto.getNationalId() );
        }
        Customer saved = CustomerMapper.toEntity(dto);
        saved.setCreatedDate(LocalDateTime.now());
        saved.setUpdatedDate(LocalDateTime.now());
        customerRepository.save(saved);
        return CustomerMapper.toDto(saved);
    }

    @Transactional
    @Override
    public CustomerDto updateCustomerById(Long id, CustomerDto update) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.CUSTOMER_NOT_FOUND, "User " + id + " Not Found"));

        if (StringUtils.hasText(update.getFirstName()))
            customer.setFirstName(update.getFirstName());

        if (StringUtils.hasText(update.getLastName()))
            customer.setLastName(update.getLastName());

        if (StringUtils.hasText(update.getPhoneNumber()))
            customer.setPhoneNumber(update.getPhoneNumber());

        if (StringUtils.hasText(update.getEmail()))
            customer.setEmail(update.getEmail());

        if (StringUtils.hasText(update.getNationalId()))
            customer.setNationalId(update.getNationalId());

        if (update.getDateOfBirth() != null)
            customer.setDateOfBirth(update.getDateOfBirth());

        customer.setUpdatedDate(LocalDateTime.now());
        return CustomerMapper.toDto(customer); // dirty checking handles the UPDATE at commit
    }
    @Transactional
    @Override
    public CustomerDto changeCustomerStatus(Long id, Status newStatus) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.CUSTOMER_NOT_FOUND, "User " + id + " Not Found"));


        if (customer.getStatus() == newStatus) {
            throw new BusinessException(ErrorCode.STATUS_UNCHANGED, "Customer status: " + customer.getStatus());
        }

        customer.setStatus(newStatus);
        customer.setUpdatedDate(LocalDateTime.now());

        return CustomerMapper.toDto(customer);
    }
}
