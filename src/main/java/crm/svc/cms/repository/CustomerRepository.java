package crm.svc.cms.repository;

import crm.svc.cms.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.rmi.server.UID;
import java.util.List;
import java.util.UUID;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, UUID> {
    boolean existsByEmail(String email);
    boolean existsByPhone(String phone);
    boolean existsByEmailAndCustomerIdNot(String email, UUID customerId);
    boolean existsByPhoneAndCustomerIdNot(String phone, UUID customerId);
    boolean findByCustomerIdAndDeletedFalse(UUID customerId);
    List<Customer> findAllByDeletedFalse();
}
