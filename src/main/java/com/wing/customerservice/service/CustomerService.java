package com.wing.customerservice.service;

import com.wing.customerservice.model.CustomerDto;
import com.wing.customerservice.model.Customer;
import com.wing.customerservice.model.Status;
import java.util.List;

public interface CustomerService {
    public  List<CustomerDto> getAllCustomer();
    public  CustomerDto getCustomerById(Long id);
    public  CustomerDto createNewCustomer(CustomerDto Dto);
    public  CustomerDto updateCustomerById(Long id, CustomerDto update);
    public  CustomerDto changeCustomerStatus(Long id, Status newStatus);
}
