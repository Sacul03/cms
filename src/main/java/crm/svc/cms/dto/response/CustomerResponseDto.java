package crm.svc.cms.dto.response;

import crm.svc.cms.enums.CustomerSegment;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class CustomerResponseDto {
    UUID customerId;
    String fullName;
    String email;
    String phone;
    LocalDate birthDate;
    String address;
    CustomerSegment segment;
    LocalDateTime createdAt;
    LocalDateTime updatedAt;

    public CustomerResponseDto(UUID customerId, String fullName, String email, String phone, LocalDate birthDate, String address, CustomerSegment segment, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.customerId = customerId;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.birthDate = birthDate;
        this.address = address;
        this.segment = segment;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }
}
