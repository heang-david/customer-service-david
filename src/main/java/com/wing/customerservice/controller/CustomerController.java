package com.wing.customerservice.controller;

import com.wing.customerservice.ApiResponse.ApiResponse;
import com.wing.customerservice.model.ChangeStatusRequest;
import com.wing.customerservice.model.CustomerDto;
import com.wing.customerservice.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerService customerService;

    @GetMapping()
    public ResponseEntity<ApiResponse<List<CustomerDto>>> getAllCustomer() {
        return ResponseEntity.ok(ApiResponse.success(customerService.getAllCustomer()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CustomerDto>> getCustomerById(@PathVariable Long id) {
        CustomerDto dto = customerService.getCustomerById(id);
        return ResponseEntity.ok(ApiResponse.success(dto));
    }

    @PostMapping()
    public ResponseEntity<ApiResponse<CustomerDto>> createNewCustomer(@Valid @RequestBody CustomerDto dto) {
        return ResponseEntity.ok(ApiResponse.success(customerService.createNewCustomer(dto)));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<CustomerDto>> updateCustomer(@PathVariable Long id,@Valid @RequestBody CustomerDto dto) {
        return ResponseEntity.ok(ApiResponse.success(customerService.updateCustomerById(id, dto)));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<CustomerDto>> changeCustomerStatus(
            @PathVariable Long id,
            @Valid @RequestBody ChangeStatusRequest request) {
        return ResponseEntity.ok(ApiResponse.success(customerService.changeCustomerStatus(id, request.status())));
    }

}
