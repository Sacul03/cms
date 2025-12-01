package crm.svc.cms.controller;

import crm.svc.cms.common.response.BaseResponse;
import crm.svc.cms.dto.request.CustomerRequestDto;
import crm.svc.cms.dto.response.CustomerResponseDto;
import crm.svc.cms.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(path = "cms/customer")
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerService customerService;

    @GetMapping(path = "/list")
    public ResponseEntity<BaseResponse<List<CustomerResponseDto>>> getAllCustomers(){
        List<CustomerResponseDto> data = customerService.getAllCustomer();
        BaseResponse<List<CustomerResponseDto>> response = BaseResponse.ok("Customers retrieved successfully", data, HttpStatus.OK.value());
        return ResponseEntity.ok(response);
    }

    @GetMapping(path = "/detail/{customerId}")
    public ResponseEntity<BaseResponse<CustomerResponseDto>> getDetailCustomer(@PathVariable UUID customerId){
        CustomerResponseDto data = customerService.getCustomerById(customerId);
        BaseResponse<CustomerResponseDto> response = BaseResponse.ok("Customer retrieved successfully", data, HttpStatus.OK.value());
        return ResponseEntity.ok(response);
    }

    @PostMapping(path = "/create")
    public ResponseEntity<BaseResponse<CustomerResponseDto>> addCustomer(@RequestBody CustomerRequestDto customerRequestDto){
        CustomerResponseDto data = customerService.createCustomer(customerRequestDto);
        BaseResponse<CustomerResponseDto> response = BaseResponse.ok("Customer created successfully", data, HttpStatus.CREATED.value());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping(path = "/update/{customerId}")
    public ResponseEntity<BaseResponse<CustomerResponseDto>> modifyCustomer(@PathVariable UUID customerId, @RequestBody CustomerRequestDto customerRequestDto){
        CustomerResponseDto data = customerService.updateCustomer(customerId, customerRequestDto);
        BaseResponse<CustomerResponseDto> response = BaseResponse.ok("Customer modified successfully", data, HttpStatus.OK.value());
        return ResponseEntity.ok(response);
    }

    @PatchMapping(path = "/delete/{customerId}")
    public ResponseEntity<BaseResponse<CustomerResponseDto>> deleteCustomer(@PathVariable UUID customerId){
        customerService.softDeleteCustomer(customerId);
        BaseResponse<CustomerResponseDto> response = BaseResponse.ok("Customer removed successfully", null, HttpStatus.OK.value());
        return ResponseEntity.ok(response);
    }


}
