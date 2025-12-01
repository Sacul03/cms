package crm.svc.cms.dto.request;

import crm.svc.cms.enums.CustomerSegment;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CustomerRequestDto {
    String fullName;
    String email;
    String phone;
    LocalDate birthDate;
    String address;
    CustomerSegment segment;
}
