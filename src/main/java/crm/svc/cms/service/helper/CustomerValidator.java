package crm.svc.cms.service.helper;

import crm.svc.cms.common.exception.ConflictException;
import crm.svc.cms.common.exception.NotFoundException;
import crm.svc.cms.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

@RequiredArgsConstructor
@Component
public class CustomerValidator {

    private final CustomerRepository customerRepository;

    public void validateEmail(String email, UUID customerId) {
        boolean exists = (customerId == null)
                ? customerRepository.existsByEmail(email)
                : customerRepository.existsByEmailAndCustomerIdNot(email, customerId);

        if (exists) {
            throw new ConflictException("Email already in use!");
        }
    }

    public void validatePhone(String phone, UUID customerId) {
        boolean exists = (customerId == null)
                ? customerRepository.existsByPhone(phone)
                : customerRepository.existsByPhoneAndCustomerIdNot(phone, customerId);

        if (exists) {
            throw new ConflictException("Phone number already in use!");
        }
    }
}
