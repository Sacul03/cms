package crm.svc.cms.service;

import crm.svc.cms.common.exception.ConflictException;
import crm.svc.cms.common.exception.NotFoundException;
import crm.svc.cms.dto.request.CustomerRequestDto;
import crm.svc.cms.dto.response.CustomerResponseDto;
import crm.svc.cms.entity.Customer;
import crm.svc.cms.repository.CustomerRepository;
import crm.svc.cms.service.helper.CustomerValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class CustomerService {
    private final CustomerRepository customerRepository;
    private final CustomerValidator customerValidator;


    private CustomerResponseDto toResponseDTO(Customer c) {
        return new CustomerResponseDto(
                c.getCustomerId(),
                c.getFullName(),
                c.getEmail(),
                c.getPhone(),
                c.getBirthDate(),
                c.getAddress(),
                c.getSegment(),
                c.getCreatedAt(),
                c.getUpdatedAt()
        );
    }

    public CustomerResponseDto createCustomer(CustomerRequestDto customerRequestDto){
        if(customerRepository.existsByEmail(customerRequestDto.getEmail())){
            throw new ConflictException("Email already in use!");
        }

        Customer customer = new Customer();
        customer.setFullName(customerRequestDto.getFullName());
        customer.setEmail(customerRequestDto.getEmail());
        customer.setPhone(customerRequestDto.getPhone());
        customer.setAddress(customerRequestDto.getAddress());
        customer.setSegment(customerRequestDto.getSegment());
        customer.setBirthDate(customerRequestDto.getBirthDate());

        customerRepository.save(customer);

        return toResponseDTO(customer);
    }

    public CustomerResponseDto getCustomerById(UUID customerId){
        if(customerRepository.findByCustomerIdAndDeletedFalse(customerId)){
            Customer customer = customerRepository.findById(customerId).orElseThrow(() -> new NotFoundException("Customer not Found!"));
            return toResponseDTO(customer);
        }
        throw new NotFoundException("Customer not found!");
    }

    public List<CustomerResponseDto> getAllCustomer(){
        return customerRepository.findAllByDeletedFalse()
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    public CustomerResponseDto updateCustomer(UUID customerId, CustomerRequestDto customerRequestDto){
        Customer customer = customerRepository.findById(customerId).orElseThrow(() -> new NotFoundException("Customer not found!"));

        customer.setFullName(customerRequestDto.getFullName());

        customerValidator.validateEmail(customerRequestDto.getEmail(), customerId);
        customer.setEmail(customerRequestDto.getEmail());

        customerValidator.validatePhone(customerRequestDto.getPhone(), customerId);
        customer.setPhone(customerRequestDto.getPhone());

        customer.setAddress(customerRequestDto.getAddress());
        customer.setSegment(customerRequestDto.getSegment());
        customer.setBirthDate(customerRequestDto.getBirthDate());

        customerRepository.save(customer);

        return toResponseDTO(customer);
    }

    public void softDeleteCustomer(UUID customerId){
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new NotFoundException("Customer Id Not Found!"));

        customer.setDeleted(true);
        customerRepository.save(customer);
    }
}
